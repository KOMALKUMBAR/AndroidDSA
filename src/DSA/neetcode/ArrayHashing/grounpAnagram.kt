package DSA.neetcode.ArrayHashing
/*What does this mean?
sttep1
  val map = HashMap<String, MutableList<String>>()
Create an empty HashMap.
The HashMap stores
Key                    Value
String      ------->   List<String>
Example
"act"  -------> ["act","cat"]
"opst" -------> ["pots","tops","stop"]
"aht"  -------> ["hat"]*/

class  Solution2{
    fun grounpAnagram(Strs:Array<String>): List<List<String>> {
        //empty HashMap
        val map = HashMap<String, MutableList<String>>()
        /*The HashMap stores Key Value String      ------->   List<String>*/
        for(word in Strs)
        /* word =act,word =pots*/
        {
            val key = word.toCharArray().sorted().joinToString("")
            /* key = pots .[p,o,t,s],[o,p,t,s],[opts] */
            if (!map.containsKey(key))
            /*Does this key already exist?
            Current Map{}
            Current key
            act
            Ask
            Does act exist?No*/
            {
                map[key] = mutableListOf()
              /*Create a new empty list.Map
                act -> []*/
            }
            map[key]!!.add(word)
            /*Currentword = act Map act -> []  Add actNow act -> [act]*/
        }
        return map.values.toList()
/*Why do we use return?
Because the function promises to return a result.*/
    }
}
fun main(){
    val  solution = Solution2()
    val strs = arrayOf(
        "act",
        "pots",
        "tops",
        "cat",
        "stop",
        "hat"
    )
     val result = solution.grounpAnagram(strs)
    println(result)
}
