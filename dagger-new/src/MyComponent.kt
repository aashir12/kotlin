import dagger.BindsInstance
import dagger.Component
import javax.inject.Named

@Component
interface MyComponent{
    fun getStudent():Student
    fun getAddress():Address

    @Component.Builder
    interface Builder{
        @BindsInstance
        fun name(@Named("name") name :String): Builder

        @BindsInstance
        fun age(@Named("age") age :Int) : Builder

        @BindsInstance
        fun area(@Named("area") area : String) : Builder

        @BindsInstance
        fun streetNo(@Named("streetNo") streetNo : Int) : Builder

        @BindsInstance
        fun houseNo(@Named("houseNo") houseNo : Int) : Builder

        fun build(): MyComponent
    }


}