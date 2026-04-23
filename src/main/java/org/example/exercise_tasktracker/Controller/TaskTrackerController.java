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

    @PutMapping("/update/{index}")
    public String updateTask(@PathVariable int index , @RequestBody TaskTracker todo){
        todos.set(index,todo);
        return "Task updated successfully";
    }


    @PutMapping("/done-not/{index}")
    public String doneOrNotTask(@PathVariable int index){

        if (todos.get(index).getStatus().equalsIgnoreCase("not done")){
            todos.get(index).setStatus("done");
            return "Task changed into Done";
        }else {
            todos.get(index).setStatus("not done");
            return "Task changed into Not Done";
        }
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

    @DeleteMapping("/delete/{index}")
    public String deleteTask(@PathVariable int index){
        todos.remove(index);
        return "Task deleted successfully";
    }







}
