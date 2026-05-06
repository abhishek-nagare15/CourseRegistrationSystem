package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.main.entities.Course;
import com.main.service.CourseService;
import jakarta.validation.Valid;

@Controller
public class CourseController {

	@Autowired
	private CourseService courseService;

	@GetMapping({ "/", "/home" })
	public String home() {
		return "home";
	}

	@GetMapping("/course-form")
	public String showCourseForm(Model model) {
		model.addAttribute("course", new Course());
		return "course-form";
	}

	@PostMapping("/save-course")
	public String saveCourse(@Valid @ModelAttribute Course course, BindingResult bindingResult, Model model,
			RedirectAttributes redirectAttributes) {

		if (bindingResult.hasErrors()) {
			return "course-form";
		}

		boolean isNew = (course.getId() == null);
		boolean status = courseService.saveCourse(course);

		if (status) {
			redirectAttributes.addFlashAttribute("successMSG",
					isNew ? "Course added successfully" : "Course updated successfully");
			return "redirect:/courses";
		} else {
			model.addAttribute("errorMSG", "Course name already exists. Please use a different name.");
			return "course-form"; 
		}
	}

	@GetMapping("/courses")
	public String viewCourses(Model model) {
		model.addAttribute("courses", courseService.getAllCourses());
		return "course-list";
	}

	@PostMapping("/delete-course")
	public String deleteCourse(@RequestParam Long id, RedirectAttributes redirectAttributes) {
		courseService.deleteCourse(id);
		redirectAttributes.addFlashAttribute("successMSG", "Course deleted successfully");
		return "redirect:/courses";
	}

	@GetMapping("/edit-course")
	public String editCourse(@RequestParam Long id, Model model) {
		Course course = courseService.getCourseById(id);
		if (course == null) {
			return "redirect:/courses";
		}
		model.addAttribute("course", course);
		return "course-form";
	}

	@GetMapping("/enroll-form")
	public String showEnrollForm(Model model) {
		model.addAttribute("courses", courseService.getAllCourses());
		return "enroll-form";
	}

	@PostMapping("/enroll")
	public String enrollStudent(@RequestParam String name, @RequestParam String email, @RequestParam Long courseId,
			RedirectAttributes redirectAttributes) {

		String result = courseService.enrollCourse(name, email, courseId);

		switch (result) {
		case "success" -> redirectAttributes.addFlashAttribute("successMSG", "Enrolled successfully!");
		case "duplicate" ->
			redirectAttributes.addFlashAttribute("errorMSG", "This student is already enrolled in that course.");
		default -> redirectAttributes.addFlashAttribute("errorMSG", "Selected course not found.");
		}

		return "redirect:/enroll-form";
	}

	@GetMapping("/enrollments")
	public String viewEnrollments(Model model) {
		model.addAttribute("enrollments", courseService.getAllEnrollments());
		return "enrollment-list";
	}
}