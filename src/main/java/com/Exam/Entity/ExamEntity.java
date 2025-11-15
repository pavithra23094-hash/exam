package com.Exam.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="examtable")
public class ExamEntity {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
private int rollNumber;
private String name;
private int totalMark;
private int taxPercentage;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getRollNumber() {
	return rollNumber;
}
public void setRollNumber(int rollNumber) {
	this.rollNumber = rollNumber;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getTotalMark() {
	return totalMark;
}
public void setTotalMark(int totalMark) {
	this.totalMark = totalMark;
}
public int getTaxPercentage() {
	return taxPercentage;
}
public void setTaxPercentage(int taxPercentage) {
	this.taxPercentage = taxPercentage;
}
}
