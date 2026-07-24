/*
 * Course Code: MWD3B (Android)
 * Course Name: Android Development
 * Assignment: Assignment 1
 *
 * This program demonstrates:
 * A. Summing integers from 1 to a specified maximum
 * B. Calculating a factorial iteratively
 * C. Calculating a factorial using a lambda expression
 * D. Calculating a factorial recursively
 */

/*
 * Challenge A
 *
 * Adds all integers starting at 1 and ending at the specified maximum.
 *
 * Example:
 * sumIntegers(5) = 1 + 2 + 3 + 4 + 5 = 15
 */
fun sumIntegers(maximum: Int): Int {
    // The maximum must be at least 1 because the sequence starts at 1.
    require(maximum >= 1) {
        "The maximum number must be 1 or greater."
    }

    var sum = 0

    // Add each number from 1 through maximum to the running total.
    for (number in 1..maximum) {
        sum += number
    }

    return sum
}

/*
 * Challenge B
 *
 * Finds the factorial of a specified integer using an iterative loop.
 *
 * Example:
 * 5! = 5 × 4 × 3 × 2 × 1 = 120
 *
 * Factorial values are returned as Long because they can quickly become
 * larger than the maximum value supported by Int.
 */
fun factorialIterative(number: Int): Long {
    // Negative integers do not have a factorial.
    // A Long can safely store factorial values only through 20!.
    require(number in 0..20) {
        "The factorial number must be between 0 and 20."
    }

    var result = 1L

    // Multiply the result by every integer from 2 through number.
    for (value in 2..number) {
        result *= value.toLong()
    }

    return result
}

/*
 * Challenge C
 *
 * Rewrites the iterative factorial calculation as a lambda expression.
 *
 * The lambda accepts an Int and returns a Long.
 */
val factorialLambda: (Int) -> Long = { number ->
    require(number in 0..20) {
        "The factorial number must be between 0 and 20."
    }

    var result = 1L

    for (value in 2..number) {
        result *= value.toLong()
    }

    // The final expression is automatically returned by the lambda.
    result
}

/*
 * Challenge D
 *
 * Calculates the factorial recursively.
 *
 * A recursive function calls itself with a smaller value until it reaches
 * the base case. The base cases are 0! = 1 and 1! = 1.
 */
fun factorialRecursive(number: Int): Long {
    require(number in 0..20) {
        "The factorial number must be between 0 and 20."
    }

    return if (number <= 1) {
        // Base case stops the recursive calls.
        1L
    } else {
        // Recursive case: n! = n × (n - 1)!
        number.toLong() * factorialRecursive(number - 1)
    }
}

/*
 * The main function is the starting point of the program.
 * It calls and demonstrates all four assignment solutions.
 */
fun main() {
    val maximumNumber = 10
    val factorialNumber = 5

    println("Kotlin Assignment 1")
    println("-------------------")

    println(
        "A. Sum of integers from 1 to $maximumNumber: " +
                sumIntegers(maximumNumber)
    )

    println(
        "B. Iterative factorial of $factorialNumber: " +
                factorialIterative(factorialNumber)
    )

    println(
        "C. Lambda factorial of $factorialNumber: " +
                factorialLambda(factorialNumber)
    )

    println(
        "D. Recursive factorial of $factorialNumber: " +
                factorialRecursive(factorialNumber)
    )
}