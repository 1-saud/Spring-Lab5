package com.example.lab5q2.Controller;

import com.example.lab5q2.API.ApiResponse;
import com.example.lab5q2.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();
    int id = 1;

    @GetMapping("/get")
    public ArrayList<Project> getAll() {
        return projects;
    }

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project p) {
        projects.add(p);
        return new ApiResponse("added");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project p) {
        projects.set(index, p);
        return new ApiResponse("updated");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index) {
        projects.remove(index);
        return new ApiResponse("deleted");
    }

    @PutMapping("/status/{index}")
    public ApiResponse changeStatus(@PathVariable int index) {
        Project p = projects.get(index);
        if (p.status.equals("done")) {
            p.status = "not done";
        } else {
            p.status = "done";
        }
        return new ApiResponse(p.status);
    }

    @GetMapping("/search/{title}")
    public Project searchByTitle(@PathVariable String title) {
        for (Project p : projects) {
            if (p.getTitle().equals(title)) {
                return p;
            }
        }
        return null;
    }

    @GetMapping("/company/{companyName}")
    public ArrayList<Project> getByCompany(@PathVariable String companyName) {
        ArrayList<Project> result = new ArrayList<>();
        for (Project p : projects) {
            if (p.getCompanyName().equals(companyName)) {
                result.add(p);
            }
        }
        return result;
    }
}


