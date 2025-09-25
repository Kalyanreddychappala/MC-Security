package org.in.deleterecord.util;

import org.in.deleterecord.dto.EmployeeDto;
import org.in.deleterecord.entity.EmployeeEntity;
import org.springframework.beans.BeanUtils;

public class EmployeeUtil {
	
	public static EmployeeEntity convertToEntity(EmployeeDto dto) {
		EmployeeEntity entity=new EmployeeEntity();
		BeanUtils.copyProperties(dto, entity);
		return entity;
	}
	
	public static EmployeeDto convertToDto(EmployeeEntity entity) {
		EmployeeDto dto=new EmployeeDto(entity.getId(),entity.getName(),entity.getAge(),entity.getQual());
		return dto;
	}

}
	