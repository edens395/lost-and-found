package dev.eden.lostfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ModelTest {

    @Before
    fun reset() {
        Model.items.clear()
        Model.addItem(Item("1", "Wallet", "050", "Library"))
        Model.addItem(Item("2", "Keys", "052", "Parking"))
    }

    @Test
    fun updateWithNewIdReplacesTheItemInPlace() {
        Model.updateItem("1", Item("99", "Red wallet", "050", "Library"))

        assertEquals(2, Model.items.size)
        assertEquals("99", Model.items[0].id)
        assertEquals("Red wallet", Model.items[0].title)
        assertNull(Model.getItem("1"))
    }

    @Test
    fun idOfAnotherItemIsNotFree() {
        assertFalse(Model.isIdFree("2", exceptId = "1"))
        assertTrue(Model.isIdFree("1", exceptId = "1"))
        assertTrue(Model.isIdFree("3"))
    }

    @Test
    fun setReturnedChangesOnlyTheStatus() {
        Model.setReturned("2", true)

        assertTrue(Model.getItem("2")!!.isReturned)
        assertEquals("Keys", Model.getItem("2")!!.title)
    }

    @Test
    fun deleteRemovesTheItem() {
        Model.deleteItem("1")

        assertNull(Model.getItem("1"))
        assertEquals(1, Model.items.size)
    }
}
