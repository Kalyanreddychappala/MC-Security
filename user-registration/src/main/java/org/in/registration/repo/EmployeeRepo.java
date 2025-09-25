package org.in.registration.repo;

import org.in.registration.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Integer> {

}
