import Character.*
import Class.*
import races.*
import constants.*

fun main() {
    println("=== Character Creation Test ===")
    
    // Create instances of different classes
    val warrior = Warrior()
    val cleric = Cleric()
    val mage = Mage()
    
    // Create instances of different races
    val human = Human()
    
    // Test creating characters with different combinations
    println("\n--- Creating a Human Warrior ---")
    val humanWarrior = Character(StartOption.ADVENTURER, human, warrior)
    println("Character created successfully!")
    
    println("\n--- Creating a Human Cleric ---")
    val humanCleric = Character(StartOption.CLASSIC, human, cleric)
    println("Character created successfully!")
    
    println("\n--- Creating a Human Mage ---")
    val humanMage = Character(StartOption.HEROIC, human ,mage)
    println("Character created successfully!")
    
    // Test accessing character properties
    println("\n--- Testing Character Properties ---")
    println("Warrior weapons: ${humanWarrior.characterClass.weapons}")
    println("Warrior armors: ${humanWarrior.characterClass.armors}")
    println("Warrior magic: ${humanWarrior.characterClass.magic}")
    
    println("Cleric weapons: ${humanCleric.characterClass.weapons}")
    println("Cleric armors: ${humanCleric.characterClass.armors}")
    
    println("Mage weapons: ${humanMage.characterClass.weapons}")
    println("Mage armors: ${humanMage.characterClass.armors}")
    
    println("Human movement: ${humanWarrior.race.moviment}")
    println("Human infravision: ${humanWarrior.race.infravision}")
    println("Human alignment: ${humanWarrior.race.alignment}")
    
    println("\n=== Test completed successfully! ===")
}