package config

fun List<ConfigRow>.resolve(name: String): ConfigRow =
    find { it.name == name } ?: throw IllegalStateException("failed to find specific row")
