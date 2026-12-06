object Main {
  def main(args: Array[String]): Unit = {
    println("Hello world!")
  }
}

//Old NextNum on sorting

//        if (x == 0) {
//          if (child != null)
//            context.parent ! SendBack(0)
//          else child ! NextNum(0)
//        }
//        if (hasNum){
//          if (child == null){ //Create child
//            child = context.actorOf(Props[Filter])
//          }
//Not sure if this works, can replace with more verbose solution if error
//          child ! NextNum(storedNum.max(x))
//          storedNum = storedNum.min(x)
//        }
//        else storedNum = x