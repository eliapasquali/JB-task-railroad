/* Each station is created when the specific line in the input is read by RailroadBuilder
   The line <id, c_unload, c_load> will become Station(id, c_unload, c_load)
   Then the rail links will be added in the mutable sets pred and succ
 */

class Station(
    val id: Int,
    val unload: String,
    val load: String,
) {
    val pred = mutableSetOf<Station>()
    val succ = mutableSetOf<Station>()

    override fun toString(): String {
        val predIds = pred.map { it.id }
        val succIds = succ.map { it.id }
        return "Station $id unloads $unload and loads $load. Reachable from $predIds and next stations are $succIds"
    }
}