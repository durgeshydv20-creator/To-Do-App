# TodoApp

A simple, modern-looking Java Swing to-do list application with a glass-style UI.

## 📸 App Preview

![Todo App UI](images/todo-ui.png)

## Features

* Add new tasks with a due date and time
* Mark tasks as done by clicking on them
* Delete selected tasks
* Custom undecorated window with draggable title bar
* Smooth rounded-panel UI styling

## Requirements

* Java 8 or later
* Swing/AWT (included with Java)

## How to Run

1. Save the file as `TodoApp.java`
2. Compile it:

   ```bash
   javac TodoApp.java
   ```
3. Run it:

   ```bash
   java TodoApp
   ```

## How It Works

* `Task` stores the task description, completion status, and due date.
* `TodoApp` builds the GUI and handles adding, deleting, and toggling tasks.
* `GlassRenderer` customizes how each task appears in the list.

## Notes

* Tasks are stored only in memory.
* The app does not save data after closing.
* Clicking a task toggles its completed state.

## File Structure

* `TodoApp.java` — main application source file
