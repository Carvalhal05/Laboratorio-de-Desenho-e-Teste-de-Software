<h1 align="center">
LDTS_L12G05:
</h1>

- Our project will be the implementation of a variation of the game "Snake".
- In it, the snake will have standard movement, being able to navigate around the map.
- The ultimate goal of the game is to pass all 3 levels (reach 35 points).
- The game will feature various mechanics, such as movement speed, size changing, coins with different effects, and difficulty levels.
- This project was developed by Ana Carvalhal (up202305274@fe.up.pt), Bogos Sismanoglu (up202201389@fe.up.pt), and Luísa Claro (up202303917@fe.up.pt), within the scope of the LDTS 24/25 course project.

## FEATURES

- **Main Menu:** An initial screen featuring the presentation of the game, where it will be possible to select:
    - Play: Starts the game
    - Info: Shows game information, such as coin effects and points required for each level
    - Exit: Closes the game

- **Level:** Three types of levels will be implemented (easy, medium, hard). Game speed and the amount of coins will be assigned according to the level's difficulty. At the start of each level:
    - Easy: 2 red coins and 8 coins of any other color, with a game speed = 250 milliseconds
    - Medium: Added 5 red coins and 10 of any other color, with a game speed = 150 milliseconds
    - Hard: Added 10 red coins and 5 of any other color, with a game speed = 100 milliseconds

- **Movement:** The snake will have basic mobility: up, down, left, and right. It will be controlled by the user using the keyboard arrow keys.

- **Coins:** Throughout the game, coins will spawn randomly across the map. Coins of different colors and functionalities will be implemented:
    - Yellow (standard): The snake earns one point and grows by one "segment"
    - Orange: The snake earns one point and grows by two "segments"
    - Green: The snake loses one "segment"
    - Purple: The snake speeds up
    - Blue: The snake slows down
    - Red: The snake "dies" and the game ends
      Red coins will only be created at the beginning of the level to prevent map clutter, as other coins spawn randomly.
      Additionally, if the snake collects a green coin while having only one segment left, it "dies" and the game ends.

- **Score:** The game ends when the player reaches a certain score: easy = 10p, medium = 25p, and hard = 35p.

- **Speed:** The game will start with a default speed and will increase according to the level or through speed-control coins (blue and purple).

- **Size Changing:** As previously explained, if the snake collects certain coins (yellow/standard, orange, and green), its size changes.

- **Audio:** Music plays in the main menu, and during gameplay, sound effects trigger whenever a coin is collected or when the snake dies.


## DESIGN
Start screen
<p align="center">
<img src="https://github.com/user-attachments/assets/d0e45210-84c7-42b8-906d-b33ac8b11574">
</p>

Game information screen
<p align="center">
<img src="https://github.com/user-attachments/assets/4949f461-1727-4a61-80b8-456a5007bb69">
</p>

Message screens
<p align="center">
<img src="https://github.com/user-attachments/assets/453ea8a5-e9a3-40e5-8440-ff86ac82ebb2">
</p>

Easy, medium, and hard levels
<p align="center">
<img src="https://github.com/user-attachments/assets/2b0722e5-de78-47f7-94ea-b4f7c244e4f8">
</p>

Shortcut to a short video demonstrating gameplay
<p align="center">
<img src="https://github.com/user-attachments/assets/057c2aab-6331-4335-bd22-73ad7ee4f947">
</p>

## UML
<p align="center">
<img src ="https://github.com/user-attachments/assets/88b6ee04-a220-44dd-8297-faa9dcefe276"> 
</p>


## DESIGN PATTERNS

**State**
- Used to manage game states (Menu and Game).
- Complies with:
    - Single Responsibility Principle (SRP): Each state has the single responsibility of controlling game behavior, although we acknowledge that GameState violates SRP
    - Open-Closed Principle (OCP): New states can be added without modifying existing ones
    - Liskov Substitution Principle (LSP): System behaves correctly when replacing instances of one state with another

**MVC (Model-View-Controller)**
- Used to structure the separation between logic (model), visualization, and game control.
- Model:
    - GameState: maintains the game state
    - MenuState: maintains the menu state
- View:
    - GameViewer: renders the game state
    - MenuViewer: renders the menu
    - SnakeViewer: renders the snake
    - CoinViewer: renders the coins
    - MessageViewer: renders messages
    - ScoreViewer: renders the score
- Controller:
    - GameController: manages game inputs
    - MenuController: manages menu inputs


**Strategy**
- Used to implement different level features, for example, through Difficulty.
- Complies with:
    - Single Responsibility Principle (SRP): The Difficulty class has a single responsibility.
    - Open-Closed Principle (OCP): New levels can be added without altering the Difficulty class


**Game Loop**
- Used to continuously update the game state


## CODE SMELLS
- **SRP Violation:** The GameState class violates SRP since it has multiple distinct responsibilities (managing snake, coins, score, and levels)
- **High Coupling:** Classes like Snake, Game, and GameState are heavily interdependent
- **Dependencies:** Too many direct dependencies between classes instead of interfaces
- **Method Access:** Some classes access too many methods from other classes


- Improvements would be required, such as:
    - Splitting GameState into smaller classes with specific responsibilities
    - Reducing coupling between classes
    - Using dependency injection instead of direct coupling
    - Depending on abstractions rather than concrete implementations

**Coverage**



## TESTING
**Coverage report:**

<img src="https://github.com/user-attachments/assets/79623ef8-bcbd-4a10-9c80-718e9b93ce4d">


**Mutation testing report:**

 <img src="https://github.com/user-attachments/assets/62fc3ffd-426a-423c-b6ee-aad7ce10dffb">

https://indigo-mirabel-81.tiiny.site/

## SELF-EVALUATION
- We believe the workload was distributed evenly across the group.
    - Ana focused mainly on general game logic development and unit test implementation.
    - Bogos focused mainly on unit test implementation, the audio system, and the game menu.
    - Luísa focused mainly on general game logic development, UML diagrams, and writing the project README.
- As such:
    - Ana: 33.3%
    - Bogos: 33.3%
    - Luísa: 33.3%
