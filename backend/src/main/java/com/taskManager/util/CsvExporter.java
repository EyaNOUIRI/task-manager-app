package com.taskManager.util;

import com.taskManager.model.Task;

import java.util.List;

/**
 * Simple CSV exporter for tasks
 * Used by TaskController to download tasks as CSV
 */
public class CsvExporter {

    public static String exportToCsv(List<Task> tasks) {
        StringBuilder csv = new StringBuilder();

        // Header
        csv.append("ID,Title,Description,Completed,Priority,Due Date\n");

        // Rows
        for (Task task : tasks) {
            csv.append(task.getId()).append(",")
                    .append("\"").append(escapeCsv(task.getTitle())).append("\"").append(",")
                    .append("\"").append(escapeCsv(task.getDescription() != null ? task.getDescription() : "")).append("\"").append(",")
                    .append(task.isCompleted()).append(",")
                    .append(task.getPriority() != null ? task.getPriority() : "").append(",")
                    .append(task.getDueDate() != null ? task.getDueDate().toString() : "").append("\n");
        }

        return csv.toString();
    }

    // Escape quotes and commas in CSV fields
    private static String escapeCsv(String value) {
        if (value == null) return "";
        return value.replace("\"", "\"\"");
    }
}