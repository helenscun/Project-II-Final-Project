# CS 341 Game World

## How to run (Eclipse / IntelliJ / command line)
- Put `src/*.java` in your source folder, `test/*.java` in a test folder (JUnit 5 on the classpath),
  and keep the `images/` folder in the **project root** (the working directory).
- Run `myMain`. The yellow triangle (type A) is selected at start. TAB selects the next object; arrow keys steer it.
- `images/Type_B_Up.png` was named `Type_B__Up.png` (double underscore) in the files provided - rename if yours differs.

## Design pattern justification (paste into Canvas)

I used the **Strategy** pattern as the main pattern and a **Factory** pattern to create objects.
Each GameObject has to behave differently (bounce up/down, bounce left/right, wander, stay still, or obey the
keyboard), and an object must switch between its own behavior and user control when the TAB key changes the
selection. With Strategy, the decision "which way do I go next?" is placed behind the `MovementStrategy`
interface, and `BounceStrategy`, `WanderStrategy`, `StationaryStrategy` and `UserControlStrategy` each implement it.
A GameObject simply asks its current strategy for a direction, so selecting or deselecting an object is just a
matter of choosing a different strategy; no `if (type == ...)` code is needed. The `GameObjectFactory` hides which
concrete subclass is created, so `myMain` depends only on `GameObject`.

**Encapsulation:** every field is private; position, velocity and selection are changed only through methods
such as `move`, `steer`, `setSelected` and `setVelocity` (which validates its input), and `GameWorld` returns an
unmodifiable list. **Inheritance:** `Type_A/B/C/D_GameObject` extend the abstract `GameObject`, which holds all shared
state and the shared `move` logic (movement, clamping to the world); each subclass only supplies its images, its
autonomous strategy and the directions the user may use. **Polymorphism:** `GameWorld`, `GameView` and
`GameController` only use `GameObject` references, and `GameObject` only uses `MovementStrategy` references, so
new object types or behaviors can be added without changing them. Abstraction is provided by the abstract class
`GameObject` and the interface `MovementStrategy`. The program follows MVC: `GameWorld`/`GameObject` (model),
`GameView` (view), `GameController` (controller).

## Use cases
1. **Launch application** - The user starts the program. A window opens with four objects (A, B, C, D). A, B and C
   start moving on their own; D stays still. The first object (A) is highlighted with a red square.
2. **Steer the selected object** - The user presses an arrow key. The highlighted object moves in that direction
   while the key is held and stops when released. Its image changes to face the direction of travel.
   *Alternate:* a direction the object may not use (e.g. LEFT for A) is ignored.
3. **Select the next object** - The user presses TAB. The highlight moves to the next object (A→B→C→D→A). The
   previously selected object returns to its own autonomous behavior.
4. **Reach a wall** - An autonomous object reverses (A, C) or chooses a new direction (B). A user-controlled object
   simply stops at the wall.
5. **Close application** - The user closes the window and the program exits.

## UML class diagram (Mermaid - paste into mermaid.live or draw.io and export)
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
    class GameWorld {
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
    GameWorld o-- "*" GameObject
    GameView --> GameWorld : reads
    GameController --> GameWorld : updates
    GameController --> GameView : repaints
    GameController ..> KeyBindings
    GameObjectFactory ..> GameObject : creates
    GameObjectFactory ..> ObjectType
    GameWindow *-- GameView
    GameWindow *-- GameController
    myMain ..> GameWorld
    myMain ..> GameObjectFactory
    myMain ..> GameWindow
```
