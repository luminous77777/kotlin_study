//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
fun main() {
    val name = "Kotlin"
    //TIP 캐럿을 강조 표시된 텍스트에 놓고 <shortcut actionId="ShowIntentionActions"/>을(를) 누르면
    // IntelliJ IDEA이(가) 수정을 제안하는 것을 확인할 수 있습니다.
    println("Hello, $name !")

    for (i in 1..5) {
        //TIP <shortcut actionId="Debug"/>을(를) 눌러 코드 디버그를 시작하세요. 1개의 <icon src="AllIcons.Debugger.Db_set_breakpoint"/> 중단점을 설정해 드렸습니다
        // 언제든 <shortcut actionId="ToggleLineBreakpoint"/>을(를) 눌러 중단점을 더 추가할 수 있습니다.
        println("i = $i")
    }

    val nums:Array<Int> = arrayOf(1,2,3,4,5)
    for (i in 1 until 9) {
        if(i in nums) println("i is $i.")
    }
    if(nums is Int) {println{nums.contentToString()}}

    //코틀린은 switch 문이 없다
    // 대신 사용하는 것으로 when
    when (name) {
        "Kotlin" -> println("Kotlin")
        else -> println("Unknown name")
    }

    for (i in 2..9) {
        for (j in 1..9) {
            println("$i * $j = ${i * j}")
        }
    }
    var sum = add(3,5)
    println("$sum")
    println("${add(3,7)}")

    var a1 = Animal("사자" , 5)
    var a2 = Animal("호랑이", 3)

    println("${a1.name}은 ${a1.age} 살 이다")
    println("${a2.name}은 ${a2.age} 살 이다")

    println(a1)
    println(a2)

    var numberString: Any = 1
    println(numberString)
    numberString = "문자열"
    println(numberString)

    var arrayTest: Array<Any> = arrayOf(1,2,3,"문자",4.0)

    val class1 = CollectionTest()
    class1.sample1()

    val class2 = CollectionTest()
    class2.sample2()

    val class3 = CollectionTest()
    class3.sample3()

}

fun add(a: Int, b: Int): Int {
    return a + b
}



open class Animal(var name: String, var age: Int){
    override fun toString(): String {
        return "[name: ${name}, age: ${age}]"
    }
}

class Dog(name: String, age: Int) : Animal(name = name, age = age) {}

// 코틀린의 변수 선언할 때 사용하는 예약어 var
// val은 => 상수
// 뒤쪽에 자료형을 지정해 줄 수 있다.

//코틀린의 자료형
//Int, Byte, Short, Long, Float, Double, Char, Boolena, String
//전부 참조 자료형
// +, -, *,/, %, >, < , ==, >=, <=, !=, &&, ||, !
//코들린에만 있는 연산자
//in ---> 배열형자료에 값이 포함되어있으면 frue
// ex)
/* var nums: Array<Int> = arrayOf(1,2,3,4,5,6)
    if(list in 5){
    5가 있으면 이곳을 수행
    }

 */
//is ---> 변수의 자료형이 이것인지 확인
//ex)
/* var = num:Int = 1
    if(num is Int) {
        "num"이 Int형이면 이곳을 수행
    }

 */