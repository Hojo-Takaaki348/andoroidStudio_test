package com.example.test;

public class ToDoList {
    private Task[] tasks;
    private static int taskNum = 0;

    ToDoList(String[] taskTitles) {
        for (String title : taskTitles) {
            this.tasks[taskNum++] = new Task(title);
        }
    }

    public void showList() {
        for (int i = 0; i < taskNum; i++) {
            (tasks[i])
        }
    }

}


