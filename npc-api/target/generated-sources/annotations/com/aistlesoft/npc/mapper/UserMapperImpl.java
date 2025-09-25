package com.aistlesoft.npc.mapper;

import com.aistlesoft.npc.dto.UserDto;
import com.aistlesoft.npc.entity.UserEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-24T14:34:59+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.15 (Homebrew)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDto toDto(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserDto.UserDtoBuilder userDto = UserDto.builder();

        userDto.userId( entity.getUserId() );
        userDto.firstName( entity.getFirstName() );
        userDto.lastName( entity.getLastName() );
        userDto.email( entity.getEmail() );
        userDto.mobileNumber( entity.getMobileNumber() );
        userDto.userRole( entity.getUserRole() );

        return userDto.build();
    }

    @Override
    public UserEntity toEntity(UserDto dto) {
        if ( dto == null ) {
            return null;
        }

        UserEntity.UserEntityBuilder userEntity = UserEntity.builder();

        userEntity.userId( dto.getUserId() );
        userEntity.firstName( dto.getFirstName() );
        userEntity.lastName( dto.getLastName() );
        userEntity.email( dto.getEmail() );
        userEntity.mobileNumber( dto.getMobileNumber() );
        userEntity.userRole( dto.getUserRole() );

        return userEntity.build();
    }
}
