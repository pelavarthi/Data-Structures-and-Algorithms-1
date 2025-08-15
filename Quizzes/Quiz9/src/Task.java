//package main;
public class Task
{
    private int priority = 0;
    private String name = "";

    //-----------------------------------------------------------------
    //  Sets up the task, assigning the task's name
    //-----------------------------------------------------------------
    public Task(String taskName) {
        setName(taskName);
        priority = 0;
    }

    public Task(String taskName, int prior) {
        setPriority(prior);
        setName(taskName);
    }

    //-----------------------------------------------------------------
    // Returns the Task's name
    //-----------------------------------------------------------------
    String getName() {
        return name;
    }

    //-----------------------------------------------------------------
    //  Sets the Task's name
    //-----------------------------------------------------------------
    public void setName(String value) {
        if (value.length() > 0)
            name = value;
    }

    //-----------------------------------------------------------------
    //  Sets the Task's priority level
    //-----------------------------------------------------------------
    public void setPriority(int value) {
        if (value > 0)// && value <= PQArr.NUM_PRIORITIES)
            priority = value;
    }

    //-----------------------------------------------------------------
    //  Returns the Task's priority level
    //-----------------------------------------------------------------
    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "[" + name + ", " + priority + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null)
            return false;
        if (o == this)
            return true;
        if (o instanceof Task) {
            Task t = (Task) o;
            return t.name.equals(name);
        }
        return false;
    }

}