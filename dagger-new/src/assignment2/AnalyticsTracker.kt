package assignment2

import javax.inject.Inject

/**
 * Unscoped. Dagger creates a new instance at every injection point,
 * so two classes in the same checkout do not share a tracker.
 */
class AnalyticsTracker @Inject constructor() {
    fun log(event: String) {
        println("  analytics@$shortId: $event")
    }
}

internal val Any.shortId: String
    get() = "${javaClass.simpleName}@${System.identityHashCode(this).toString(16)}"
