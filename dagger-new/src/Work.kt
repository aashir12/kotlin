import javax.inject.Inject
import javax.inject.Named

class Work @Inject constructor(
    @Named("companyName")
    val companyName: String,
    @Named("companyID")
    val companyID: Double,
    @Named("companyNetWorth")
    val companyNetWorth: Double,
    @Named("companyAddress")
    val companyAddress: String,
    @Named("companyOwner")
    val companyOwner: String
) {

}