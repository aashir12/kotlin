package assignment2

/**
 * Simulates Application → User Session → Checkout lifecycles and checks
 * that each scope shares or discards instances the way the assignment requires.
 *
 * Run: gradlew run
 */
fun main() {
    println("=== Step 1: Initialize AppComponent ===")
    val app = DaggerAppComponent.create()
    val networkFromApp = app.networkClient()
    println("  NetworkClient ${networkFromApp.shortId}")

    println("=== Step 2: User A logs in, Checkout #1 starts ===")
    val userA = app.userComponentFactory().create("user-A")
    val cartFromUser = userA.shoppingCartRepository()
    cartFromUser.addItem("Keyboard")
    cartFromUser.addItem("Mouse")

    val checkout1 = userA.checkoutComponentFactory().create()
    val payment1 = checkout1.paymentProcessor()
    val shipping1 = checkout1.shippingCoordinator()
    shipping1.ship(userA.userSessionManager().userId)
    payment1.charge()

    assertSame(
        "Assertion 1: ShoppingCartRepository inside PaymentProcessor is the UserComponent instance",
        payment1.shoppingCartRepository,
        cartFromUser,
    )
    assertNotSame(
        "Assertion 2: AnalyticsTracker in PaymentProcessor and ShippingCoordinator are different instances",
        payment1.analyticsTracker,
        shipping1.analyticsTracker,
    )

    println("=== Step 3: Checkout #1 completes, User A starts Checkout #2 ===")
    val checkout2 = userA.checkoutComponentFactory().create()
    val payment2 = checkout2.paymentProcessor()
    payment2.charge()

    assertNotSame(
        "Assertion 3a: PaymentProcessor in Checkout #2 is a new instance",
        payment2,
        payment1,
    )
    assertSame(
        "Assertion 3b: UserSessionManager is still the User A session",
        payment2.userSessionManager,
        payment1.userSessionManager,
    )
    assertSame(
        "Assertion 3c: ShoppingCartRepository survives across checkouts in the same session",
        payment2.shoppingCartRepository,
        cartFromUser,
    )

    println("=== Step 4: User A logs out, User B logs in ===")
    // The session ends when this UserComponent is dropped. The next login builds a new one.
    val cartFromUserA = cartFromUser
    val sessionFromUserA = userA.userSessionManager()

    val userB = app.userComponentFactory().create("user-B")
    val cartFromUserB = userB.shoppingCartRepository()
    val networkFromUserB = userB.userSessionManager().networkClient

    assertNotSame(
        "Assertion 4a: ShoppingCartRepository is recreated for User B",
        cartFromUserB,
        cartFromUserA,
    )
    assertNotSame(
        "Assertion 4b: UserSessionManager is recreated for User B",
        userB.userSessionManager(),
        sessionFromUserA,
    )
    assertSame(
        "Assertion 4c: NetworkClient is still the singleton from Step 1",
        networkFromUserB,
        networkFromApp,
    )

    println()
    println("All assertions passed.")
    println("  User A cart ${cartFromUserA.items()}  ${cartFromUserA.shortId}")
    println("  User B cart ${cartFromUserB.items()}  ${cartFromUserB.shortId}")
    println("  NetworkClient still ${networkFromApp.shortId}")
}

private fun assertSame(label: String, actual: Any, expected: Any) {
    if (actual === expected) {
        println("PASS  $label")
        println("      ${actual.shortId}")
    } else {
        error("FAIL  $label\n      left=${actual.shortId}\n      right=${expected.shortId}")
    }
}

private fun assertNotSame(label: String, actual: Any, other: Any) {
    if (actual !== other) {
        println("PASS  $label")
        println("      ${actual.shortId}")
        println("      ${other.shortId}")
    } else {
        error("FAIL  $label\n      both were ${actual.shortId}")
    }
}
