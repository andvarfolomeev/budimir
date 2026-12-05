package config

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readString
import platform.posix.getenv

class ConfigReader {
    companion object {
        private const val CONFIG_FILE_NAME = ".budimir"

        fun read(): List<ConfigRow> = SystemFileSystem.source(path()).buffered()
            .use { it.readString() }
            .lines()
            .filter { it.isNotBlank() }
            .map(ConfigRow::parse)

        @OptIn(ExperimentalForeignApi::class)
        private fun path() = Path(
            getenv("HOME")?.toKString() ?: error("HOME environment variable is not set"),
            CONFIG_FILE_NAME
        )
    }
}
