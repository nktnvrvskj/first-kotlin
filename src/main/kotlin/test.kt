open class Weapon(val name: String,val damage: Int){

    open fun displayinfo(){
        println("${name}(Урон: ${damage})")
    }
}

class MagicWeapon(name: String, damage: Int, val manaCost: Int):Weapon(name,damage) {
    override fun displayinfo(){
        println("${name}(Урон: ${this@MagicWeapon.damage},МААААААНА КАСТ: ${manaCost})")
    }
}
fun main(){
    val characterLevel = 10
    val charactername = "oleg"
    if (characterLevel > 5){
        println("${charactername} опытный парень")
    }else{
        println("${charactername} ещё зелёный.")
    }
    for (i in  1..10){
        println(i)
    }
    println("необходимое количество опыта ${calculateExprience(characterLevel)}")

    val meg = Weapon("МЕЧ",25)

    meg.displayinfo()

    val meeg = MagicWeapon("Меч",25,100)

    meeg.displayinfo()
}
fun calculateExprience(level: Int): Int {
    return level * 100
}