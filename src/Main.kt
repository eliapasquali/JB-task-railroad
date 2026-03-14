import java.io.File

fun main() {

    /*
    Cargo station manager
    For each station I need to get all the possible combination of goods that a cargo can deliver
    in order to find them. A set union of what is loaded on every possible train coming
    from each entry node in the railroad graph.
    The result union is the final output that contains all the possible goods present on a train.
     */

    // Read the input file and pass it to RailroadBuilder
    val input = File("input/complex.txt")
    val railroad = RailroadBuilder.build(input)

    print(railroad)

    val entryCargoConfig = CargoEvaluator.evaluate(railroad)

    for (station in entryCargoConfig) {
        println("Possibility when entering ${station.key} are ${station.value}")
    }
}