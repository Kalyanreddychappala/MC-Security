package org.in.deleterecord.repo;

import org.in.deleterecord.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Integer> {

}
