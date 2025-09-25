package org.in.readrecord.repo;

import org.in.readrecord.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Integer> {

}
