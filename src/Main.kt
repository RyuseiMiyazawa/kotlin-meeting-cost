fun calculateMeetingCost(minutes: Int, attendees: Int): Int {
    require(minutes > 0)
    require(attendees > 0)
    return minutes * attendees
}

fun main(args: Array<String>) {
    if (args.size != 2) {
        println("usage: kotlin-meeting-cost <minutes> <attendees>")
        return
    }

    val cost = calculateMeetingCost(args[0].toInt(), args[1].toInt())
    println("cost=$cost")
}
