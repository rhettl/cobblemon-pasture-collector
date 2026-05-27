package us.timinc.mc.cobblemon.pasturecollector.common.blacklist

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class GlobListTest {
    @Test
    fun `exact match`() {
        assertTrue(GlobList.matchesAny("cobblemon:nugget", listOf("cobblemon:nugget"), "minecraft"))
    }

    @Test
    fun `exact non-match`() {
        assertFalse(GlobList.matchesAny("cobblemon:nugget", listOf("cobblemon:gold"), "minecraft"))
    }

    @Test
    fun `empty pattern list never matches`() {
        assertFalse(GlobList.matchesAny("minecraft:string", emptyList(), "minecraft"))
    }

    @Test
    fun `namespace wildcard matches every path in that namespace`() {
        val patterns = listOf("minecraft:*")
        assertTrue(GlobList.matchesAny("minecraft:string", patterns, "minecraft"))
        assertTrue(GlobList.matchesAny("minecraft:diamond", patterns, "minecraft"))
        assertFalse(GlobList.matchesAny("cobblemon:nugget", patterns, "minecraft"))
    }

    @Test
    fun `suffix wildcard matches by path ending`() {
        val patterns = listOf("cobblemon:*ghoul")
        assertTrue(GlobList.matchesAny("cobblemon:gimmighoul", patterns, "cobblemon"))
        assertFalse(GlobList.matchesAny("cobblemon:gholdengo", patterns, "cobblemon"))
    }

    @Test
    fun `mid-string wildcard`() {
        assertTrue(GlobList.matchesAny("minecraft:red_dye", listOf("minecraft:*_dye"), "minecraft"))
        assertFalse(GlobList.matchesAny("minecraft:redstone", listOf("minecraft:*_dye"), "minecraft"))
    }

    @Test
    fun `pattern without namespace uses default namespace`() {
        assertTrue(GlobList.matchesAny("minecraft:string", listOf("string"), "minecraft"))
        assertTrue(GlobList.matchesAny("cobblemon:meowth", listOf("meowth"), "cobblemon"))
        assertFalse(GlobList.matchesAny("cobblemon:meowth", listOf("meowth"), "minecraft"))
    }

    @Test
    fun `bare wildcard with default namespace matches whole namespace`() {
        assertTrue(GlobList.matchesAny("cobblemon:pikachu", listOf("*"), "cobblemon"))
        assertFalse(GlobList.matchesAny("minecraft:string", listOf("*"), "cobblemon"))
    }

    @Test
    fun `colon-spanning wildcard matches everything`() {
        assertTrue(GlobList.matchesAny("anything:at_all", listOf("*:*"), "minecraft"))
    }

    @Test
    fun `regex special characters are treated literally`() {
        // '.' must be a literal dot, not "any char"
        assertTrue(GlobList.matchesAny("cobblemon:a.b", listOf("cobblemon:a.b"), "cobblemon"))
        assertFalse(GlobList.matchesAny("cobblemon:axb", listOf("cobblemon:a.b"), "cobblemon"))
    }

    @Test
    fun `any matching pattern in the list wins`() {
        val patterns = listOf("minecraft:dirt", "cobblemon:*ghoul", "minecraft:*_dye")
        assertTrue(GlobList.matchesAny("cobblemon:gimmighoul", patterns, "cobblemon"))
    }
}