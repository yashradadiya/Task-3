// Book.java
import java.time.LocalDate;
import java.util.Objects;

public class Book {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private String genre;
    private int publicationYear;
    private BookStatus status;
    private String description;
    private LocalDate dateAdded;
    
    public enum BookStatus {
        AVAILABLE, BORROWED, RESERVED, LOST
    }
    
    // Constructor
    public Book(int id, String title, String author, String isbn, String genre, 
                int publicationYear, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.description = description;
        this.status = BookStatus.AVAILABLE;
        this.dateAdded = LocalDate.now();
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    
    public BookStatus getStatus() { return status; }
    public void setStatus(BookStatus status) { this.status = status; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDate getDateAdded() { return dateAdded; }
    public void setDateAdded(LocalDate dateAdded) { this.dateAdded = dateAdded; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return id == book.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("""
                ID: %d
                Title: %s
                Author: %s
                ISBN: %s
                Genre: %s
                Year: %d
                Status: %s
                Description: %s
                Date Added: %s
                """, id, title, author, isbn != null ? isbn : "N/A", 
                genre != null ? genre : "N/A", publicationYear, status, 
                description != null ? description : "No description", dateAdded);
    }
}

// User.java
import java.time.LocalDate;
import java.util.Objects;

public class User {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private UserType type;
    private LocalDate registrationDate;
    private boolean isActive;
    
    public enum UserType {
        REGULAR, STUDENT, FACULTY, PREMIUM
    }
    
    // Constructor
    public User(int id, String name, String email, String phone, String address, UserType type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.type = type;
        this.registrationDate = LocalDate.now();
        this.isActive = true;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public UserType getType() { return type; }
    public void setType(UserType type) { this.type = type; }
    
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return id == user.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("""
                ID: %d
                Name: %s
                Email: %s
                Phone: %s
                Address: %s
                Type: %s
                Registration Date: %s
                Status: %s
                """, id, name, email, phone != null ? phone : "N/A",
                address != null ? address : "N/A", type, registrationDate,
                isActive ? "Active" : "Inactive");
    }
}

// BookService.java
import java.util.*;
import java.util.stream.Collectors;

public class BookService {
    private List<Book> books;
    private int nextId;
    
    public BookService() {
        this.books = new ArrayList<>();
        this.nextId = 1;
        initializeSampleBooks();
    }
    
    private void initializeSampleBooks() {
        addBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", 
                "Fiction", 1925, "A classic American novel about the Jazz Age.");
        addBook("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", 
                "Fiction", 1960, "A gripping tale of racial injustice and childhood innocence.");
        addBook("1984", "George Orwell", "978-0-452-28423-4", 
                "Science Fiction", 1949, "A dystopian social science fiction novel.");
        
        // Set some books as borrowed for demonstration
        books.get(1).setStatus(Book.BookStatus.BORROWED);
    }
    
    public boolean addBook(String title, String author, String isbn, String genre, 
                          int publicationYear, String description) {
        try {
            Book book = new Book(nextId++, title, author, isbn, genre, publicationYear, description);
            books.add(book);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding book: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateBook(int id, String title, String author, String isbn, 
                             String genre, int publicationYear, String description) {
        Book book = findBookById(id);
        if (book != null) {
            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            book.setGenre(genre);
            book.setPublicationYear(publicationYear);
            book.setDescription(description);
            return true;
        }
        return false;
    }
    
    public boolean deleteBook(int id) {
        return books.removeIf(book -> book.getId() == id);
    }
    
    public Book findBookById(int id) {
        return books.stream()
                   .filter(book -> book.getId() == id)
                   .findFirst()
                   .orElse(null);
    }
    
    public List<Book> searchBooks(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>(books);
        }
        
        String term = searchTerm.toLowerCase().trim();
        return books.stream()
                   .filter(book -> 
                       book.getTitle().toLowerCase().contains(term) ||
                       book.getAuthor().toLowerCase().contains(term) ||
                       (book.getGenre() != null && book.getGenre().toLowerCase().contains(term)) ||
                       (book.getIsbn() != null && book.getIsbn().toLowerCase().contains(term))
                   )
                   .collect(Collectors.toList());
    }
    
    public List<Book> getBooksByStatus(Book.BookStatus status) {
        return books.stream()
                   .filter(book -> book.getStatus() == status)
                   .collect(Collectors.toList());
    }
    
    public List<Book> getBooksByGenre(String genre) {
        return books.stream()
                   .filter(book -> book.getGenre() != null && 
                                 book.getGenre().equalsIgnoreCase(genre))
                   .collect(Collectors.toList());
    }
    
    public boolean updateBookStatus(int id, Book.BookStatus status) {
        Book book = findBookById(id);
        if (book != null) {
            book.setStatus(status);
            return true;
        }
        return false;
    }
    
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
    
    public Map<String, Integer> getBookStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", books.size());
        stats.put("available", (int) books.stream().filter(b -> b.getStatus() == Book.BookStatus.AVAILABLE).count());
        stats.put("borrowed", (int) books.stream().filter(b -> b.getStatus() == Book.BookStatus.BORROWED).count());
        stats.put("reserved", (int) books.stream().filter(b -> b.getStatus() == Book.BookStatus.RESERVED).count());
        return stats;
    }
}

// UserService.java
import java.util.*;
import java.util.stream.Collectors;

public class UserService {
    private List<User> users;
    private int nextId;
    
