package com.example.lab55.Controller;

import com.example.lab55.API.ApiResponse;
import com.example.lab55.Model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();
    int id = 1;

    @GetMapping("/get")
    public ArrayList<Student> getAll() {
        return students; }

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student c) {
        students.add(c);
        return new ApiResponse("added");

    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student c) {
        students.set(index, c);
        return new ApiResponse("updated");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index) {
        students.remove(index);
        return new ApiResponse("deleted");
    }

    @GetMapping("/honors")
    public ArrayList<String> getCategories() {
        ArrayList<String> result = new ArrayList<>();

        for (Student s : students) {
            double gpa = s.getGPA();
            String category;

            if (gpa >= 4.5) {
                category = "honor";
            } else if (gpa >= 3.5) {
                category = "excellent";
            } else if (gpa >= 2.5) {
                category = "good";
            } else {
                category = "fail";
            }

            result.add(s.getName() + " : " + category);
        }

        return result;
    }

    @GetMapping("/avg")
    public ArrayList<Student> getAVG() {
        ArrayList<Student> result = new ArrayList<>();
        double sum = 0;
        for (Student s : students) {
            sum += s.getGPA();
        }

        double avg = sum / students.size();

        for (Student s : students) {
            if (s.getGPA() > avg) {
                result.add(s);
            }
        }
        return result;
    }
}
