import akka.actor._

object problem1 extends App{

  case class NextNum(x: Int);
  case class SendBack(x: Int);
  case class SendList(x: List[Int])

  class Filter extends Actor {
    var storedNum = 0
    var child: ActorRef = null

    def receive: PartialFunction[Any, Unit] = {
      case NextNum(x) => {
        if (child == null) child = context.actorOf(Props[Filter])

        if (storedNum != 0){
          if (x == 0) child ! NextNum(0)
          else{
            child ! NextNum(storedNum.max(x))
            storedNum = storedNum.min(x)
          }
        }

        else{
          if(x == 0){
            context.parent ! SendBack(0)
          }
          else storedNum = x
        }

      }

      case SendBack(x) => {
        context.parent ! SendBack(storedNum)
        storedNum = x
        if (storedNum == 0){
          child ! PoisonPill
          context.parent ! SendBack(0)
          context.stop(self)
        }
      }
      case _ => {
        println("Invaliv request")
        context.system.terminate()
      }

    }
  }

  class Client extends Actor{
    var results: List[Int] = List()
    def receive: PartialFunction[Any, Unit] = {
      case SendBack(x) => {
        if (x == 0){
          //When 0 returns, all other numbers have been added, so print resulting list
          println("The sorted list is " + results)
          context.stop(self)
          context.system.terminate()
        }
        else{
          //Append to list
          results = results :+ x
        }

      }
      case SendList(x) => {
        val child = context.actorOf(Props(classOf[Filter]), "Filter")
        for (
          element <- x
        ) yield child ! NextNum(element)
        println("Initial list is:   " + x)
      }
      case _ => {
        println("Invalid request to client")
        context.system.terminate()
      }
    }
  }




  //Create system and call client

  val system = ActorSystem("ActorSorting")
  val client = system.actorOf(Props[Client], "client")
  // For test cases change this number
  val unsortedList = List(1,0)
  client ! SendList(unsortedList)
}