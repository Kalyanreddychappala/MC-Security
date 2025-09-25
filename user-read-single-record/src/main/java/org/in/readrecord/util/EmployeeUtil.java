package org.in.readrecord.util;

import org.in.readrecord.dto.EmployeeDto;
import org.in.readrecord.entity.EmployeeEntity;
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
