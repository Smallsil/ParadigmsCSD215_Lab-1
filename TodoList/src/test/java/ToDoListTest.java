
import ca.saultcollege.Task;
import ca.saultcollege.ToDoList;
import org.junit.jupiter.api.*;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class ToDoListTest {
    private static final String FILE_NAME = "tasks.txt";

    @AfterEach
    void cleanAfter() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testAddTask() {
        ToDoList list = new ToDoList();
        int initial = list.getTasks().size();
        list.addTask("Test adding task");
        assertEquals(initial + 1, list.getTasks().size());
    }

    @Test
    void testCompleteTask() {
        ToDoList list = new ToDoList();
        list.addTask("Finish JUnit test");
        list.completeTask(list.getTasks().size() - 1);
        assertTrue(list.getTasks().get(list.getTasks().size() - 1).isCompleted());
    }

    @Test
    void testRemoveCompletedTasks() {
        ToDoList list = new ToDoList();
        list.addTask("Temp");
        list.completeTask(list.getTasks().size() - 1);
        list.removeCompletedTasks();
        assertTrue(list.getTasks().stream().noneMatch(Task::isCompleted));
    }
}