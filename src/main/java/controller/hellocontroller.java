package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.student;

@RestController
@RequestMapping("/students")
public class hellocontroller {
	private List<student> students = new ArrayList<>();

    // Add new student
    @PostMapping
    public String addStudent(@RequestBody student student) {
        students.add(student);
        return "Student added successfully";
    }

    // View all students
    @GetMapping
    public List<student> getAllStudents() {
        return students;
    }

    // View student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return "Student not found";
    }
    // Update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody student student) {
        for (student s : students) {
            if (s.getId() == id) {
                s.setName(student.getName());
                s.setCourse(student.getCourse());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }
		return "Student not found";
    }

	        }

	
	


	
	

	


