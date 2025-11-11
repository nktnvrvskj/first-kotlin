//import kotlin.random.Random
//
//class Character(var name: String, var health: Int, var attack: Int){
//    val maxHealth: Int = 100
//    var isAlive: Boolean = true
//    var shield: Boolean = false
//
//    fun takeDamage(damage: Int){
//        if (shield){
//            health -= (damage/2)
//            println("Player $name resistance x2 damage. And Take ${damage/2}")
//
//        }else{
//            health -= damage
//            println("Player $name take $damage damage ")
//        }
//        if (health <= 0){
//            isAlive = false
//            println("Player $name ded inside")
//        }
//    }
//
//    fun attack(target: Character){
//        if (!isAlive){
//            println("You already ded inside, you cant fight anymore")
//            return
//        }
//        println("$name beat ${target.name}")
//        val damage = calculateDemetre(attack)
//        target.takeDamage(damage)
//    }
//
//    fun calculateDemetre(baseAttack: Int): Int{
//        val variation = Random.nextInt(80,121)
//       return (baseAttack * variation)/100
//    }
//    fun heal(amount: Int){
//        if (!isAlive) return
//        health = minOf((health+amount), maxHealth)
//        println("player $name healing by $amount HP: $health / $maxHealth")
//    }
//
//
//}
//
//class Item(
//    val id: String,
//    val name: String,
//    val description: String,
//    val value: Int = 0,
//    val useEffect: (Player) -> Unit = {}
//){
//    fun use(player: Player){
//        println("Used $name")
//        useEffect(player)
//    }
//
//    fun displayInfo(){
//        println("$name - $description (Cost: $value)")
//    }
//}
//class  Inventory{
//    private val items = mutableListOf<Item>()
//
//    fun addItem(item: Item){
//        items.add(item)
//        println("Item ${item.name} added to inventory")
//    }
//    fun removeItem(index: Int): Boolean{
//        if (index in 0 until items.size){
//            val removedItem =items.removeAt(index)
//            println("Item ${removedItem.name} deleted from inventory")
//            return true
//        }
//        println("Item don't exists")
//        return false
//    }
//
//    fun useItem(index: Int, player: Player): Boolean{
//        if (index in 0 until items.size){
//            val item = items[index]
//            item.use(player)
//            items.removeAt(index)
//
//            return true
//        }
//        println("Item don't exists")
//        return false
//    }
//}
//
//fun main(){
//
//}