    public UserService() {
        this.users = new ArrayList<>();
        this.nextId = 1;
        initializeSampleUsers();
    }
    
    private void initializeSampleUsers() {
        addUser("John Smith", "john@example.com", "+1-555-0123", 
                "123 Main St, City, State", User.UserType.REGULAR);
        addUser("Emma Johnson", "emma@example.com", "+1-555-0456", 
                "456 College Ave, University Town", User.UserType.STUDENT);
        addUser("Dr. Michael Brown", "michael@example.com", "+1-555-0789", 
                "789 Faculty Lane, Campus", User.UserType.FACULTY);
    }
    
    public boolean addUser(String name, String email, String phone, String address, User.UserType type) {
        try {
            // Check for duplicate email
            if (users.stream().anyMatch(user -> user.getEmail().equalsIgnoreCase(email))) {
                System.err.println("User with this email already exists!");
                return false;
            }
            
            User user = new User(nextId++, name, email, phone, address, type);
            users.add(user);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding user: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateUser(int id, String name, String email, String phone, String address, User.UserType type) {
        User user = findUserById(id);
        if (user != null) {
            // Check for duplicate email (excluding current user)
            if (users.stream().anyMatch(u -> u.getId() != id && u.getEmail().equalsIgnoreCase(email))) {
                System.err.println("Another user with this email already exists!");
                return false;
            }
            
            user.setName(name);
            user.setEmail(email);
            user.setPhone(phone);
            user.setAddress(address);
            user.setType(type);
            return true;
        }
        return false;
    }
    
    public boolean deleteUser(int id) {
        return users.removeIf(user -> user.getId() == id);
    }
    
    public User findUserById(int id) {
        return users.stream()
                   .filter(user -> user.getId() == id)
                   .findFirst()
                   .orElse(null);
    }
    
    public User findUserByEmail(String email) {
        return users.stream()
                   .filter(user -> user.getEmail().equalsIgnoreCase(email))
                   .findFirst()
                   .orElse(null);
    }
    
    public List<User> searchUsers(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>(users);
        }
        
        String term = searchTerm.toLowerCase().trim();
        return users.stream()
                   .filter(user -> 
                       user.getName().toLowerCase().contains(term) ||
                       user.getEmail().toLowerCase().contains(term) ||
                       (user.getPhone() != null && user.getPhone().contains(term))
                   )
                   .collect(Collectors.toList());
    }
    
    public List<User> getUsersByType(User.UserType type) {
        return users.stream()
                   .filter(user -> user.getType() == type)
                   .collect(Collectors.toList());
    }
    
    public boolean toggleUserStatus(int id) {
        User user = findUserById(id);
        if (user != null) {
            user.setActive(!user.isActive());
            return true;
        }
        return false;
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    public Map<String, Integer> getUserStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", users.size());
        stats.put("active", (int) users.stream().filter(User::isActive).count());
        stats.put("inactive", (int) users.stream().filter(u -> !u.isActive()).count());
        stats.put("students", (int) users.stream().filter(u -> u.getType() == User.UserType.STUDENT).count());
        stats.put("faculty", (int) users.stream().filter(u -> u.getType() == User.UserType.FACULTY).count());
        return stats;
    }
}

// LibraryManagementSystem.java
import java.util.*;

public class LibraryManagementSystem {
    private BookService bookService;
    private UserService userService;
    private Scanner scanner;
    
