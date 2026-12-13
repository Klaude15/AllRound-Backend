package io.github.skybby15.allround.Util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

public final class LocationUtils {

  private static final int SRID = 4326;

  private static final GeometryFactory GEOMETRY_FACTORY =
      new GeometryFactory(new PrecisionModel(), SRID);

  private LocationUtils() {}

  public static Point createPoint(double latitude, double longitude) {
    return GEOMETRY_FACTORY.createPoint(new Coordinate(longitude, latitude));
  }
}
