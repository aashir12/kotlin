package assignment2

import javax.inject.Inject

/** Session tier. The same cart is shared by every screen while this user is logged in. */
@UserScope
class ShoppingCartRepository @Inject constructor() {
    private val items = mutableListOf<String>()

    fun addItem(item: String) {
        items += item
    }

    fun items(): List<String> = items.toList()
}
