import dagger.BindsInstance
import dagger.Component
import javax.inject.Named

@Component
interface FactoryComponent {
    fun getConvince(): Convince

    @Component.Factory
    interface Factory{
        fun create(
            @BindsInstance @Named("convinceName") convinceName: String,
            @BindsInstance @Named("type") type: String,
            @BindsInstance @Named("milage") milage: Int
        ): FactoryComponent
    }
}