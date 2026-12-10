import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClassroomTest {
    @Test
    @DisplayName("Нельзя создать аудиторию с отрицательным числом мест")
    void invalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new Classroom("101", -1, false));
    }

    @Test
    @DisplayName("Ошибочное изменение вместимости сохраняет прежнее число мест")
    void rejectInvalidUpdate() {
        Classroom room = new Classroom("101", 20, true);

        assertThrows(IllegalArgumentException.class, () -> room.setCapacity(-1));
        assertEquals(20, room.getCapacity());
    }

    @Test
    @DisplayName("После ремонта у аудитории меняются номер, оборудование и число мест")
    void renovate() {
        Classroom room = new Classroom("101", 0, false);

        room.setNumber("102");
        room.setHasProjector(true);
        room.setCapacity(24);

        assertEquals("102", room.getNumber());
        assertTrue(room.isHasProjector());
        assertEquals(24, room.getCapacity());
    }
}
