import java.util.Scanner;

/**
 * Parses a structured disaster-report tweet and prints its fields.
 * Example input:
 * #typ offer; #det free essential supplies 4 evacuees; #loc 2323 55th st, boulder; #lat 40.022; #lng -105.226;
 */
public class ParseTheTweet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt user and read the input tweet
        System.out.println("Enter a tweet below");
        String tweet = scanner.nextLine();

        // Variables to hold the indices for substring extraction
        int start;
        int finish;

        // --- 1. Extract Type ---
        // Find where the value begins (hashtag + 3 letters + space = 5 characters)
        start = tweet.indexOf("#") + 5;
        // Find where the value ends (at the semicolon)
        finish = tweet.indexOf(";");
        // Pull the text, remove whitespace, and convert to ALL CAPS
        String type = tweet.substring(start, finish).trim().toUpperCase();
        // Discard the processed part of the tweet to move to the next section
        tweet = tweet.substring(finish + 1);

        // --- 2. Extract Detail ---
        start = tweet.indexOf("#") + 5;
        finish = tweet.indexOf(";");
        // Pull the text, trim whitespace, and replace any commas with hyphens
        String detail = tweet.substring(start, finish).trim().replace(",", "-");
        tweet = tweet.substring(finish + 1);

        // --- 3. Extract Location ---
        start = tweet.indexOf("#") + 5;
        finish = tweet.indexOf(";");
        // Pull the text, trim, and replace commas with hyphens
        String location = tweet.substring(start, finish).trim().replace(",", "-");
        tweet = tweet.substring(finish + 1);

        // --- 4. Extract Latitude ---
        start = tweet.indexOf("#") + 5;
        finish = tweet.indexOf(";");
        String latitude = tweet.substring(start, finish).trim();
        tweet = tweet.substring(finish + 1);

        // --- 5. Extract Longitude ---
        start = tweet.indexOf("#") + 5;
        finish = tweet.indexOf(";");
        String longitude = tweet.substring(start, finish).trim();

        // Output the cleanly formatted variables using \t for tabs
        System.out.println("Type:\t\t" + type);
        System.out.println("Detail:\t\t" + detail);
        System.out.println("Location:\t" + location);
        System.out.println("Latitude:\t" + latitude);
        System.out.println("Longitude:\t" + longitude);

        scanner.close();
    }
}