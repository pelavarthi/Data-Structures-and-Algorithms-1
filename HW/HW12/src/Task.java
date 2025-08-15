// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 12 - Priority Queue
// Resources used: None

public class Task implements Comparable<Task> {
    private int priority;
    private String name;

    public Task(String name) {
        this.priority = 1;
        this.name = name;
    }
    public Task(String name, int priority) {
        this.priority = priority;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int compareTo(Task task) {
        if (this.priority > task.priority) {
            return -1;
        }
        if (this.priority < task.priority) {
            return 1;
        }
        return 0;
    }

    public String toString() {
        return "[ " + this.name + "," + this.priority + " ]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Task) {
            Task newObj = (Task) obj;
            if (this.priority == newObj.getPriority()) {
                if (this.name.equals(newObj.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
