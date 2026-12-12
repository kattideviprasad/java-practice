public class Main { // This class holds our whole program

    // This method says true if the date is already booked
    static boolean isBooked(String[] bookedDates, String date) { // Takes the list and one date
        int low = 0; // Start of the search area
        int high = bookedDates.length - 1; // End of the search area
        while (low <= high) { // Keep going while there is something left to check
            int mid = low + (high - low) / 2; // Find the middle position
            int result = bookedDates[mid].compareTo(date); // Compare the middle date with our date
            if (result == 0) { // Zero means both dates are the same
                return true; // We found it, so it is booked
            } else if (result < 0) { // Middle date comes before our date
                low = mid + 1; // Throw away the left half
            } else { // Middle date comes after our date
                high = mid - 1; // Throw away the right half
            } // End of if-else
        } // End of while loop
        return false; // We did not find it, so it is not booked
    } // End of isBooked method

    // This method prints whether the item is free on a date
    static void printAvailability(String[] bookedDates, String date) { // Takes the list and one date
        if (isBooked(bookedDates, date)) { // Ask: is this date booked?
            System.out.println(date + " -> BOOKED"); // Yes, so print BOOKED
        } else { // The date is not in the list
            System.out.println(date + " -> FREE"); // So print FREE
        } // End of if-else
    } // End of printAvailability method

    public static void main(String[] args) { // Java starts running from here
        String[] bookedDates = { // Booked dates, MUST be in sorted order
            "2026-01-05", // First booked date
            "2026-01-10", // Second booked date
            "2026-01-15", // Third booked date
            "2026-02-01", // Fourth booked date
            "2026-02-20" // Fifth booked date
        }; // End of the list

        System.out.println("Rental item: Camera"); // Print the item name
        printAvailability(bookedDates, "2026-01-15"); // This date is in the list
        printAvailability(bookedDates, "2026-01-16"); // This date is not in the list
        printAvailability(bookedDates, "2026-02-20"); // This is the last date in the list
        printAvailability(bookedDates, "2026-03-01"); // This date is after all bookings
    } // End of main method
} // End of class
