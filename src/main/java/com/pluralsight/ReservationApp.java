package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ReservationApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String firstname;
        String lastname;

        System.out.print("Please enter your name:");
        String name = scanner.nextLine().trim();
        System.out.print("What date will you be coming (MM/dd/yyyy):");
        String date = scanner.nextLine();
        System.out.print("How many tickets would you like?");
        int tickets = scanner.nextInt();

        firstname = name.substring(0,(name.indexOf(" ")));
        lastname = name.substring(name.lastIndexOf(" "));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate updatedDate = LocalDate.parse(date, formatter);


        String numberTickets = "ticket";
        if (tickets > 1){
            numberTickets = "tickets";
        }

        System.out.println(tickets + " " + numberTickets + " reserved for " + updatedDate + " under " + lastname + ", " + firstname);

        scanner.close();
    }
}
