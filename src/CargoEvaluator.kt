/* Object used to do the actual evaluation of all possible outcomes in what the cargo contains
    It keeps track of configuration train both while entering or leaving a station
    The entering configuration for a station s is : in(s) = Union forall p in predecessor(s) out(p)
    The leaving configuration for s instead is : out(s) = (in(s) \ unload(s)) + load(s)
    It is based on a worklist algorithm:
    - Add the initial station to the worklist
    - Pop a station, let it be s. Evaluate in(s) and out(s)
    - If out(s) has changed then add all succ(s) to the worklist to propagate those new results
    - Continue until no more stations are in the worklist
 */
object CargoEvaluator {
    fun evaluate(railroad: Railroad) : Map<Int, Set<String>> {
        // Create configuration maps, starting empty
        // Each map is <StationID, Config> where Config=Set<Cargo Type>
        val entryConfigMap = mutableMapOf<Int, MutableSet<String>>()
        val leaveConfigMap = mutableMapOf<Int, MutableSet<String>>()
        for (station in railroad.stationMap.keys) {
            entryConfigMap[station] = mutableSetOf()
            leaveConfigMap[station] = mutableSetOf()
        }

        // Define the worklist and add initStation to it
        // Work directly with stations
        val worklist = mutableListOf<Station>()
        worklist += railroad.initStation

        // Iteration
        while (worklist.isNotEmpty()) {
            val station = worklist.removeFirst()

            // Evaluate config of the popped station
            // Start by config when entering a new station
            val newEntryConfig = mutableSetOf<String>()
            // in(s) = Union forall p in predecessor(s) out(p)
            for (pred in station.pred) {
                newEntryConfig += leaveConfigMap.getValue(pred.id)
            }
            entryConfigMap[station.id] = newEntryConfig // update the map with new results

            // Now the train leaves -> evaluate out config
            // out(s) = (in(s) \ unload(s)) + load(s)
            // To evaluate what is unloads we start from everything it can collect from pred stations
            val newLeaveConfig = mutableSetOf<String>() // just getValue from map do not copy the set
            newLeaveConfig += entryConfigMap.getValue(station.id)
            newLeaveConfig -= setOf(station.unload) // unload everything the station requires, not mutable
            newLeaveConfig += setOf(station.load) // and then load what station provides, not mutable

            // Check if fixpoint reached
            if (newLeaveConfig != leaveConfigMap.getValue(station.id)) {
                leaveConfigMap[station.id] = newLeaveConfig // update out
                // add succ of station to worklist to propagate new results
                for (next in station.succ) {
                    worklist.add(next) // TODO: here multiple add of same station possible
                }
            }
        }

        // When outside the loop then every configuration is stable
        // Return entry configs as requested
        return entryConfigMap
    }
}