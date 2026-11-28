import javax.inject.Inject
import javax.inject.Named

class Convince @Inject constructor(
    @Named("convinceName") val convinceName: String,
    @Named("type") val type: String,
    @Named("milage") val milage: Int
) {
}