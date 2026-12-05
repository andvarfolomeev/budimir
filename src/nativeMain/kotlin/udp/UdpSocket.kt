package udp

import kotlinx.cinterop.*
import platform.posix.*

class UdpSocket : AutoCloseable {
    private val fd = socket(AF_INET, SOCK_DGRAM, 0).also { fd ->
        check(fd >= 0) { "socket() failed" }
    }

    @OptIn(ExperimentalForeignApi::class)
    private fun NativePlacement.setBroadCastOption(fd: Int) {
        val result = setsockopt(
            fd, SOL_SOCKET, SO_BROADCAST, alloc<IntVar> { value = 1 }.ptr, sizeOf<IntVar>().convert()
        )
        check(result == 0) { "setsocketopt() failed" }
    }

    @OptIn(ExperimentalForeignApi::class)
    private fun plainSend(fd: Int, buffer: ByteArray, address: sockaddr_in) = buffer.usePinned { p ->
        val result = sendto(
            fd,
            p.addressOf(0),
            buffer.size.convert(),
            0,
            address.ptr.reinterpret(),
            sizeOf<sockaddr_in>().convert(),
        )
        check(result >= 0) { "sendto() failed" }
    }

    @OptIn(ExperimentalForeignApi::class)
    fun broadcast(buffer: ByteArray, port: Int?) {
        memScoped {
            setBroadCastOption(fd)
            plainSend(fd, buffer, Destination.broadcast(port).toSocketAddress())
        }
    }

    override fun close() {
        close(fd)
    }
}
