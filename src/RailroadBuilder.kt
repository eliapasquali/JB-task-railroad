import java.io.File

/* Object used to generate the rail network from an input file with the specified structure
    Starting from the first line and finds S = num of stations and T = num of links
    Then it goes on for the next S lines to create all the stations and it them to the Map in Railroad
    After that it connect everything by scanning the next T lines
    In the last line of the input it sets the initial station, and then it can return the complete Railroad
 */
object RailroadBuilder {
    fun build(input: File) : Railroad {
        // just get all lines, assume input in the right format
        val content = input.readLines()

        // Get number of stations and links
        val (stationNum, linkNum) = content.first().split(" ").map { it.toInt() }

        // Temp map to store every new  station
        val stationMap = mutableMapOf<Int, Station>()

        // Read and create stations
        val stationsLines = content.drop(1).take(stationNum)
        for (station in stationsLines) {
            val (id, unload, load) = station.split(" ")
            stationMap[id.toInt()] = Station(id.toInt(), unload.toInt(), load.toInt())
        }

        // Read and create track links
        val linkLines = content.drop(1 + stationNum).take(linkNum)
        for (link in linkLines) {
            val (pred, succ) = link.split(" ").map { it.toInt() }
            val predStation = stationMap.getValue(pred)
            val succStation = stationMap.getValue(succ)

            predStation.succ.add(succStation) // add next station to predecessor
            succStation.pred.add(predStation) // add predecessor to next station
        }

        // Set the initial station using the last line id
        val rootStationID = content.last().toInt()
        val rootStation = stationMap.getValue(rootStationID)

        return Railroad(rootStation, stationMap)
    }
}