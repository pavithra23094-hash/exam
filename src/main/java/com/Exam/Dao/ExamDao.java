package com.Exam.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Exam.Entity.ExamEntity;
import com.Exam.Repository.ExamRepository;

@Repository
public class ExamDao {
@Autowired
ExamRepository mr;
public String postAll(ExamEntity a) {
	mr.save(a);
	return "Saved successfully";
}
public String getDelete(Integer a) {
	mr.findById(a);
	return "Delete Successfully";
}
public List<ExamEntity>getAll() {
	return mr.findAll();
}
}
