package DSA.neetcode.ArrayHashing

class Solution {

    fun isAnagram(s: String, t: String): Boolean {

        if (s.length != t.length)
            return false

        val map = HashMap<Char, Int>()

        // Count characters in s
        for (ch in s) {
            map[ch] = map.getOrDefault(ch, 0) + 1
        }

        // Remove characters using t
        for (ch in t) {

            if (!map.containsKey(ch))
                return false

            map[ch] = map[ch]!! - 1

            if (map[ch] == 0) {
                map.remove(ch)
            }
        }

        return map.isEmpty()
    }
}

fun main() {

    val solution = Solution()

    val s = "komal"
    val t = "omkar"

    val result = solution.isAnagram(s, t)

    println(result)
}