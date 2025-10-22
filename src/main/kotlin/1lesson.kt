//import kotlin.random.Random
//
//fun main(){
//    println("привет моя стора на kotlin")
//    println("добро пожаловать")
//
//    var playerName: String = "Oleg"
//    val maxHealth: Int = 100
//
//    println(playerName)
//
//    var currentHealth: Int = 100
//
//    var playerAttack: Int = 15
//
//    var isAlive: Boolean = true
//
//    var  gold: Int = 50
//
//    println("игрок $playerName входит в игру")
//    println("Здоровье: $currentHealth / $maxHealth")
//    println("всего монет: $gold")
//    println("жив ли : $isAlive")
//
//    println("\n >>> $playerName наступает на ловушку! <<<")
//    val trapDamage: Int = 35
//
//    currentHealth -= trapDamage
//
//    if(currentHealth <= 0){
//        isAlive = false
//        println("игрок $playerName погиб ")
//    }else{
//        println("$playerName Выжил! осталось здаровья: $currentHealth")
//    }
//
//    val damegeVariation = Random.nextInt(80,121)
//
//    val acrualDemege = (playerAttack * damegeVariation) / 100
//
//    val monstrName: String = "тун тун тун Сахур"
//    var monstrHealth: Int = 50
//    var monstrAttack: Int = 12
//
//    monstrHealth -= acrualDemege
//    println("$playerName наносит $monstrName $acrualDemege урон")
//    if(monstrHealth <= 0){
//        println("$monstrName пал в бою")
//    }else{
//        println("$monstrName всe ещё жию осталось $monstrHealth здоровья ")
//    }
//
//    currentHealth -= monstrAttack
//
//    isAlive = currentHealth > 0
//    if (!isAlive){
//        println("$monstrName победил")
//    }else{
//        println("$playerName получает $monstrAttack урон! \n Осталось $currentHealth здоровья")
//    }
//
//
//    var healingpotion: Int = 1
//    var healing: Int = 10
//
//    if (healingpotion >= 1){
//        healingpotion -=1
//        currentHealth += healing
//        println("Игрок $playerName использовал зелье исциления востоновил $healing здаровья ")
//    }else{
//        println("Игрок $playerName попытался использовать зелье исцеления только у него их нет")
//    }
//}