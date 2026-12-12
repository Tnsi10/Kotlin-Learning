fun main() {
  
 var a: String = readln()
  //When and else
  when (a) {
    "how are you" -> println("im fine whats about you?")
    "Who are you" -> println("oh my name is tnsi")
     else -> println("?")
  }

  //If and else
  if (a == "how are you") println("im fine whats about you?")
  else if (a == "Who are you") println("oh my name is tnsi")
  else println("?")
 }
