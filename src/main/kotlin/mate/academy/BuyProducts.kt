package mate.academy

fun main() {
    val client = "Mary"
    val price = 30
    val quantity = 3

    println(getTotalPriceMessage(client, price, quantity))
}

fun getTotalPriceMessage(client: String, price: Int, quantity: Int): String {
    val finalPrice = "$client has to pay cost: ${price * quantity} per $quantity products"
    return finalPrice
}
