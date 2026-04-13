/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author phertzog2027
 */
// 1. Define the Contact Object
class Contact {
    String name, email, user;
    int year;

    public Contact(String name, String email, int year, String user) {
        this.name = name;
        this.email = email;
        this.year = year;
        this.user = user;
    }

    // Formats the contact for CSV saving
    public String toCSV() {
        return name + "," + email + "," + year + "," + user;
    }

    @Override
    public String toString() {
        return String.format("%-15s | %-20s | %-5d | %-10s", name, email, year, user);
    }
}

public class Main {
    private static final ArrayList<Contact> contacts = new ArrayList<>();
    private static final String FILE_PATH = "Contacts/contacts.csv";

    public static void main(String[] args) {
        loadFromCSV(); // Load existing data on startup
        Scanner sc = new Scanner(System.in);
        String choice = "";

        while (!choice.equals("q")) {
            System.out.println("\n--- Contact Manager ---");
            System.out.println("[a] Add  [e] Sort by Email  [y] Sort by Year  [n] Sort by Name  [q] Quit");
            System.out.print("Select: ");
            choice = sc.nextLine().toLowerCase();

            switch (choice) {
                case "a" -> addContact(sc);
                case "e" -> { 
                    contacts.sort(Comparator.comparing(c -> c.email));
                    displayContacts();
                }
                case "y" -> { 
                    contacts.sort(Comparator.comparingInt(c -> c.year));
                    displayContacts();
                }
                case "n" -> { 
                    contacts.sort(Comparator.comparing(c -> c.name));
                    displayContacts();
                }
            }
        }
        saveToCSV(); // Save data before exiting
    }

    private static void addContact(Scanner sc) {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Year: "); int year = Integer.parseInt(sc.nextLine());
        System.out.print("User: "); String user = sc.nextLine();

        contacts.add(new Contact(name, email, year, user));
        System.out.println("Contact added locally.");
    }

    private static void displayContacts() {
        System.out.println("\n" + String.format("%-15s | %-20s | %-5s | %-10s", "Name", "Email", "Year", "User"));
        System.out.println("------------------------------------------------------------------");
        for (Contact c : contacts) System.out.println(c);
    }

    private static void saveToCSV() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Contact c : contacts) {
                bw.write(c.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    private static void loadFromCSV() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            new File("Contacts").mkdirs();
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    contacts.add(new Contact(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }
}