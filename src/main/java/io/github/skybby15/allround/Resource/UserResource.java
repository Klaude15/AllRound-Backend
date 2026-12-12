package io.github.skybby15.allround.Resource;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import io.github.skybby15.allround.DTO.User.Get.GetUserResponse;
import io.github.skybby15.allround.Service.UserService;
import io.quarkus.security.Authenticated;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;

@Path("/user")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject UserService userService;
    @Inject JsonWebToken jwt;

    @GET
    @Path("/me")
    @Authenticated
    @APIResponse(
      responseCode = "200",
      description = "User data retrieved successfully",
      content =
          @Content(
              mediaType = MediaType.APPLICATION_JSON,
              schema = @Schema(implementation = GetUserResponse.class)))
    public Response getUser(){
        Long userId = Long.valueOf(jwt.getSubject());
        GetUserResponse response = userService.getAuthenticatedUser(userId);

        return Response.status(Response.Status.OK).entity(response).build();
    }

}