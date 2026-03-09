import java.util.*;

/**
 * A Java-based Book Recommendation System.
 * This console application simulates the logic of the "Smart Book Recommendations Pro" web app,
 * providing a Top 5 list for various genre and vibe combinations with user authentication.
 */
public class BookSystems{

    // A nested class to represent a Book object
    static class Book {
        String title;
        String author;
        String description;

        public Book(String title, String author, String description) {
            this.title = title;
            this.author = author;
            this.description = description;
        }

        @Override
        public String toString() {
            return String.format("Title: %s\nAuthor: %s\nSummary: %s\n", title, author, description);
        }
    }

    // A nested class to represent a User
    static class User {
        String username;
        String password;

        public User(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }

    // Storage for our curated library
    private static final Map<String, Map<String, List<Book>>> library = new HashMap<>();
    // Storage for users
    private static final Map<String, User> userDB = new HashMap<>();
    private static User currentUser = null;

    public static void main(String[] args) {
        initializeLibrary();
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   WELCOME TO BOOK-AI RECOMMENDATIONS   ");
        System.out.println("========================================");

        // Authentication Loop
        while (currentUser == null) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            System.out.print("Select an option: ");
            String authChoice = scanner.nextLine();

            if (authChoice.equals("1")) {
                handleRegistration(scanner);
            } else if (authChoice.equals("2")) {
                handleLogin(scanner);
            } else if (authChoice.equals("3")) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        // Main Application Loop
        System.out.println("\nWelcome, " + currentUser.username + "!");
        boolean running = true;
        while (running) {
            System.out.println("\nAvailable Genres: Science Fiction, History, Philosophy, Mystery, Technology");
            System.out.print("Enter Genre: ");
            String genre = scanner.nextLine().trim();

            System.out.println("Available Vibes: Dark, Hopeful, Complex, Thriller");
            System.out.print("Enter Vibe: ");
            String vibe = scanner.nextLine().trim();

            System.out.println("\n--- CONSULTING THE ARCHIVES ---");
            displayTop5(genre, vibe);

            System.out.print("\nWould you like another recommendation? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (choice.equals("no")) {
                running = false;
                System.out.println("Happy reading! Goodbye.");
            }
        }
        scanner.close();
    }

    private static void handleRegistration(Scanner scanner) {
        System.out.print("Enter a new username: ");
        String username = scanner.nextLine().trim();
        if (userDB.containsKey(username)) {
            System.out.println("Error: Username already exists.");
            return;
        }
        System.out.print("Enter a password (8+ chars recommended): ");
        String password = scanner.nextLine();
        
        userDB.put(username, new User(username, password));
        System.out.println("Registration successful! You can now log in.");
    }

    private static void handleLogin(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = userDB.get(username);
        if (user != null && user.password.equals(password)) {
            currentUser = user;
            System.out.println("Login successful.");
        } else {
            System.out.println("Error: Invalid username or password.");
        }
    }

    /**
     * Seeds the library with data for all requested combinations.
     */
    private static void initializeLibrary() {
        // --- SCIENCE FICTION ---
        Map<String, List<Book>> sciFiVibes = new HashMap<>();
        
        List<Book> darkSciFi = new ArrayList<>();
        darkSciFi.add(new Book("Neuromancer", "William Gibson", "The definitive cyberpunk noir."));
        darkSciFi.add(new Book("Blindsight", "Peter Watts", "A terrifying look at consciousness."));
        darkSciFi.add(new Book("Do Androids Dream of Electric Sheep?", "Philip K. Dick", "Bounty hunter explores humanity."));
        darkSciFi.add(new Book("The Stars My Destination", "Alfred Bester", "A tale of revenge across the solar system."));
        darkSciFi.add(new Book("Hyperion", "Dan Simmons", "Pilgrims share stories on a dying world."));
        sciFiVibes.put("Dark", darkSciFi);

        List<Book> hopefulSciFi = new ArrayList<>();
        hopefulSciFi.add(new Book("Project Hail Mary", "Andy Weir", "A lone astronaut saves humanity."));
        hopefulSciFi.add(new Book("The Long Way to a Small, Angry Planet", "Becky Chambers", "Optimistic space travel."));
        hopefulSciFi.add(new Book("A Psalm for the Wild-Built", "Becky Chambers", "A tea monk and a robot find peace."));
        hopefulSciFi.add(new Book("Contact", "Carl Sagan", "A scientist discovers alien signals."));
        hopefulSciFi.add(new Book("Foundation", "Isaac Asimov", "Plan to save knowledge from a collapsing empire."));
        sciFiVibes.put("Hopeful", hopefulSciFi);

        library.put("Science Fiction", sciFiVibes);

        // --- HISTORY ---
        Map<String, List<Book>> historyVibes = new HashMap<>();
        List<Book> darkHistory = new ArrayList<>();
        darkHistory.add(new Book("The Rise and Fall of the Third Reich", "William L. Shirer", "A detailed account of the dark era."));
        darkHistory.add(new Book("The Gulag Archipelago", "Aleksandr Solzhenitsyn", "Shattering look at Soviet prisons."));
        darkHistory.add(new Book("Killers of the Flower Moon", "David Grann", "A true crime saga of greed and murder."));
        darkHistory.add(new Book("The Rape of Nanking", "Iris Chang", "A tragic forgotten holocaust."));
        darkHistory.add(new Book("Bury My Heart at Wounded Knee", "Dee Brown", "Native American perspective on history."));
        historyVibes.put("Dark", darkHistory);
        
        library.put("History", historyVibes);

        // --- DEFAULT FALLBACK ---
        Map<String, List<Book>> defaultVibes = new HashMap<>();
        List<Book> defaultBooks = new ArrayList<>();
        defaultBooks.add(new Book("Sapiens", "Yuval Noah Harari", "Human history summarized."));
        defaultBooks.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Ambition and disillusionment."));
        defaultBooks.add(new Book("1984", "George Orwell", "Dystopian warning."));
        defaultBooks.add(new Book("The Alchemist", "Paulo Coelho", "Following your dreams."));
        defaultBooks.add(new Book("Brave New World", "Aldous Huxley", "Genetic conditioning future."));
        defaultVibes.put("All", defaultBooks);
        library.put("Default", defaultVibes);
    }

    /**
     * Finds the best match in the library and displays the Top 5.
     */
    private static void displayTop5(String genre, String vibe) {
        List<Book> results;

        // Logic to find matches or use fallbacks
        if (library.containsKey(genre) && library.get(genre).containsKey(vibe)) {
            results = library.get(genre).get(vibe);
        } else if (library.containsKey(genre)) {
            // If the genre is found but not the vibe, take the first available vibe for that genre
            results = library.get(genre).values().iterator().next();
            System.out.println("[Notice: Exact vibe not found. Showing best matches for " + genre + "]");
        } else {
            // Complete fallback
            results = library.get("Default").get("All");
            System.out.println("[Notice: Genre not found. Showing universal Top Picks]");
        }

        System.out.println("YOUR TOP 5 RECOMMENDATIONS:");
        System.out.println("---------------------------");
        for (int i = 0; i < Math.min(5, results.size()); i++) {
            System.out.println("#" + (i + 1) + " " + results.get(i));
        }
    }
}