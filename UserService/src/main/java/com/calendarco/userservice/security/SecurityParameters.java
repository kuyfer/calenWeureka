package com.calendarco.userservice.security;

public class SecurityParameters {
    public static final long EXPIRATION_TIME = 3*24*60*60*1000;
    public static final String SECRET = "a-string-secret-at-least-256-bits-long";
    public static final String PREFIX = "Bearer ";
}
