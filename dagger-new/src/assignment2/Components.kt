package assignment2

import dagger.BindsInstance
import dagger.Component
import dagger.Module
import dagger.Subcomponent
import javax.inject.Named
import javax.inject.Singleton

@Module(subcomponents = [UserComponent::class])
interface AppModule

/** Application tier. Owns [NetworkClient] for the whole process and opens user sessions. */
@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {
    fun networkClient(): NetworkClient

    fun userComponentFactory(): UserComponent.Factory
}

@Module(subcomponents = [CheckoutComponent::class])
interface UserModule

/**
 * Session tier. Created when a user logs in, discarded on logout.
 * [userId] is bound per login, so the next user does not reuse this graph.
 */
@UserScope
@Subcomponent(modules = [UserModule::class])
interface UserComponent {
    fun userSessionManager(): UserSessionManager

    fun shoppingCartRepository(): ShoppingCartRepository

    fun checkoutComponentFactory(): CheckoutComponent.Factory

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance @Named("userId") userId: String): UserComponent
    }
}

/** Checkout tier. One instance per checkout; finished or canceled checkouts are not reused. */
@CheckoutScope
@Subcomponent
interface CheckoutComponent {
    fun paymentProcessor(): PaymentProcessor

    fun shippingCoordinator(): ShippingCoordinator

    @Subcomponent.Factory
    interface Factory {
        fun create(): CheckoutComponent
    }
}
