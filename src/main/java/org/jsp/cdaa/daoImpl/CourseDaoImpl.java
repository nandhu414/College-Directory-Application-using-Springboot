package org.jsp.cdaa.daoImpl;



import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.CourseDao;
import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class CourseDaoImpl implements CourseDao{

	@Autowired
	private CourseRepository repo;

	@Override
	public Course saveCoursee(Course course) {
		return repo.save(course);
	}

	@Override
	public List<Course> findAllCourse() {
		return repo.findAll();
	}

	@Override
	public Optional<Course> findCourseById(int id) {
		return repo.findById(id);
	}

}
