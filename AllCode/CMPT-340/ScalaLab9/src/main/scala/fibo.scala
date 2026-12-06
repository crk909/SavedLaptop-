import akka.actor._

object Problem1_Version2 extends App{
    case class Compute(n: Int)
    case class Result(n: Int)

    class Fibonacci extends Actor {
        var numOfResults = 0;
        var fibN = 0;

        def receive: PartialFunction[Any,Unit] = {
            case Compute(x) => {
                if(x == 1 || x == 0)
                    context.parent ! Result(x)
                else if (x > 1) {
                    val sub1 = Compute(x - 1)
                    val sub2 = Compute(x - 2)
                    val child1 = context.actorOf(Props[Fibonacci])
                    val child2 = context.actorOf(Props[Fibonacci])
                    child1 ! sub1
                    child2 ! sub2
                    numOfResults = 1
                }

            }
            case Result(x) => {
                fibN += x
                if (numOfResults == 0){
                    context.parent ! Result(fibN)
                    sender() ! PoisonPill
                    context.stop(self)
                }
                else
                    numOfResults -= 1
            }
            case _ => {
                println("Invalid request")
                context.system.terminate()
            }
        }
    }

    class Client extends Actor{

        def receive: PartialFunction[Any, Unit] = {
            case Result(x) => {
                println(x+".")

                sender()! PoisonPill
                context.stop(self)
                context.system.terminate()
            }

            case Compute(x) => {
                print("The " + x + "th Fibonacci number is ")
                val fib = context.actorOf(Props(classOf[Fibonacci]), "Fibonacci")
                fib ! Compute(x)
            }

            case _ => {
                println("Invalid request")
                context.system.terminate()
            }


        }
    }



  val system = ActorSystem("ActorFibonacci1")
  val client = system.actorOf(Props[Client], "client")
  // For test cases change this number
  client ! Compute(5)




}
