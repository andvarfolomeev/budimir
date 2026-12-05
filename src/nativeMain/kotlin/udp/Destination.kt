package udp

import kotlinx.cinterop.*
import platform.darwin.inet_pton
import platform.posix.AF_INET
import platform.posix.posix_htons
import platform.posix.sockaddr_in

data class Destination(
    val address: String,
    val port: Int,
) {
    @OptIn(ExperimentalForeignApi::class)
    context(placement: NativePlacement)
    fun toSocketAddress(): sockaddr_in = placement.alloc<sockaddr_in>().apply {
        sin_family = AF_INET.convert()
        sin_port = posix_htons(port.convert()).convert()

        check(inet_pton(AF_INET, address, this.sin_addr.ptr) == 1) { "inet_pton() failed" }
    }

    companion object {
        const val BROADCAST_ADDRESS = "255.255.255.255"
        const val DEFAULT_PORT = 9

        fun broadcast(port: Int?) = Destination(BROADCAST_ADDRESS, port ?: DEFAULT_PORT)
    }
}
