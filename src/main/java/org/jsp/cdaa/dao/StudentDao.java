package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.entity.StudentProfile;

public interface StudentDao {

	StudentProfile saveStudent(StudentProfile student);

	List<StudentProfile> findAllStudent();

	Optional<StudentProfile> findStudentById(int id);


	 

}
