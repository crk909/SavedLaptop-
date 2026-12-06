import akka.actor._

object problem2 extends App{
  case class ShuffleMessage(deck: List[Any], numShuffle: Int, isOut: Boolean)
  case class ToSplit(deck: List[Any], faroShuffler: ActorRef) //Check
  case class ShuffleOut(isOut: Boolean)
  case class SplitList(deck: List[Any])
  case class BeginCollecting(shufflerName: ActorRef, numCards: Int) //Check
  case class SendCard(a: Any)
  case class ShuffledDeck(resultDeck: List[Any])



  class CardCollector extends Actor{
    var resultList: List[Any] = null
    var expectedCards = 0
    var shuffler: ActorRef = null

    def receive: PartialFunction[Any, Unit] = {
      case BeginCollecting(shufflerName, numCards) => {
        resultList = null
        expectedCards = numCards
        shuffler = shufflerName
      }
      case SendCard(a) => {
        if (resultList == null) {
          resultList = List(a)
          expectedCards -= 1
        }
        else{
          resultList = resultList :+ a
          expectedCards -= 1
          if (expectedCards == 0) {
            shuffler ! ShuffledDeck(resultList)
          }
        }
      }
      case _ => {
        println("Invalid request to CardCollector")
        context.system.terminate()
      }
    }
  }



  class Splitter extends Actor{
    var midpoint: Int = 0
    var l1: List[Any] = List()
    var l2: List[Any] = List()
    def receive: PartialFunction[Any, Unit] = {
      case ToSplit(deck, faroShuffler) => {
        //Create List1 and List2
        if (deck.length % 2 != 0) {
          println("List must be even length")
          context.system.terminate()
        }
        else {
          midpoint = deck.length / 2
          l1 = deck.take(midpoint)
          l2 = deck.drop(midpoint)
          faroShuffler ! SplitList(l1)
          faroShuffler ! SplitList(l2)
        }
      }

      case _ => {
        println("Invalid request to Splitter")
        context.system.terminate()
      }
    }
  }

  class FaroShuffler extends Actor {
    var list1: List[Any] = null
    var list2: List[Any] = null
    var collector = context.actorOf(Props[CardCollector])
    var out = false
    def receive: PartialFunction[Any, Unit] = {

      case SplitList(deck) => {
        if (list1 == null) list1 = deck
        else {
          collector ! BeginCollecting(context.parent, 2 * list1.length)
          list2 = deck
          //Do operation here, sending cards one at a time
          def interleave[A](l1: List[A], l2: List[A]): List[A] = (l1,l2) match {
            case (a :: as, b :: bs) => {
              collector ! SendCard(a)
              collector ! SendCard(b)
              interleave(as,bs)
            }
            case _ => Nil
          }
          if (out) interleave(list1, list2)
          else interleave(list2, list1)

          //Output done, reset lists
          list1 = null
          list2 = null
        }
      }
      case ShuffleOut(isOut) => {
        out = isOut
      }
      case _ => {
        println("Invalid request to FaroShuffler")
        context.system.terminate()
      }
    }
  }

  class Shuffler extends Actor {
    var splitter: ActorRef = context.actorOf(Props[Splitter])
    var faroShuf: ActorRef = context.actorOf(Props[FaroShuffler])
    var numShuf: Int = 0

    def receive: PartialFunction[Any, Unit] = {

      case ShuffleMessage(deck, numShuffle, isOut) => {
        faroShuf ! ShuffleOut(isOut)
        splitter ! ToSplit(deck, faroShuf)
        numShuf = numShuffle
      }
      case ShuffledDeck(deck) => {
        numShuf -= 1
        if (numShuf == 0) {
          context.parent ! ShuffledDeck(deck)
          context.stop(self)
        }
        else{
          splitter ! ToSplit(deck, faroShuf)
        }
      }
      case _ => {
        println("Invalid request to Shuffler")
        context.system.terminate()
      }
    }
  }



  class Client extends Actor {
    def receive: PartialFunction[Any, Unit] = {
      case ShuffleMessage(deck, numShuffle, isOut) => {
        println("InitialDeck is: " + deck)
        //Create shuffler, pass message to them
        val shuffler = context.actorOf(Props[Shuffler])
        shuffler ! ShuffleMessage(deck, numShuffle, isOut)
      }
      case ShuffledDeck(deck) => {
        println("shuffled deck : " + deck)
        context.stop(self)
        context.system.terminate()
      }
      case _ => {
        println("Invalid request to client")
        context.system.terminate()
      }
    }

  }

    //Create system and call client

  val system = ActorSystem("ShufflingCards")
  val client = system.actorOf(Props[Client], "client")
  // For test cases change this number
  val baseDeck = List(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16)
  client ! ShuffleMessage(List(1,2), 2, false)
}

//Outshuffle 3 expected
//0 -> (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16)
//1 -> (1, 9, 2, 10, 3, 11, 4, 12, 5, 13, 6, 14, 7, 15, 8, 16)
//2 -> (1, 5, 9, 13, 2, 6, 10, 14, 3, 7, 11, 15, 4, 8, 12, 16)
//3 -> (1, 3, 5, 7, 9, 11, 13, 15, 2, 4, 6, 8, 10, 12, 14, 16)

//Inshuffle
//0 -> (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16)
//1 -> (9, 1, 10, 2, 11, 3, 12, 4, 13, 5, 14, 6, 15, 7, 16, 8)
//2 -> (13, 9, 5, 1, 14, 10, 6, 2, 15, 11, 7, 3, 16, 12, 8, 4)
//3 -> (15, 13, 11, 9, 7, 5, 3, 1, 16, 14, 12, 10, 8, 6, 4, 2)