    public LibraryManagementSystem() {
        this.bookService = new BookService();
        this.userService = new UserService();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=".repeat(60));
        System.out.println("    📚 WELCOME TO LIBRARY MANAGEMENT SYSTEM 📚    ");
        System.out.println("=".repeat(60));
        
        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> bookManagementMenu();
                case 2 -> userManagementMenu();
                case 3 -> displayDashboard();
                case 4 -> {
                    System.out.println("\n🙏 Thank you for using Library Management System!");
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. 📖 Book Management");
        System.out.println("2. 👥 User Management");
        System.out.println("3. 📊 Dashboard");
        System.out.println("4. 🚪 Exit");
        System.out.println("=".repeat(40));
    }
    
    private void bookManagementMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("        BOOK MANAGEMENT");
            System.out.println("=".repeat(40));
            System.out.println("1. ➕ Add New Book");
            System.out.println("2. 📋 View All Books");
            System.out.println("3. 🔍 Search Books");
            System.out.println("4. ✏️  Update Book");
            System.out.println("5. 🗑️  Delete Book");
            System.out.println("6. 📊 Book Statistics");
            System.out.println("7. 🔄 Update Book Status");
            System.out.println("8. ⬅️  Back to Main Menu");
            System.out.println("=".repeat(40));
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewAllBooks();
                case 3 -> searchBooks();
                case 4 -> updateBook();
                case 5 -> deleteBook();
                case 6 -> displayBookStatistics();
                case 7 -> updateBookStatus();
                case 8 -> { return; }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
    
    private void userManagementMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("        USER MANAGEMENT");
            System.out.println("=".repeat(40));
            System.out.println("1. ➕ Add New User");
            System.out.println("2. 👥 View All Users");
            System.out.println("3. 🔍 Search Users");
            System.out.println("4. ✏️  Update User");
            System.out.println("5. 🗑️  Delete User");
            System.out.println("6. 📊 User Statistics");
            System.out.println("7. 🔄 Toggle User Status");
            System.out.println("8. ⬅️  Back to Main Menu");
            System.out.println("=".repeat(40));
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addUser();
                case 2 -> viewAllUsers();
                case 3 -> searchUsers();
                case 4 -> updateUser();
                case 5 -> deleteUser();
                case 6 -> displayUserStatistics();
                case 7 -> toggleUserStatus();
                case 8 -> { return; }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
    
    // Book Management Methods
    private void addBook() {
        System.out.println("\n📖 ADD NEW BOOK");
        System.out.println("-".repeat(20));
        
        String title = getStringInput("Enter book title: ");
        String author = getStringInput("Enter author name: ");
        String isbn = getStringInput("Enter ISBN (optional): ");
        String genre = getStringInput("Enter genre (optional): ");
        int year = getIntInput("Enter publication year: ");
        String description = getStringInput("Enter description (optional): ");
        
        if (bookService.addBook(title, author, isbn.isEmpty() ? null : isbn, 
                               genre.isEmpty() ? null : genre, year, 
                               description.isEmpty() ? null : description)) {
            System.out.println("✅ Book added successfully!");
        } else {
            System.out.println("❌ Failed to add book!");
        }
    }
    
    private void viewAllBooks() {
        System.out.println("\n📚 ALL BOOKS");
        System.out.println("=".repeat(50));
        
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("📭 No books found in the library.");
            return;
        }
        
        for (Book book : books) {
            System.out.println(book);
            System.out.println("-".repeat(50));
        }
        System.out.println("📊 Total books: " + books.size());
    }
    
