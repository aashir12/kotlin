package assignment2

import javax.inject.Inject
import javax.inject.Singleton

/** Application tier. One instance for the whole process. */
@Singleton
class NetworkClient @Inject constructor() {
    fun get(path: String): String = "200 $path"
}
