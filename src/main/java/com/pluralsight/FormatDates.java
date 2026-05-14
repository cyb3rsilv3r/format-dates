package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatDates {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formatted =now.format(fmt1);
        System.out.println(formatted);

        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formatted2 = now.format(fmt2);
        System.out.println(formatted2);

        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("EEEE dd, yyyy");
        String formatted3 = now.format(fmt3);
        System.out.println(formatted3);

        DateTimeFormatter fmt4  = DateTimeFormatter.ofPattern("EEEE, MMM dd, yyyy  HH:mm");
        String formatted4 = now.format(fmt4);
        System.out.println(formatted4);
    }//END OF MAIN



}//END OF PUBLIC CLASS
