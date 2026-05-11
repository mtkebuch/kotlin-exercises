package org.example

fun main() {

    print("Enter first product price: ")
    val product1 = readlnOrNull()?.toIntOrNull() ?: 0

    print("Enter second product price: ")
    val product2 = readlnOrNull()?.toIntOrNull() ?: 0

    print("Enter third product price: ")
    val product3 = readlnOrNull()?.toIntOrNull() ?: 0

    val prices = listOf(product1, product2, product3)
    println("Prices list: $prices")

    if (product1 == 0) {
        println("First product is a gift!")
    }
    if (product2 == 0) {
        println("Second product is a gift!")
    }
    if (product3 == 0) {
        println("Third product is a gift!")
    }

    //Sum
    val total = product1 + product2 + product3
    println("Total price: $total")

    //VIP discount
    var finalTotal = total.toDouble()
    if (total > 100) {
        println("VIP Status")
        finalTotal = total * 0.9
        println("Discounted total:$finalTotal")
    }
    //Status
    val status =
        if (finalTotal <= 50) {
            "Economy purchase"
        } else if (finalTotal <= 100) {
            "Standard purchase"
        } else {
            "Premium purchase"
        }
    println("Status: $status")

}

