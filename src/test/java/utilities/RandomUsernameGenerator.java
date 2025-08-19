package utilities;

import java.util.Random;

public class RandomUsernameGenerator {
    static String[] firstNames = {"Jey", "Manoj", "Dinesh", "Dikshith", "Vignesh", "Parvathi", "Rahul", "", "James", "Olivia", "Liam", "Emma", "Noah", "Ava", "Elijah", "Sophia", "Lucas", "Isabella"};
    static String[] lastNames = {"Smith", " Giri", "Manju", "Arun", "Sushma", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Taylor", "Anderson"};
    static String specialChars = "@#$%&*!_-.";
    static Random rand = new Random();

    public static String generatePassword() {
        String first = firstNames[rand.nextInt(firstNames.length)];
        String last = lastNames[rand.nextInt(lastNames.length)];
        int number = rand.nextInt(90) + 10; // Two-digit number (10–99)
        char special = specialChars.charAt(rand.nextInt(specialChars.length()));
        return first + special + last + number; // e.g., Olivia#Jones42
    }

    public static String generateName() {
        String first = firstNames[rand.nextInt(firstNames.length)];
        String last = lastNames[rand.nextInt(lastNames.length)];
        return first + " " + last; // e.g., Olivia Jones
    }

    public static void main(String[] args) {
        System.out.println(generatePassword());
        System.out.println(generateName());

    }
}

