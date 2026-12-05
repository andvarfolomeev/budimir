package config

import MacAddress
import toMacAddress

data class ConfigRow(
    val name: String,
    var mac: MacAddress,
    val port: Int?,
) {
    companion object {
        fun parse(raw: String): ConfigRow = raw.split(" ").run {
            require(this.size in 2..3) { "config row should be '<name> <mac> [port]', got: $raw" }
            val port = getOrNull(2)?.let { it.toIntOrNull() ?: error("invalid port '$it' in: $raw") }
            ConfigRow(name = this[0], mac = this[1].toMacAddress(), port = port)
        }
    }
}
