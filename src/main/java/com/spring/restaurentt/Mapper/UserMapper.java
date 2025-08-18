package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.UserDto;
import com.spring.restaurentt.Model.entity.UserEntity;
import com.spring.restaurentt.controller.vm.UserVm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {


  @Mapping(source = "roles" ,target = "rolesDto")
  @Mapping(source = "userDetails" ,target = "userDetailsDto")
  UserVm toUserVm(UserEntity userEntity) ;

  UserEntity toUserEntity(UserVm userVm) ;
  UserEntity toUserEntity(UserDto userDto) ;




}
