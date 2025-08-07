
package org.jsp.cdaa.repository;

import org.jsp.cdaa.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentProfile, Integer>{

}
