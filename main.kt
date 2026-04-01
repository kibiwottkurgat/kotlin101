/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
  
//student Information

 //  task1.1

  //  var studentname = "kibiwott joshua" //mutable

  // val studentId = 2024001 //immutable

 // var GPA = 3.75 //mutable

 // val isEnrolled = true //immutable

 // var middleinitial:Char = 'k' 

    

 // val output= "student: $studentname $middleinitial (ID:$studentId) has a GPA $GPA and is enrolled"

    

// var phoneNumber:String?=null



//fun main(){

// print(output)

    



//section 2



//fun displayMenu() {

 //println("Menu")

 //println("View Profile")

//println("Edit Settings")

//println("Logout")






//fun main() {

//displayMenu()







//task 2.2

//fun calculateDiscount(price: Double, discountpercent: Double):Double{

    //return price - (price * discountpercent / 100)



//fun main(){

    //val originalprice = 100.0

    //val discount = 10.0

    //val discountprice = calculateDiscount(originalprice, discount)

     

     //println("discount price : $discount ")



// 1. Function to convert a numerical score to a letter grade
// fun getGrade(score: Int): String {
//     return when {
//      score in 80..100 -> "A"

//      score  in 65..79 -> "B"

//      score  in 50..64 -> "C"

//       score  in 35..49 -> "D"

//         else -> "F"
//     }
// }

// // 2. Function to check if a number is even
// fun isEven(number: Int): Boolean {
//     return number % 2 == 0
// }

// 3. The "Main" function where everything actually runs
// fun main() {
//     val myScore = 80
//     val myNumber = 4

//     // Printing the results
//     println("The grade for $myScore is: ${getGrade(myScore)}")
//     println("Is $myNumber even? ${isEven(myNumber)}")
// }



//4.
// The function you created to check the temperature logic
fun checkTemperature(temperature: Int) {
    if (temperature > 30) {
        println("Hot day")
    } else if (temperature in 20..30) {
        println("Perfect weather")
    } else {
        println("Cool day")
    }
}

// The main function - the entry point of the program
fun main() {
    println("--- Temperature Checker ---")
    
    // Testing different scenarios
    print("Testing 35 degrees: ")
    checkTemperature(35)
    
    print("Testing 25 degrees: ")
    checkTemperature(25)
    
    print("Testing 15 degrees: ")
    checkTemperature(15)
}