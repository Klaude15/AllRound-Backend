ALTER TABLE spheres
    ADD COLUMN location GEOGRAPHY(POINT, 4326);

CREATE INDEX idx_spheres_location
    ON spheres USING GIST (location);