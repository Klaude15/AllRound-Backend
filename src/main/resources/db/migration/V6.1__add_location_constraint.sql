ALTER TABLE spheres
ADD CONSTRAINT chk_sphere_location_valid
CHECK (
    location IS NULL
    OR (
        NOT ST_IsEmpty(location::geometry)
        AND ST_IsValid(location::geometry)
    )
);