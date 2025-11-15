package com.Exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Exam.Dao.ExamDao;
import com.Exam.Entity.ExamEntity;

@Service
public class ExamService {
@Autowired
ExamDao md;
public String postAll (ExamEntity a) {
	return md.postAll(a);
}
public String getDelete(Integer a) {
	return md.getDelete(a);
}
public List<ExamEntity>getAll(){
	return md.getAll();
}
}
