package com.bankcard.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit; 

/**
 * Utility class for date and time operations
 */
public class DateTimeUtil {
    
    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    
    /**
     * Format date time to default format
     * @param dateTime Date time to format
     * @return Formatted string
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DEFAULT_FORMATTER) : "";
    }
    
    /**
     * Format date time to date only
     * @param dateTime Date time to format
     * @return Formatted date string
     */
    public static String formatDate(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DATE_FORMATTER) : "";
    }
    
    /**
     * Format date time to time only
     * @param dateTime Date time to format
     * @return Formatted time string
     */
    public static String formatTime(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(TIME_FORMATTER) : "";
    }
    
    /**
     * Check if two operations are within suspicious time frame
     * @param operation1Time First operation time
     * @param operation2Time Second operation time
     * @param suspiciousMinutes Suspicious time frame in minutes
     * @return true if within suspicious time frame
     */
    public static boolean isWithinSuspiciousTimeFrame(LocalDateTime operation1Time, 
                                                     LocalDateTime operation2Time, 
                                                     long suspiciousMinutes) {
        if (operation1Time == null || operation2Time == null) {
            return false;
        }
        
        long minutesBetween = Math.abs(ChronoUnit.MINUTES.between(operation1Time, operation2Time));
        return minutesBetween <= suspiciousMinutes;
    }
    
    /**
     * Check if time is outside normal business hours
     * @param dateTime Date time to check
     * @return true if outside business hours
     */
    public static boolean isOutsideBusinessHours(LocalDateTime dateTime) {
        int hour = dateTime.getHour();
        return hour < 6 || hour > 22; // Before 6 AM or after 10 PM
    }
    
    /**
     * Check if date is weekend
     * @param dateTime Date time to check
     * @return true if weekend
     */
    public static boolean isWeekend(LocalDateTime dateTime) {
        return dateTime.getDayOfWeek().getValue() >= 6; // Saturday = 6, Sunday = 7
    }
    
    /**
     * Get start of day
     * @param dateTime Date time
     * @return Start of day (00:00:00)
     */
    public static LocalDateTime getStartOfDay(LocalDateTime dateTime) {
        return dateTime.truncatedTo(ChronoUnit.DAYS);
    }
    
    /**
     * Get end of day
     * @param dateTime Date time
     * @return End of day (23:59:59.999999999)
     */
    public static LocalDateTime getEndOfDay(LocalDateTime dateTime) {
        return dateTime.truncatedTo(ChronoUnit.DAYS).plusDays(1).minusNanos(1);
    }
    
    /**
     * Calculate hours between two date times
     * @param startTime Start time
     * @param endTime End time
     * @return Hours between the two times
     */
    public static long getHoursBetween(LocalDateTime startTime, LocalDateTime endTime) {
        return ChronoUnit.HOURS.between(startTime, endTime);
    }
    
    /**
     * Calculate minutes between two date times
     * @param startTime Start time
     * @param endTime End time
     * @return Minutes between the two times
     */
    public static long getMinutesBetween(LocalDateTime startTime, LocalDateTime endTime) {
        return ChronoUnit.MINUTES.between(startTime, endTime);
    }
    
    /**
     * Check if date time is in the past
     * @param dateTime Date time to check
     * @return true if in the past
     */
    public static boolean isInPast(LocalDateTime dateTime) {
        return dateTime.isBefore(LocalDateTime.now());
    }
    
    /**
     * Check if date time is in the future
     * @param dateTime Date time to check
     * @return true if in the future
     */
    public static boolean isInFuture(LocalDateTime dateTime) {
        return dateTime.isAfter(LocalDateTime.now());
    }
}