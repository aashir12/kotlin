import javax.inject.Inject
import javax.inject.Named

class Address @Inject constructor(
    @Named("area") val area:String,
    @Named("streetNo") val streetNo:Int,
    @Named("houseNo") val houseNo:Int
){
    fun defaultLocation(): String = "SZABIST Islamabad"
}