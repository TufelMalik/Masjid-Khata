package com.techquantum.masjidkhata.utils

fun formatIndianAmount(amount: Double): String {
    val isNegative = amount < 0
    val absAmount = kotlin.math.abs(amount)
    
    val amountLong = absAmount.toLong()
    val amountStr = amountLong.toString()
    val len = amountStr.length
    
    val formattedInt = if (len <= 3) {
        amountStr
    } else {
        val lastThree = amountStr.substring(len - 3)
        val remaining = amountStr.substring(0, len - 3)
        val sb = StringBuilder()
        var i = remaining.length - 1
        var count = 0
        while (i >= 0) {
            sb.append(remaining[i])
            count++
            if (count == 2 && i > 0) {
                sb.append(",")
                count = 0
            }
            i--
        }
        sb.reverse().toString() + "," + lastThree
    }
    
    val sign = if (isNegative) "-" else ""
    return sign + formattedInt
}