    private void searchBooks() {
        String searchTerm = getStringInput("\n🔍 Enter search term (title/author/genre/isbn): ");
        List<Book> results = bookService.searchBooks(searchTerm);
        
        System.out.println("\n🔍 SEARCH RESULTS");
        System.out.println("=".repeat(50));
        
        if (results.isEmpty()) {
            System.out.println("📭 No books found matching your search.");
            return;
        }
        
        for (Book book : results) {
            System.out.println(book);
            System.out.println("-".repeat(50));
        }
        System.out.println("📊 Found " + results.size() + " book(s)");
    }
    
    private void updateBook() {
        int id = getIntInput("\n✏️ Enter book ID to update: ");
        Book book = bookService.findBookById(id);
        
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        
        System.out.println("\nCurrent book details:");
        System.out.println(book);
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        String title = getStringInputWithDefault("Title: ", book.getTitle());
        String author = getStringInputWithDefault("Author: ", book.getAuthor());
        String isbn = getStringInputWithDefault("ISBN: ", book.getIsbn());
        String genre = getStringInputWithDefault("Genre: ", book.getGenre());
        int year = getIntInputWithDefault("Publication Year: ", book.getPublicationYear());
        String description = getStringInputWithDefault("Description: ", book.getDescription());
        
        if (bookService.updateBook(id, title, author, isbn, genre, year, description)) {
            System.out.println("✅ Book updated successfully!");
        } else {
            System.out.println("❌ Failed to update book!");
        }
    }
    
    private void deleteBook() {
        int id = getIntInput("\n🗑️ Enter book ID to delete: ");
        Book book = bookService.findBookById(id);
        
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        
        System.out.println("\nBook to delete:");
        System.out.println(book);
        
        if (confirmAction("Are you sure you want to delete this book?")) {
            if (bookService.deleteBook(id)) {
                System.out.println("✅ Book deleted successfully!");
            } else {
                System.out.println("❌ Failed to delete book!");
            }
        }
    }
    
    private void updateBookStatus() {
        int id = getIntInput("\n🔄 Enter book ID to update status: ");
        Book book = bookService.findBookById(id);
        
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        
        System.out.println("\nCurrent book:");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Current Status: " + book.getStatus());
        
        System.out.println("\nSelect new status:");
        System.out.println("1. AVAILABLE");
        System.out.println("2. BORROWED");
        System.out.println("3. RESERVED");
        System.out.println("4. LOST");
        
        int statusChoice = getIntInput("Enter choice: ");
        Book.BookStatus newStatus = switch (statusChoice) {
            case 1 -> Book.BookStatus.AVAILABLE;
            case 2 -> Book.BookStatus.BORROWED;
            case 3 -> Book.BookStatus.RESERVED;
            case 4 -> Book.BookStatus.LOST;
            default -> null;
        };
        
        if (newStatus != null) {
            if (bookService.updateBookStatus(id, newStatus)) {
                System.out.println("✅ Book status updated successfully!");
            } else {
                System.out.println("❌ Failed to update book status!");
            }
        } else {
            System.out.println("❌ Invalid status choice!");
        }
    }
    
    private void displayBookStatistics() {
        Map<String, Integer> stats = bookService.getBookStatistics();
        
        System.out.println("\n📊 BOOK STATISTICS");
        System.out.println("=".repeat(30));
        System.out.println("📚 Total Books: " + stats.get("total"));
        System.out.println("✅ Available: " + stats.get("available"));
        System.out.println("📖 Borrowed: " + stats.get("borrowed"));
        System.out.println("🔒 Reserved: " + stats.get("reserved"));
        System.out.println("=".repeat(30));
    }
    
