package com.example.lab5q3.Controller;

import com.example.lab5q3.API.ApiResponse;
import com.example.lab5q3.Model.Event;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();
    int id = 1;

    @GetMapping("/get")
    public ArrayList<Event> getAll() {
        return events;
    }

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event e) {
        e.id = id++;
        events.add(e);
        return new ApiResponse("event added");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event e) {
        events.set(index, e);
        return new ApiResponse("updated");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index) {
        events.remove(index);
        return new ApiResponse("deleted");
    }

    @PutMapping("/capacity/{index}/{newCapacity}")
    public ApiResponse changeCapacity(@PathVariable int index, @PathVariable int newCapacity) {
        Event e = events.get(index);
        e.capacity = newCapacity;
        return new ApiResponse("new capacity = " + e.capacity);
    }

    @GetMapping("/search/{id}")
    public Object searchById(@PathVariable int id) {
        for (Event e : events) {
            if (e.id == id) {
                return e;
            }
        }
        return new ApiResponse("not found");
    }
}
