package assignment2

import javax.inject.Inject

/**
 * Checkout tier. Depends on the session (user + cart) and on an unscoped tracker.
 * A new checkout component builds a new processor; logout builds a new session.
 */
@CheckoutScope
class PaymentProcessor @Inject constructor(
    val userSessionManager: UserSessionManager,
    val shoppingCartRepository: ShoppingCartRepository,
    val analyticsTracker: AnalyticsTracker,
) {
    fun charge(): String {
        analyticsTracker.log(
            "charge user=${userSessionManager.userId} items=${shoppingCartRepository.items()}"
        )
        return "charged:${shoppingCartRepository.items().size}"
    }
}
