package ua.kpi.comsys.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ActionHistoryManagerTest {

    private final ActionHistoryManager manager = new ActionHistoryManager(3);

    @Test
    void rejectsNonPositiveCapacity() {
        IllegalArgumentException zero =
                assertThrows(IllegalArgumentException.class, () -> new ActionHistoryManager(0));
        assertEquals("maxCapacity must be greater than 0", zero.getMessage());
        assertThrows(IllegalArgumentException.class, () -> new ActionHistoryManager(-1));
    }

    @Test
    void rejectsNullOrBlankAction() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> manager.performAction(null));
        assertEquals("Action cannot be null or blank", ex.getMessage());
        assertThrows(IllegalArgumentException.class, () -> manager.performAction(""));
        assertThrows(IllegalArgumentException.class, () -> manager.performAction("   "));
        assertEquals(0, manager.getHistorySize());
    }

    @Test
    void keepsNewestActionFirst() {
        manager.performAction("open");
        manager.performAction("edit");

        assertEquals(List.of("edit", "open"), manager.getHistory());
        assertEquals(2, manager.getHistorySize());
    }

    @Test
    void removesOldestActionWhenCapacityExceeded() {
        manager.performAction("a");
        manager.performAction("b");
        manager.performAction("c");
        manager.performAction("d");

        assertEquals(List.of("d", "c", "b"), manager.getHistory());
        assertEquals(3, manager.getHistorySize());
    }

    @Test
    void undoReturnsAndRemovesNewestAction() {
        manager.performAction("a");
        manager.performAction("b");

        assertEquals("b", manager.undo());
        assertEquals("a", manager.undo());
        assertNull(manager.undo());
    }

    @Test
    void peekDoesNotRemoveAction() {
        assertNull(manager.peekRecentAction());
        manager.performAction("a");

        assertEquals("a", manager.peekRecentAction());
        assertEquals(1, manager.getHistorySize());
    }

    @Test
    void returnsEmptyListForEmptyHistory() {
        assertEquals(List.of(), manager.getHistory());
    }

    @Test
    void modifyingReturnedListDoesNotAffectHistory() {
        manager.performAction("a");

        manager.getHistory().clear();

        assertEquals(List.of("a"), manager.getHistory());
    }

    @Test
    void clearRemovesAllActions() {
        manager.performAction("a");
        manager.performAction("b");

        manager.clear();

        assertEquals(0, manager.getHistorySize());
        assertNull(manager.peekRecentAction());
    }
}
