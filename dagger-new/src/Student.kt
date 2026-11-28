import javax.inject.Inject
import javax.inject.Named

class Student @Inject constructor(
    @Named("name") val name: String,
    @Named("age") val age:Int,
){}