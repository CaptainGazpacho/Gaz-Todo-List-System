package com.gaz.todolist;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.TimerTask;
import java.util.Timer;
import java.io.IOException;
import java.time.LocalDateTime;

public class backendInit {
    public static void init() {
        databaseManager.createDatabase();

        //TODO: Refine the properties section to have dynamic sign up, sign in, sign out features with password verification/encryption
        
        try {
            databaseManager.loginAccount("Gaz", "password123");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            databaseManager.registerAccount("Gaz", "password123");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            databaseManager.loginAccount("Gaz", "password123");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        propertiesManager.createProperties();
        try {
            propertiesManager.setAccountProperty("Gaz");
            propertiesManager.setAutosaveProperty(true);
        } catch (IOException e) {
            e.printStackTrace();
        }

        String account = propertiesManager.loadAccountProperty();

        //TODO: Refine this so we aren't reliant on the test data here and can dynamically add and manage tasks
        todoList newList = databaseManager.loadData();
        newList.addItem(account, "Finish project", LocalDateTime.of(2026, 4, 5, 17, 0), true, false, scale.LARGE);
        newList.addItem(account, "Buy groceries", LocalDateTime.of(2026, 4, 9, 12, 0), true, false, scale.MEDIUM);
        newList.addItem(account, "Call mom", LocalDateTime.of(2026, 4, 2, 18, 0), true, false, scale.SMALL);
        newList.addItem(account, "Pay bills", LocalDateTime.of(2026, 4, 6, 9, 0), true, false, scale.MEDIUM);
        newList.addItem(account, "Schedule dentist appointment", LocalDateTime.of(2026, 4, 5, 14, 0), true, false, scale.SMALL);

        newList.addItem(account, "Write a book", LocalDateTime.of(2026, 9, 5, 17, 0), true, false, scale.LARGE);

        for (todoItem item : newList.manualDoList.stream().filter(i -> i.scheduledTime.toLocalDate() != null && i.scheduledTime.toLocalDate().isEqual(LocalDateTime.now().toLocalDate())).collect(Collectors.toCollection(ArrayList::new))) {
            System.out.println("Task: " + item.task + ", \nDeadline: " + item.deadline + ", \nManual: " + item.mmanual + ", \nRecurring: " + item.recurring + ", \nUrgency: " + item.urgency + ", \nSize: " + item.size + ", \nScheduled Time: " + item.scheduledTime + "\n\n");
        }

        // Creates a timer to autosave
        if (propertiesManager.loadAutosaveProperty()) {
            Timer timer = new Timer();

            timer.schedule( new TimerTask() {
            public void run() {
                databaseManager.saveToDatabase("TODO_LIST", newList.inputList);
                databaseManager.saveToDatabase("MANUAL_TODO_LIST", newList.manualDoList);
                databaseManager.saveToDatabase("PLAN_TODO_LIST", newList.planDoList);
                databaseManager.saveToDatabase("DELEGATE_TODO_LIST", newList.delegateDoList);
                databaseManager.saveToDatabase("HOLD_TODO_LIST", newList.holdDoList);
                databaseManager.saveToDatabase("RECURRING_TODO_LIST", newList.recurringDoList);
                databaseManager.saveToDatabase("COMPLETE_TODO_LIST", newList.completeDoList);
                }
            }, 0, 60*1000*30); // 30 minutes

            // Terminates the timer on shutdown and saves to database
            Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
                public void run() {
                    timer.cancel();
                    databaseManager.saveToDatabase("TODO_LIST", newList.inputList);
                    databaseManager.saveToDatabase("MANUAL_TODO_LIST", newList.manualDoList);
                    databaseManager.saveToDatabase("PLAN_TODO_LIST", newList.planDoList);
                    databaseManager.saveToDatabase("DELEGATE_TODO_LIST", newList.delegateDoList);
                    databaseManager.saveToDatabase("HOLD_TODO_LIST", newList.holdDoList);
                    databaseManager.saveToDatabase("RECURRING_TODO_LIST", newList.recurringDoList);
                    databaseManager.saveToDatabase("COMPLETE_TODO_LIST", newList.completeDoList);
                }
            }, "Shutdown-thread"));
        } else {
            // Saves to database on shutdown if autosave is not enabled
            Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
                public void run() {
                    databaseManager.saveToDatabase("TODO_LIST", newList.inputList);
                    databaseManager.saveToDatabase("MANUAL_TODO_LIST", newList.manualDoList);
                    databaseManager.saveToDatabase("PLAN_TODO_LIST", newList.planDoList);
                    databaseManager.saveToDatabase("DELEGATE_TODO_LIST", newList.delegateDoList);
                    databaseManager.saveToDatabase("HOLD_TODO_LIST", newList.holdDoList);
                    databaseManager.saveToDatabase("RECURRING_TODO_LIST", newList.recurringDoList);
                    databaseManager.saveToDatabase("COMPLETE_TODO_LIST", newList.completeDoList);
                }
            }, "Shutdown-thread"));
        }
    }
}
