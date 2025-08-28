class CollectionTest {
    //코틀린에서 대표적인 collection은
    /*
        listOf(), setOf(), mapOf() : 기본이 Immutable

        mutableListOf(), mutableSetOf(), mutableMapOf()
        mutable타입의 collection

     */

    fun sample1() {
        //객체 타입, 참조자료형은 val로 정하는것이 좋다
        val nums = mutableListOf<Int>(1, 2, 3)
        nums.add(3)
        nums.add(4)
        println(nums)
    }

    fun sample2() {
        val nums = mutableSetOf(1, 2, 3)
        nums.add(3)
        nums.add(4)
        println(nums)
    }

    fun sample3() {
        val nums = mutableMapOf(1 to "One", 2 to "Two", 3 to "Three")
        nums[4] = "Four"
        nums.put(5, "Five")
        //map에서 값을 하나씩 꺼내는 방법
        for ((k, v) in nums) {
            println("$k: $v")
        }
        //2
        nums.forEach { (k, v) -> println("$k:: $v") }
        //3 Entry 객체이용
        for (entry in nums.entries) {
            println("${entry.key} -> ${entry.value}")
        }
    }

    fun sample4() {
        //일반함수
        val f1 = fun() {println("Hello world!")}
        // 람다식
        val f2: () -> Unit = {println("Hello world!")}
        // fun() 이것이 () -> Unit =
    }
}