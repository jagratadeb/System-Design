// Strategy Design Pattern is a behavioral design pattern that allows you to
// define a family of algorithms, encapsulate each one, and make them
// interchangeable. This pattern lets the algorithm vary independently from
// clients that use it. 
// 
// In this example, we have different behaviors (talking,
// walking, flying) that can be assigned to different types of robots
// (CompanionRobot and WorkerRobot) at runtime.

interface Talkable {
    void talk();
}

class NormalTalk implements Talkable {
    @Override
    public void talk() {
        System.out.println("Can Talk!");
    }
}

class NoTalk implements Talkable {
    @Override
    public void talk() {
        System.out.println("Cannot Talk!");
    }
}

interface Walkable {
    void walk();
}

class NormalWalk implements Walkable {
    @Override
    public void walk() {
        System.out.println("Can Walk!");
    }
}

class NoWalk implements Walkable {
    @Override
    public void walk() {
        System.out.println("Cannot Walk!");
    }
}

interface Flyable {
    void fly();
}

class NormalFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("Can Fly!");
    }
}

class NoFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("Cannot Fly!");
    }
}

abstract class Robot {
    private Walkable walkBehaviour;
    private Talkable talkBehaviour;
    private Flyable flyBehaviour;

    public Robot(Walkable walkBehaviour, Talkable talkBehaviour, Flyable flyBehaviour) {
        this.walkBehaviour = walkBehaviour;
        this.talkBehaviour = talkBehaviour;
        this.flyBehaviour = flyBehaviour;
    }

    public void walk() {
        walkBehaviour.walk();
    }

    public void talk() {
        talkBehaviour.talk();
    }

    public void fly() {
        flyBehaviour.fly();
    }

    public abstract void projection();
}

class CompanionRobot extends Robot {
    public CompanionRobot(Walkable walkBehaviour, Talkable talkBehaviour, Flyable flybehaviour) {
        super(walkBehaviour, talkBehaviour, flybehaviour);
    }

    public void projection() {
        System.out.println("Displaying friendly companion features...");
    }
}

class WorkerRobot extends Robot {
    public WorkerRobot(Walkable walkBehaviour, Talkable talkBehaviour, Flyable flybehaviour) {
        super(walkBehaviour, talkBehaviour, flybehaviour);
    }

    public void projection() {
        System.out.println("Displaying worker robot features...");
    }
}

class StrategyDesignPattern {
    public static void main(String[] args) {
        Robot companion = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NormalFly());
        companion.walk();
        companion.talk();
        companion.fly();
        companion.projection();

        System.out.println();

        Robot worker = new WorkerRobot(new NormalWalk(), new NoTalk(), new NoFly());
        worker.walk();
        worker.talk();
        worker.fly();
        worker.projection();
    }
}
