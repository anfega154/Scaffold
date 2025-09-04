package co.com.anfega.api.mapper;

import co.com.anfega.api.dto.CreateUserDTO;
import co.com.anfega.api.dto.UserDTO;
import co.com.anfega.model.user.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {
    UserDTO toResponse(User user);
    User toModel(CreateUserDTO createUserDTO);
}
