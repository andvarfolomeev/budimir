import config.ConfigReader
import config.resolve
import udp.UdpSocket

fun main(args: Array<String>) {
    require(args.size == 1) { "position argument should be single" }
    val [name] = args
    val row = ConfigReader.read().resolve(name)

    UdpSocket().use {
        it.broadcast(
            buffer = row.mac.toWakeOnLanByteArray(),
            port = row.port
        )
    }
}
