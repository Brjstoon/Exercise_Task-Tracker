package org.example.exercise_tasktracker.Controller;


import org.example.exercise_tasktracker.Model.TaskTracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskTrackerController {


    ArrayList<TaskTracker> todos = new ArrayList<>();


    @GetMapping("/get")
    public ArrayList<TaskTracker> getTask(){
        return todos;
    }

    @PostMapping("/add")
    public String addTask(@RequestBody TaskTracker todo){
        todos.add(todo);
        return "task added successfully";
    }

    @PutMapping("/update/{id}")
    public String updateTask(@PathVariable String id, @RequestBody TaskTracker todo) {

        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId().equals(id)) {
                todo.setId(id);
                todos.set(i, todo);
                return "Task updated successfully";
            }
        }
        return "Task not found";
    }



    @PutMapping("/done-not/{id}")
    public String doneOrNotTask(@PathVariable String id) {

        for (TaskTracker task : todos) {
            if (task.getId().equals(id)) {
                if (task.getStatus().equalsIgnoreCase("not done")) {
                    task.setStatus("done");
                    return "Task changed into Done";
                } else {
                    task.setStatus("not done");
                    return "Task changed into Not Done";
                }
            }
        }
        return "Task not found";
    }



    @GetMapping("/title-search/{title}")
    public TaskTracker searchByTitle(@PathVariable String title){

        for (int i=0;i< todos.size();i++){
            if (todos.get(i).getTitle().equalsIgnoreCase(title)){
                return todos.get(i);
            }
        }

        return null;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable String id) {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId().equals(id)) {
                todos.remove(i);
                return "Task deleted successfully";
            }
        }
        return "Task not found";
    }








}
