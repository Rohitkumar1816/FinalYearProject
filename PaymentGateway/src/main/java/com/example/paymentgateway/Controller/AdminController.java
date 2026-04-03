package com.example.paymentgateway.Controller;

import com.example.paymentgateway.Entity.Course;
import com.example.paymentgateway.Entity.PaymentOrder;
import com.example.paymentgateway.Entity.User;
import com.example.paymentgateway.Entity.UserCourse;
import com.example.paymentgateway.Repo.CourseRepository;
import com.example.paymentgateway.Repo.PaymentRepo;
import com.example.paymentgateway.Repo.UserCourseRepository;
import com.example.paymentgateway.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private UserCourseRepository userCourseRepo;

    // ✅ Add Course
    @PostMapping("/course")
    public Course addCourse(@RequestBody Course course) {
        return courseRepo.save(course);
    }

    // ✅ Update Course
    @PutMapping("/course/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course c) {
        Course course = courseRepo.findById(id).orElseThrow();
        course.setTitle(c.getTitle());
        course.setPrice(c.getPrice());
        course.setDescription(c.getDescription());
        course.setVideoUrl(c.getVideoUrl());
        return courseRepo.save(course);
    }

    // ✅ Delete Course
    @DeleteMapping("/course/{id}")
    public String delete(@PathVariable Long id) {
        courseRepo.deleteById(id);
        return "Deleted";
    }

    // ✅ Transactions
    @GetMapping("/transactions")
    public List<PaymentOrder> transactions() {
        return paymentRepo.findAll();
    }

    // ✅ Students
    @GetMapping("/students")
    public List<User> students() {
        return userRepo.findAll();
    }

    // ✅ Enrollment
    @GetMapping("/enrollments")
    public List<UserCourse> enrollments() {
        return userCourseRepo.findAll();
    }
}