    // User Management Methods
    private void addUser() {
        System.out.println("\n👤 ADD NEW USER");
        System.out.println("-".repeat(20));
        
        String name = getStringInput("Enter user name: ");
        String email = getStringInput("Enter email: ");
        String phone = getStringInput("Enter phone (optional): ");
        String address = getStringInput("Enter address (optional): ");
        
        System.out.println("\nSelect user type:");
        System.out.println("1. REGULAR");
        System.out.println("2. STUDENT");
        System.out.println("3. FACULTY");
        System.out.println("4. PREMIUM");
        
        int typeChoice = getIntInput("Enter choice: ");
        User.UserType type = switch (typeChoice) {
            case 1 -> User.UserType.REGULAR;
            case 2 -> User.UserType.STUDENT;
            case 3 -> User.UserType.FACULTY;
            case 4 -> User.UserType.PREMIUM;
            default -> User.UserType.REGULAR;
        };
        
        if (userService.addUser(name, email, phone.isEmpty() ? null : phone, 
                               address.isEmpty() ? null : address, type)) {
            System.out.println("✅ User added successfully!");
        } else {
            System.out.println("❌ Failed to add user!");
        }
    }
    
    private void viewAllUsers() {
        System.out.println("\n👥 ALL USERS");
        System.out.println("=".repeat(50));
        
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("📭 No users found in the system.");
            return;
        }
        
        for (User user : users) {
            System.out.println(user);
            System.out.println("-".repeat(50));
        }
        System.out.println("📊 Total users: " + users.size());
    }
    
    private void searchUsers() {
        String searchTerm = getStringInput("\n🔍 Enter search term (name/email/phone): ");
        List<User> results = userService.searchUsers(searchTerm);
        
        System.out.println("\n🔍 SEARCH RESULTS");
        System.out.println("=".repeat(50));
        
        if (results.isEmpty()) {
            System.out.println("📭 No users found matching your search.");
            return;
        }
        
        for (User user : results) {
            System.out.println(user);
            System.out.println("-".repeat(50));
        }
        System.out.println("📊 Found " + results.size() + " user(s)");
    }
    
    private void updateUser() {
        int id = getIntInput("\n✏️ Enter user ID to update: ");
        User user = userService.findUserById(id);
        
        if (user == null) {
            System.out.println("❌ User not found!");
            return;
        }
        
        System.out.println("\nCurrent user details:");
        System.out.println(user);
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        String name = getStringInputWithDefault("Name: ", user.getName());
        String email = getStringInputWithDefault("Email: ", user.getEmail());
        String phone = getStringInputWithDefault("Phone: ", user.getPhone());
        String address = getStringInputWithDefault("Address: ", user.getAddress());
        
        System.out.println("\nSelect user type (current: " + user.getType() + "):");
        System.out.println("1. REGULAR");
        System.out.println("2. STUDENT");
        System.out.println("3. FACULTY");
        System.out.println("4. PREMIUM");
        System.out.println("5. Keep current");
        
        int typeChoice = getIntInput("Enter choice: ");
        User.UserType type = switch (typeChoice) {
            case 1 -> User.UserType.REGULAR;
            case 2 -> User.UserType.STUDENT;
            case 3 -> User.UserType.FACULTY;
            case 4 -> User.UserType.PREMIUM;
            default -> user.getType();
        };
        
        if (userService.updateUser(id, name, email, phone, address, type)) {
            System.out.println("✅ User updated successfully!");
        } else {
            System.out.println("❌ Failed to update user!");
        }
    }
    
    private void deleteUser() {
        int id = getIntInput("\n🗑️ Enter user ID to delete: ");
        User user = userService.findUserById(id);
        
        if (user == null) {
            System.out.println("❌ User not found!");
            return;
        }
        
        System.out.println("\nUser to delete:");
        System.out.println(user);
        
        if (confirmAction("Are you sure you want to delete this user?")) {
            if (userService.deleteUser(id)) {
                System.out.println("✅ User deleted successfully!");
            } else {
                System.out.println("❌ Failed to delete user!");
            }
        }
    }
    
