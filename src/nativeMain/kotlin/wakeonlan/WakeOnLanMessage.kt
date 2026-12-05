package wakeonlan

class WakeOnLanMessage(mac: String) {
    private var macBytes = mac.normalizeMac().chunked(2).map { it.toInt(16).toByte() }.toByteArray()

    fun reverse() {
        macBytes = macBytes.reversed().toByteArray()
    }

    fun toByteArray(): ByteArray = ByteArray(HEADER_SIZE + MAC_REPEAT * MAC_SIZE) { index ->
        if (index < HEADER_SIZE) 0xFF.toByte() else macBytes[(index - HEADER_SIZE) % MAC_SIZE]
    }

    companion object {
        const val HEADER_SIZE = 6
        const val MAC_REPEAT = 16
        const val MAC_SIZE = 6
    }
}

private fun String.normalizeMac() = replace(":", "")