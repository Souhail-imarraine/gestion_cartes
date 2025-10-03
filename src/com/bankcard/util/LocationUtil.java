package com.bankcard.util;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for location-based fraud detection
 */
public class LocationUtil {
    
    // Simplified location database with major cities and their coordinates
    private static final Map<String, Coordinates> CITY_COORDINATES = new HashMap<>();
    
    static {
        // French cities
        CITY_COORDINATES.put("PARIS", new Coordinates(48.8566, 2.3522));
        CITY_COORDINATES.put("MARSEILLE", new Coordinates(43.2965, 5.3698));
        CITY_COORDINATES.put("LYON", new Coordinates(45.7640, 4.8357));
        CITY_COORDINATES.put("TOULOUSE", new Coordinates(43.6047, 1.4442));
        CITY_COORDINATES.put("NICE", new Coordinates(43.7102, 7.2620));
        CITY_COORDINATES.put("BORDEAUX", new Coordinates(44.8378, -0.5792));
        
        // International cities
        CITY_COORDINATES.put("LONDON", new Coordinates(51.5074, -0.1278));
        CITY_COORDINATES.put("NEW_YORK", new Coordinates(40.7128, -74.0060));
        CITY_COORDINATES.put("TOKYO", new Coordinates(35.6762, 139.6503));
        CITY_COORDINATES.put("SYDNEY", new Coordinates(-33.8688, 151.2093));
        CITY_COORDINATES.put("BERLIN", new Coordinates(52.5200, 13.4050));
        CITY_COORDINATES.put("MADRID", new Coordinates(40.4168, -3.7038));
    }
    
    private static class Coordinates {
        final double latitude;
        final double longitude;
        
        Coordinates(double latitude, double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }
    }
    
    /**
     * Calculate distance between two cities in kilometers
     * @param city1 First city
     * @param city2 Second city
     * @return Distance in kilometers, -1 if city not found
     */
    public static double calculateDistance(String city1, String city2) {
        Coordinates coord1 = CITY_COORDINATES.get(city1.toUpperCase());
        Coordinates coord2 = CITY_COORDINATES.get(city2.toUpperCase());
        
        if (coord1 == null || coord2 == null) {
            return -1; // City not found
        }
        
        return calculateHaversineDistance(coord1, coord2);
    }
    
    /**
     * Check if two locations are suspiciously far apart
     * @param location1 First location
     * @param location2 Second location
     * @param maxReasonableDistance Maximum reasonable distance in km
     * @return true if suspiciously far apart
     */
    public static boolean isSuspiciousDistance(String location1, String location2, double maxReasonableDistance) {
        double distance = calculateDistance(location1, location2);
        return distance > maxReasonableDistance;
    }
    
    /**
     * Check if location change is physically impossible given time difference
     * @param location1 First location
     * @param location2 Second location
     * @param timeDifferenceMinutes Time difference in minutes
     * @return true if physically impossible
     */
    public static boolean isPhysicallyImpossible(String location1, String location2, long timeDifferenceMinutes) {
        double distance = calculateDistance(location1, location2);
        if (distance <= 0) {
            return false; // Unknown locations, can't determine
        }
        
        // Assume maximum travel speed of 900 km/h (commercial aircraft)
        double maxPossibleDistance = (timeDifferenceMinutes / 60.0) * 900;
        return distance > maxPossibleDistance;
    }
    
    /**
     * Check if location is in a high-risk area
     * @param location Location to check
     * @return true if high-risk location
     */
    public static boolean isHighRiskLocation(String location) {
        // Simple implementation - in real world, this would use a comprehensive database
        String upperLocation = location.toUpperCase();
        return upperLocation.contains("UNKNOWN") || 
               upperLocation.contains("OFFSHORE") ||
               upperLocation.contains("PROXY");
    }
    
    /**
     * Get country from location string
     * @param location Location string
     * @return Country code or "UNKNOWN"
     */
    public static String getCountryFromLocation(String location) {
        String upperLocation = location.toUpperCase();
        
        if (upperLocation.contains("PARIS") || upperLocation.contains("MARSEILLE") || 
            upperLocation.contains("LYON") || upperLocation.contains("TOULOUSE") ||
            upperLocation.contains("NICE") || upperLocation.contains("BORDEAUX")) {
            return "FR";
        } else if (upperLocation.contains("LONDON")) {
            return "GB";
        } else if (upperLocation.contains("NEW_YORK")) {
            return "US";
        } else if (upperLocation.contains("TOKYO")) {
            return "JP";
        } else if (upperLocation.contains("SYDNEY")) {
            return "AU";
        } else if (upperLocation.contains("BERLIN")) {
            return "DE";
        } else if (upperLocation.contains("MADRID")) {
            return "ES";
        }
        
        return "UNKNOWN";
    }
    
    /**
     * Check if two locations are in different countries
     * @param location1 First location
     * @param location2 Second location
     * @return true if in different countries
     */
    public static boolean areDifferentCountries(String location1, String location2) {
        String country1 = getCountryFromLocation(location1);
        String country2 = getCountryFromLocation(location2);
        
        return !country1.equals(country2) && 
               !country1.equals("UNKNOWN") && 
               !country2.equals("UNKNOWN");
    }
    
    /**
     * Calculate Haversine distance between two coordinates
     * @param coord1 First coordinate
     * @param coord2 Second coordinate
     * @return Distance in kilometers
     */
    private static double calculateHaversineDistance(Coordinates coord1, Coordinates coord2) {
        final int R = 6371; // Earth's radius in kilometers
        
        double latDistance = Math.toRadians(coord2.latitude - coord1.latitude);
        double lonDistance = Math.toRadians(coord2.longitude - coord1.longitude);
        
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(coord1.latitude)) * Math.cos(Math.toRadians(coord2.latitude))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return R * c;
    }
}