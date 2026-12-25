package assignment2

import javax.inject.Inject

/**
 * Second checkout class. It also injects [AnalyticsTracker] so the checkout
 * graph has two injection sites for the unscoped tracker.
 */
@CheckoutScope
class ShippingCoordinator @Inject constructor(
    val analyticsTracker: AnalyticsTracker,
) {
    fun ship(userId: String) {
        analyticsTracker.log("ship user=$userId")
    }
}
