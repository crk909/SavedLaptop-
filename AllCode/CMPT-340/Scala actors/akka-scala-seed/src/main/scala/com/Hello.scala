package com
import akka.actor._

class HelloActor(name: String) extends Actor {
    def receive = {
        case "hello" => println("hello I'm %s".format(name))
        case _      => println("huh? Said the %s".format(name))
    }
}

object Hello extends App{
    val system = ActorSystem("HelloSystem")

    val helloCat = system.actorOf(Props(new HelloActor("the cat named Fred")), name = "helloCat")
    val helloDog = system.actorOf(Props(new HelloActor("the dog named Pizza")), name = "helloDog")

    helloCat ! "hello"
    helloDog ! "buenos dias"

    helloDog ! "hello"
    helloCat ! "frick"

    helloCat ! PoisonPill
    
}

