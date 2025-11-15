package com.Exam.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Exam.Entity.ExamEntity;
import com.Exam.service.ExamService;

@RestController
@RequestMapping(value="/exam/api")
public class ExamController {
@Autowired
ExamService ms;
@PostMapping(value="/postvalue") 
public String postAll(@RequestBody ExamEntity a) {
	return ms.postAll(a);
}
@DeleteMapping("/getdelete/{a}")
public String  getDelete(@PathVariable Integer a) {
	return ms.getDelete(a);
}
@GetMapping(value="/getvalue")
public List<ExamEntity>getAll() {
	return ms.getAll();
}
}

