package io.github.skybby15.allround.DTO.Sphere.Create;

import io.github.skybby15.allround.DTO.LocationDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record CreateSphereRequest(@NotBlank String name, @Valid LocationDTO location) {}
