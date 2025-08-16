package com.nkwa.util;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class DateUtils {
    public static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static LocalDate parse(String s){
        try { return LocalDate.parse(s); } catch(Exception e){
            try { return LocalDate.parse(s, FMT); } catch(Exception ex){ return LocalDate.now(); }
        }
    }
}
