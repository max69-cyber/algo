package leetcode

// O(n) overall time, O(n) memory for class
class Cashier(val n: Int, val discount: Int, val products: IntArray, val prices: IntArray) {
    private var billCount = 1
    // O(n)
    val productsPrices: Map<Int, Int> = products.zip(prices).toMap()

    // but O(1) memory for method
    fun getBill(product: IntArray, amount: IntArray): Double {
        var res: Double = 0.toDouble()
        // O(n)
        for (i in product.indices) {
            val price = productsPrices[product[i]] ?: 0
            res += price * amount[i]
        }

        if (billCount % n == 0) res *= ((100.toDouble() - discount.toDouble()) / 100.toDouble())
        billCount++

        return res
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * var obj = Cashier(n, discount, products, prices)
 * var param_1 = obj.getBill(product,amount)
 */