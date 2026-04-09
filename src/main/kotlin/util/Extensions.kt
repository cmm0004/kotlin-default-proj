package util

/** Safe list access — returns null if index is out of bounds. */
fun <T> List<T>.getOrNullAt(index: Int): T? =
    if (index in indices) this[index] else null

/** Returns null if the string is blank, otherwise the trimmed string. */
fun String?.nullIfBlank(): String? =
    this?.trim()?.takeIf { it.isNotEmpty() }

/** Applies [block] only if receiver is not null, returning its result or null. */
inline fun <T, R> T?.mapNotNull(block: (T) -> R): R? =
    if (this != null) block(this) else null
