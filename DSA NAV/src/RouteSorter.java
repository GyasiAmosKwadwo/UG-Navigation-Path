import java.util.*;

/**
 * ROUTE SORTER (Merge Sort for Routes)
 * ------------------------------------
 * This class sorts lists of routes by total distance or arrival time using the
 * Merge Sort algorithm.
 * Merge Sort is a stable, efficient, divide-and-conquer sorting algorithm with
 * O(n log n) time complexity.
 *
 * Steps:
 * 1. Recursively split the list of routes into halves until each sublist has
 * one element.
 * 2. Merge the sorted sublists by comparing total distance (or arrival time)
 * for each route.
 * 3. The merge step ensures the resulting list is sorted by the chosen
 * criterion.
 * 4. Two variants: mergeSortByDistance and mergeSortByArrivalTime, each using a
 * custom merge function.
 */
public class RouteSorter {
    // Sorts routes by total distance using Merge Sort
    public static void mergeSortByDistance(List<List<Location>> routes, RouteFinder finder, int hour) {
        if (routes.size() <= 1)
            return;
        int mid = routes.size() / 2;
        List<List<Location>> left = new ArrayList<>(routes.subList(0, mid));
        List<List<Location>> right = new ArrayList<>(routes.subList(mid, routes.size()));
        mergeSortByDistance(left, finder, hour);
        mergeSortByDistance(right, finder, hour);
        merge(routes, left, right, finder, hour);
    }

    private static void merge(List<List<Location>> routes, List<List<Location>> left, List<List<Location>> right,
            RouteFinder finder, int hour) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            double leftDist = finder.getDistanceAndTime(left.get(i), hour)[0];
            double rightDist = finder.getDistanceAndTime(right.get(j), hour)[0];
            if (leftDist <= rightDist) {
                routes.set(k++, left.get(i++));
            } else {
                routes.set(k++, right.get(j++));
            }
        }
        while (i < left.size())
            routes.set(k++, left.get(i++));
        while (j < right.size())
            routes.set(k++, right.get(j++));
    }

    // Sorts routes by total arrival time (walking) using Merge Sort
    public static void mergeSortByArrivalTime(List<List<Location>> routes, RouteFinder finder, int hour) {
        if (routes.size() <= 1)
            return;
        int mid = routes.size() / 2;
        List<List<Location>> left = new ArrayList<>(routes.subList(0, mid));
        List<List<Location>> right = new ArrayList<>(routes.subList(mid, routes.size()));
        mergeSortByArrivalTime(left, finder, hour);
        mergeSortByArrivalTime(right, finder, hour);
        mergeByTime(routes, left, right, finder, hour);
    }

    private static void mergeByTime(List<List<Location>> routes, List<List<Location>> left, List<List<Location>> right,
            RouteFinder finder, int hour) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            double leftTime = finder.getDistanceAndTime(left.get(i), hour)[1];
            double rightTime = finder.getDistanceAndTime(right.get(j), hour)[1];
            if (leftTime <= rightTime) {
                routes.set(k++, left.get(i++));
            } else {
                routes.set(k++, right.get(j++));
            }
        }
        while (i < left.size())
            routes.set(k++, left.get(i++));
        while (j < right.size())
            routes.set(k++, right.get(j++));
    }
}
