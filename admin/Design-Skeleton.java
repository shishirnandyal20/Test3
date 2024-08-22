classDiagram
    class Game {
        - List~Player~ players
        - Facade facade
        - int currentPlayerIndex
        + Game(List~Player~ players)
        + startGame()
        + nextTurn()
        + isGameOver() boolean
        + declareWinner() Player
    }
    
    class Player {
        - String name
        - Building building
        - List~Ability~ abilities
        - List~Bonus~ bonuses
        - int score
        + Player(String name)
        + takeTurn()
        + placeTile(Tile tile, int row, int column)
        + useAbility(Ability ability)
        + calculateScore() int
    }
    
    class Dice {
        - Color color
        + Dice(Color color)
        + roll() Color
    }
    
    class Tile {
        - int size
        - boolean isUsed
        + Tile(int size)
        + placeOn(Building building, int row, int column)
    }
    
    class Facade {
        - List~Tile~ availableTiles
        + Facade()
        + selectTile(List~Dice~ dice) Tile
        + replenishTiles()
    }
    
    class Building {
        - Cell[][] grid
        + Building()
        + placeTile(Tile tile, int row, int column)
        + checkRowCompletion(int row) boolean
        + checkColumnCompletion(int column) boolean
    }
    
    class Ability {
        - AbilityType type
        - int level
        - boolean isUsed
        + Ability(AbilityType type)
        + activate()
    }
    
    class Bonus {
        - Color color
        - boolean isUsed
        + Bonus(Color color)
        + applyBonus()
    }
    
    class Cell {
        - boolean hasTile
        - boolean hasWindow
        + Cell()
    }
    
    enum Color {
        RED
        BLUE
        PURPLE
        GREEN
        YELLOW
        WHITE
    }
    
    enum AbilityType {
        REROLL
        EXTRA_WINDOW
        EXTRA_TILE
        CHANGE_COLOR
        REUSE_TILE
    }
    
    Game "1" o-- "many" Player
    Game "1" -- "1" Facade
    Player "1" -- "1" Building
    Player "1" o-- "many" Ability
    Player "1" o-- "many" Bonus
    Facade "1" o-- "many" Tile
    Player "1" ..> "many" Dice : uses
    Tile "1" ..> "1" Cell : occupies
    Building "1" o-- "many" Cell




