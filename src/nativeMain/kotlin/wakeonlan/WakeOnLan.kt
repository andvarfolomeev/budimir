package wakeonlan

import udp.UdpSocket

fun sendWakeOnLan(address: String, port: Int?) {
    val message = WakeOnLanMessage(address).toByteArray()
    UdpSocket().use { it.broadcast(message, port) }
}