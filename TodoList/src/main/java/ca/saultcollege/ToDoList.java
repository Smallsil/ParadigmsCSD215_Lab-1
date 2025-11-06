package ca.saultcollege;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ToDoList {
    private List<Task> tasks;
    private final String FILE_NAME = "tasks.txt";

    public ToDoList() {
        tasks = new ArrayList<>();
        loadFromFile();
    }

    public void addTask(String description) {
        tasks.add(new Task(description));
        saveToFile();
    }

    public void completeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markComplete();
            saveToFile();
        }
    }

    public void removeCompletedTasks() {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            if (it.next().isCompleted()) it.remove();
        }
        saveToFile();
    }

    public List<Task> getTasks() {
        return tasks;
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                boolean completed = line.startsWith("[x]");
                String desc = line.substring(4);
                Task task = new Task(desc);
                if (completed) task.markComplete();
                tasks.add(task);
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.println(task.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
}
