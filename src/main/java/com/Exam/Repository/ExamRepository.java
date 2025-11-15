package com.Exam.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Exam.Entity.ExamEntity;

public interface ExamRepository extends JpaRepository<ExamEntity,Integer> {

}
