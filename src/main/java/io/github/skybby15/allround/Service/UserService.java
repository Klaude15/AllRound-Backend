package io.github.skybby15.allround.Service;

import io.github.skybby15.allround.DTO.User.UserDTO;
import io.github.skybby15.allround.DTO.User.Get.GetUserResponse;
import io.github.skybby15.allround.Exception.ApiException;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Util.AuthenticationUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UserService {
    @Inject AuthenticationUtils authUtils;

    public GetUserResponse getAuthenticatedUser(Long userId) throws ApiException {
        User user = authUtils.findAuthenticatedUser(userId);
        UserDTO userDTO = new UserDTO(user.getId(), user.getUsername(), user.getEmail());
        return new GetUserResponse(userDTO);
    }
}
