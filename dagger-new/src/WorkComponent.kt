import dagger.BindsInstance
import dagger.Component
import javax.inject.Named

@Component
interface CompanyComponent {
    fun getCompany(): Work

    @Component.Builder
    interface Builder {

        @BindsInstance
        fun companyName(@Named("companyName") companyName: String): Builder

        @BindsInstance
        fun companyOwner(@Named("companyOwner") companyOwner:String): Builder

        @BindsInstance
        fun companyID(@Named("companyID") companyID: Double): Builder

        @BindsInstance
        fun companyNetworth(@Named("companyNetWorth") companyNetWorth: Double): Builder

        @BindsInstance
        fun companyAddress(@Named("companyAddress") companyAddress:String): Builder

        fun build(): CompanyComponent
    }
}