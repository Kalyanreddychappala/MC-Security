package org.in.readrecord.serviceImpl;

import org.in.readrecord.dto.EmployeeDto;
import org.in.readrecord.repo.EmployeeRepo;
import org.in.readrecord.service.EmployeeService;
import org.in.readrecord.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepo repo;
	@Override
	public EmployeeDto get(int id) {
		if(repo.findById(id).isEmpty()) {
			throw new RuntimeException("Employee not Existed by given id: "+id);
		}
		return EmployeeUtil.convertToDto(repo.findById(id).get());
	}

}
