private const val HEADER_SIZE = 6
private const val MAC_REPEAT = 16

fun MacAddress.toWakeOnLanByteArray() = ByteArray(HEADER_SIZE + MAC_REPEAT * MacAddress.SIZE) { index ->
    if (index < HEADER_SIZE) 0xFF.toByte() else this[(index - HEADER_SIZE) % MacAddress.SIZE]
}
