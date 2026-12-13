# Project-II-Final-Project

A Java Swing application for CS 341 (Software Engineering). Four animated shapes move around a canvas, and the user can take control of any one of them.

| Type | Shape | Moves on its own | When selected (arrow keys) |
|------|-------|------------------|----------------------------|
| A | Yellow triangle | Up and down, bouncing off walls | Up / down only |
| B | Red shape | Wanders up, down, left and right | All four directions |
| C | Purple triangle | Left and right, bouncing off walls | Left / right only |
| D | Blue dome | Stays still | All four directions |

## Controls

| Key | Action |
|-----|--------|
| **TAB** | Select the next object (A → B → C → D → A) |
| **Arrow keys** | Move the selected object (hold to move, release to stop) |

The selected object is outlined with a red square. When an object loses the highlight it goes back to its own behavior. Objects stop at the window edges.

## Requirements

- Java 8 or newer (developed on Java 21)
- JUnit 5 to run the tests (included in Eclipse and IntelliJ)

## Project layout

```
Project-II-Final-Project/
├── src/        application code
├── test/       JUnit 5 tests
├── images/     the provided .png files (must stay in the project root)
├── .project, .classpath    Eclipse project files
└── README.md
```

## Running

**Eclipse:** File → Import → General → Existing Projects into Workspace, select the `Project-II-Final-Project` folder, then run `myMain`.

**Command line** (from the project root, so `images/` is found):

```
javac -d bin src/*.java
java -cp bin myMain
```

> The program loads images using the relative path `images/...`, so it must be run with the project root as the working directory.

## Running the tests

In Eclipse: right-click the `test` folder → Run As → JUnit Test. The tests cover movement rules for each type, user control and its restrictions, returning to original behavior on deselection, wall handling, TAB selection and wrap-around, the factory, and key bindings.

## Architecture

The code follows Model-View-Controller.

| Role | Classes |
|------|---------|
| Model | `Project-II-Final-Project`, `GameObject`, `Type_A/B/C/D_GameObject`, `SpriteSet`, `Direction` |
| View | `GameView` (draws objects and the highlight) |
| Controller | `GameController` (timer loop and key handling), `KeyBindings` |
| Wiring | `GameWindow`, `myMain` |

**Design patterns**
- **Strategy:** `MovementStrategy` is implemented by `BounceStrategy`, `WanderStrategy`, `StationaryStrategy` and `UserControlStrategy`. Selecting or deselecting an object swaps which strategy it uses.
- **Factory:** `GameObjectFactory.create(ObjectType, x, y)` builds the right subclass.

**OOP pillars**
- *Encapsulation:* all fields are private, and state changes only through methods that validate their input.
- *Abstraction:* the abstract class `GameObject` and the interface `MovementStrategy`.
- *Inheritance:* the four types extend `GameObject`, which holds the shared state and movement logic.
- *Polymorphism:* the world, view and controller use only `GameObject` references, and `GameObject` uses only `MovementStrategy`.

## UML class diagram

```mermaid
classDiagram
    direction TB
    class Direction {
        <<enumeration>>
        NONE
        UP
        LEFT
        DOWN
        RIGHT
        +getDx() int
        +getDy() int
        +opposite() Direction
        +moving()$ Direction[]
    }
    class MovementStrategy {
        <<interface>>
        +nextDirection(GameObject, Rectangle) Direction
    }
    class StationaryStrategy
    class BounceStrategy {
        -heading : Direction
    }
    class WanderStrategy {
        -heading : Direction
        -ticksLeft : int
    }
    class UserControlStrategy {
        -allowed : Set~Direction~
        -requested : Direction
        +request(Direction)
        +release(Direction)
        +reset()
    }
    class SpriteSet {
        -icons : Map~Direction, Icon~
        +get(Direction) Icon
        +supports(Direction) boolean
    }
    class GameObject {
        <<abstract>>
        -x : int
        -y : int
        -velocity : int
        -direction : Direction
        -facing : Direction
        -selected : boolean
        +move(Rectangle)
        +steer(Direction)
        +release(Direction)
        +setSelected(boolean)
        +isAtEdge(Direction, Rectangle) boolean
        +getTypeName()* String
    }
    class Type_A_GameObject
    class Type_B_GameObject
    class Type_C_GameObject
    class Type_D_GameObject
    class GameObjectFactory {
        +create(ObjectType, int, int)$ GameObject
    }
    class ObjectType {
        <<enumeration>>
        A
        B
        C
        D
    }
    class Project-II-Final-Project {
        -objects : List~GameObject~
        -selectedIndex : int
        +add(GameObject)
        +update()
        +selectNext()
        +getSelected() GameObject
    }
    class GameView {
        +paintComponent(Graphics)
    }
    class GameController {
        +actionPerformed(ActionEvent)
        +keyPressed(KeyEvent)
        +keyReleased(KeyEvent)
    }
    class KeyBindings {
        +directionFor(int)$ Direction
    }
    class GameWindow
    class myMain

    MovementStrategy <|.. StationaryStrategy
    MovementStrategy <|.. BounceStrategy
    MovementStrategy <|.. WanderStrategy
    MovementStrategy <|.. UserControlStrategy
    GameObject <|-- Type_A_GameObject
    GameObject <|-- Type_B_GameObject
    GameObject <|-- Type_C_GameObject
    GameObject <|-- Type_D_GameObject
    GameObject o-- "1" MovementStrategy : autonomous
    GameObject *-- "1" UserControlStrategy : user control
    GameObject *-- "1" SpriteSet
    GameObject ..> Direction
    Project-II-Final-Project o-- "*" GameObject
    GameView --> Project-II-Final-Project : reads
    GameController --> Project-II-Final-Project : updates
    GameController --> GameView : repaints
    GameController ..> KeyBindings
    GameObjectFactory ..> GameObject : creates
    GameObjectFactory ..> ObjectType
    GameWindow *-- GameView
    GameWindow *-- GameController
    myMain ..> Project-II-Final-Project
    myMain ..> GameObjectFactory
    myMain ..> GameWindow
```

## Adding a new object type

1. Add images to `images/` named `Type_E_<Up|Down|Left|Right>.png`.
2. Create `Type_E_GameObject extends GameObject`, passing its images, an autonomous `MovementStrategy`, and the directions the user may use.
3. Add a value to `ObjectType` and a case in `GameObjectFactory`.

No changes are needed in the world, view or controller.

## Notes

- In the provided images, "Left" and "Right" in the file names are the reverse of the way the shapes point (`Type_C_Left.png` points right). `SpriteSet.fileSuffix` handles this in one place.
- The file `Type_B__Up.png` (double underscore) was renamed to `Type_B_Up.png`.
