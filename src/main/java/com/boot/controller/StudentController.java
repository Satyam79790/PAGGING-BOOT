package com.boot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.boot.entity.Student;
import com.boot.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentService serv;
	
	@GetMapping("/students/page")
	public String viewStudentPage(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size,Model model) {
			
		  Page<Student> object = serv.getStudents(page,size);
		
		  model.addAttribute("students", object.getContent());
	      model.addAttribute("currentPage", page);
	      model.addAttribute("totalPages", object.getTotalPages());
          return "students";
		
		
	}
}
