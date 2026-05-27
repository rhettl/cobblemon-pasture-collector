package us.timinc.mc.cobblemon.pasturecollector.common.blacklist

/**
 * Pure glob matcher for denylists of namespaced ids (items, species, etc).
 *
 * A pattern is a `namespace:path` string where `*` matches any run of characters
 * (including across the `:`). All other characters are matched literally. A pattern
 * with no `:` has [defaultNamespace] prepended before matching, so `string` becomes
 * `minecraft:string` for items.
 *
 * Examples:
 *  - `minecraft:*`     -> every minecraft id
 *  - `cobblemon:*ghoul`-> any cobblemon path ending in "ghoul"
 *  - `*:*`             -> everything
 */
object GlobList {
    fun matchesAny(value: String, patterns: List<String>, defaultNamespace: String): Boolean =
        patterns.any { matches(value, it, defaultNamespace) }

    private fun matches(value: String, pattern: String, defaultNamespace: String): Boolean {
        val qualified = if (pattern.contains(':')) pattern else "$defaultNamespace:$pattern"
        return globToRegex(qualified).matches(value)
    }

    private fun globToRegex(pattern: String): Regex {
        // Split on '*', escape each literal piece, rejoin with ".*".
        val regexBody = pattern.split('*').joinToString(".*") { Regex.escape(it) }
        return Regex(regexBody)
    }
}