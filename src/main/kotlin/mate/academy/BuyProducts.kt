package mate.academy

fun getTotalPriceMessage(client: String, price: Int, quantity: Int): String {
    val finalPrice = "$client has to pay cost $ ${price * quantity} per $quantity products"
    return finalPrice
}
