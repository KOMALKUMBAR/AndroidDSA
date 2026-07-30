package DSA.neetcode.ArrayHashing

class ContainsDuplicate {
    fun hasDuplicate(nums: IntArray): Boolean {
        val set = HashSet<Int>()
        for (num in nums)
        {
            if (set.contains(num))
            {
                return  true
            }

        }
        return false

    }

}
fun main() {
   val containsDuplicate =ContainsDuplicate()
    val nums = intArrayOf(1, 2, 3, 3)
    val result = containsDuplicate.hasDuplicate(nums)
    println(result)
}