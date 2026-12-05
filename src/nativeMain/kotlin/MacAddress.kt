data class MacAddress(private val bytes: ByteArray) {
    init {
        require(bytes.size == SIZE) { "mac address must be $SIZE size" }
    }

    operator fun get(index: Int) = bytes[index]

    override fun equals(other: Any?) = other is MacAddress && bytes.contentEquals(other.bytes)

    override fun hashCode() = bytes.contentHashCode()

    override fun toString() = bytes.joinToString(":") { it.toUByte().toString(16).padStart(2, '0') }

    companion object {
        const val SIZE = 6
    }
}

fun String.toMacAddress() = this
    .normalizeMac()
    .chunked(2)
    .map { it.toInt(16).toByte() }
    .toByteArray()
    .let(::MacAddress)

private fun String.normalizeMac() = replace(":", "").replace("-", "")
