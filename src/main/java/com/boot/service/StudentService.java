package com.boot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.boot.entity.Student;
import com.boot.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repo;

	public Page<Student> getStudents(int page, int size) {
		return repo.findAll(PageRequest.of(page, size));
	}
	
	
}
