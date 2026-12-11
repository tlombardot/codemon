package trace;

import java.util.Arrays;
import java.util.Comparator;

import static java.lang.Math.*;

public class ChristmasPath {

    public static final double R = 6378137.0;
    public static final double EARTH_RADIUS_KM = 6371.0;
    private Point[] traces;

    public String[] readTrace(String path) {
        return path.trim().split("\\s+");
    }

    public Point[] convertToPoint(String[] traces) {
        this.traces = Arrays.stream(traces)
                .map(trace -> trace.split(","))
                .map(parts -> new Point(
                        Double.parseDouble(parts[0]),
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2])))
                .toArray(Point[]::new);
        return this.traces;
    }

    public Point[] sortTrace() {
        this.traces = Arrays.stream(this.traces)
                .sorted(Comparator.comparing(Point::order))
                .toArray(Point[]::new);
        return this.traces;
    }


    public Point convertToWGS84(Point p){
        double lon = (p.x() / R) * 180.0 / PI;
        double lat = (2 * atan(Math.exp(p.y() / R)) - PI / 2) * 180.0 / PI;
        return new Point(p.order(), lon, lat);
    }

    public double calculateDistance(){
        Point first = convertToWGS84(this.traces[0]);
        Point last = convertToWGS84(this.traces[this.traces.length - 1]);

        Result segmentRadians = convertRadians(first, last);

        double a = haversineTerm(segmentRadians);
        double c = 2 * atan2(sqrt(a), sqrt(1-a));
        return EARTH_RADIUS_KM * c;

    }

    private static double haversineTerm(Result result) {
        double distanceLat = result.lat2() - result.lat1();
        double distanceLon = result.lon2() - result.lon1();
        return sin(distanceLat/2) * sin(distanceLat/2) + cos(result.lat1()) * cos(result.lat2()) * sin(distanceLon/2) * sin(distanceLon/2);
    }

    private static Result convertRadians(Point first, Point last) {
        double lat1 = toRadians(first.y());
        double lon1 = toRadians(first.x());
        double lat2 = toRadians(last.y());
        double lon2 = toRadians(last.x());
        return new Result(lat1, lon1, lat2, lon2);
    }

    private record Result(double lat1, double lon1, double lat2, double lon2) {
    }
}
