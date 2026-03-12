/* This class contains just a simple representation of the networks
   All stations and the root are contained here
   Even if station id is an int a Map is used to access it easily instead of relying on
   list indexes and avoid messing up with order
 */

class Railroad (
    val initStation: Station,
    val stationMap: Map<Int, Station>
) {
    override fun toString(): String {
        val railroadString = StringBuilder()
        railroadString.appendLine("Railroad")
        railroadString.appendLine("Init station is ${initStation.id}")
        println("Stations are:")
        for (station in stationMap.values) {
            railroadString.appendLine(station.toString())
        }
        return railroadString.toString()
    }
}