    private void toggleUserStatus() {
        int id = getIntInput("\n🔄 Enter user ID to toggle status: ");
        User user = userService.findUserById(id);
        
        if (user == null) {
            System.out.println("❌ User not found!");
            return;
        }
        
        System.out.println("\nUser: " + user.getName());
        System.out.println("Current Status: " + (user.isActive() ? "Active" : "Inactive"));
        
        if (confirmAction("Toggle user status?")) {
            if (userService.toggleUserStatus(id)) {
                System.out.println("✅ User status updated successfully!");
                System.out.println("New Status: " + (user.isActive() ? "Active" : "Inactive"));
            } else {
                System.out.println("❌ Failed to update user status!");
            }
        }
    }
    
    private void displayUserStatistics() {
        Map<String, Integer> stats = userService.getUserStatistics();
        
        System.out.println("\n📊 USER STATISTICS");
        System.out.println("=".repeat(30));
        System.out.println("👥 Total Users: " + stats.get("total"));
        System.out.println("✅ Active Users: " + stats.get("active"));
        System.out.println("❌ Inactive Users: " + stats.get("inactive"));
        System.out.println("🎓 Students: " + stats.get("students"));
        System.out.println("👨‍🏫 Faculty: " + stats.get("faculty"));
        System.out.println("=".repeat(30));
    }
    
    // Dashboard
    private void displayDashboard() {
        System.out.println("\n📊 SYSTEM DASHBOARD");
        System.out.println("=".repeat(60));
        
        // Book Statistics
        Map<String, Integer> bookStats = bookService.getBookStatistics();
        System.out.println("📚 BOOK OVERVIEW");
        System.out.println("-".repeat(30));
        System.out.println("Total Books: " + bookStats.get("total"));
        System.out.println("Available: " + bookStats.get("available"));
        System.out.println("Borrowed: " + bookStats.get("borrowed"));
        System.out.println("Reserved: " + bookStats.get("reserved"));
        
        System.out.println();
        
        // User Statistics
        Map<String, Integer> userStats = userService.getUserStatistics();
        System.out.println("👥 USER OVERVIEW");
        System.out.println("-".repeat(30));
        System.out.println("Total Users: " + userStats.get("total"));
        System.out.println("Active Users: " + userStats.get("active"));
        System.out.println("Students: " + userStats.get("students"));
        System.out.println("Faculty: " + userStats.get("faculty"));
        
        System.out.println();
        
        // Recent Activity (simulated)
        System.out.println("📈 SYSTEM HEALTH");
        System.out.println("-".repeat(30));
        System.out.printf("Books Availability: %.1f%%\n", 
            bookStats.get("total") > 0 ? 
            (bookStats.get("available") * 100.0 / bookStats.get("total")) : 0);
        System.out.printf("User Activity Rate: %.1f%%\n", 
            userStats.get("total") > 0 ? 
            (userStats.get("active") * 100.0 / userStats.get("total")) : 0);
        
        System.out.println("=".repeat(60));
    }
    
    // Utility Methods
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }
    
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private String getStringInputWithDefault(String prompt, String defaultValue) {
        System.out.print(prompt + "[" + (defaultValue != null ? defaultValue : "") + "]: ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }
    
    private int getIntInputWithDefault(String prompt, int defaultValue) {
        System.out.print(prompt + "[" + defaultValue + "]: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid number, using default value: " + defaultValue);
            return defaultValue;
        }
    }
    
    private boolean confirmAction(String message) {
        System.out.print(message + " (y/N): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
    
    public static void main(String[] args) {
        try {
            LibraryManagementSystem system = new LibraryManagementSystem();
            system.start();
        } catch (Exception e) {
            System.err.println("❌ An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}