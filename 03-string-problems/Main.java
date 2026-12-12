import java.util.LinkedHashMap; // A map that remembers the order we add things
import java.util.Map; // The general Map type (stores key and value pairs)

public class Main { // This class holds our whole program

    static String reverse(String text) { // Turns a string backwards
        StringBuilder result = new StringBuilder(); // An empty box to build the answer
        for (int i = text.length() - 1; i >= 0; i--) { // Go from last letter to first
            result.append(text.charAt(i)); // Add this letter to the answer
        } // End of for loop
        return result.toString(); // Change the answer to a String and give it back
    } // End of reverse method

    static boolean isPalindrome(String text) { // Checks if it reads the same both ways
        int left = 0; // Start from the first letter
        int right = text.length() - 1; // Start from the last letter
        while (left < right) { // Go on until both meet in the middle
            if (text.charAt(left) != text.charAt(right)) { // Are the two letters different?
                return false; // Yes, so it is not a palindrome
            } // End of if
            left++; // Move one step to the right
            right--; // Move one step to the left
        } // End of while loop
        return true; // All letters matched, so it is a palindrome
    } // End of isPalindrome method

    static int countVowels(String text) { // Counts a, e, i, o, u
        int count = 0; // Start counting from zero
        for (char letter : text.toLowerCase().toCharArray()) { // Take each small letter one by one
            if ("aeiou".indexOf(letter) != -1) { // -1 means not found, so this means it is a vowel
                count++; // Add one to the count
            } // End of if
        } // End of for loop
        return count; // Give back the count
    } // End of countVowels method

    static Map<String, Integer> countWords(String text) { // Counts how many times each word comes
        Map<String, Integer> counts = new LinkedHashMap<>(); // Word is the key, count is the value
        for (String word : text.toLowerCase().split(" ")) { // Cut at spaces and take each word
            counts.put(word, counts.getOrDefault(word, 0) + 1); // Old count (or 0) plus one
        } // End of for loop
        return counts; // Give back all the counts
    } // End of countWords method

    public static void main(String[] args) { // Java starts running from here
        System.out.println("Reverse of hello: " + reverse("hello")); // Test reverse
        System.out.println("Is madam a palindrome? " + isPalindrome("madam")); // Test a palindrome
        System.out.println("Is hello a palindrome? " + isPalindrome("hello")); // Test a normal word
        System.out.println("Vowels in Programming: " + countVowels("Programming")); // Test vowel count

        String sentence = "Java is fun and Java is easy"; // The sentence to count words in
        System.out.println("Word count in: " + sentence); // Print the sentence
        for (Map.Entry<String, Integer> entry : countWords(sentence).entrySet()) { // Take each pair
            System.out.println(entry.getKey() + " = " + entry.getValue()); // Print word and count
        } // End of for loop
    } // End of main method
} // End of class
