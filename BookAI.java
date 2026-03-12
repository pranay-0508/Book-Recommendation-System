import java.util.*;
public class BookAI{
    static class Book {
        String title;
        String author;
        String genre;
        int rating;
        Book(String t,String a,String g,int r){
            title=t;
            author=a;
            genre=g;
            rating=r;
        }
    }
    static class User{
        String username;
        String password;
        User(String u,String p){
            username=u;
            password=p;
        }
    }
    static Map<String,User> users = new HashMap<>();
    static List<Book> books = new ArrayList<>();
    static Map<String,List<Book>> history = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static void loadBooks(){
        books.add(new Book("Atomic Habits","James Clear","Self Help",5));
        books.add(new Book("1984","George Orwell","Fiction",4));
        books.add(new Book("The Alchemist","Paulo Coelho","Philosophy",5));
        books.add(new Book("Clean Code","Robert Martin","Technology",5));
        books.add(new Book("Sapiens","Yuval Noah Harari","History",4));
        books.add(new Book("The Martian","Andy Weir","Science Fiction",4));
        books.add(new Book("Dune","Frank Herbert","Science Fiction",5));
        Collections.sort(books, Comparator.comparing(b -> b.title.toLowerCase()));
    }
    static void register(){
        System.out.print("Username: ");
        String u = sc.nextLine();
        if(users.containsKey(u)){
            System.out.println("User already exists");
            return;
        }
        System.out.print("Password: ");
        String p = sc.nextLine();
        users.put(u,new User(u,p));
        System.out.println("Registration successful");
    }
    static void login(){
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        if(!users.containsKey(u) || !users.get(u).password.equals(p)){
            System.out.println("Login failed");
            return;
        }
        System.out.println("Login successful");
        while(true){
            System.out.println("\n1 View Books");
            System.out.println("2 Search Book (Binary Search)");
            System.out.println("3 Recommended Books");
            System.out.println("4 Sort Books by Rating");
            System.out.println("5 View My History");
            System.out.println("6 Logout");
            int ch = Integer.parseInt(sc.nextLine());
            switch(ch){
                case 1: viewBooks(); break;
                case 2: searchBook(); break;
                case 3: recommendBooks(); break;
                case 4: sortBooks(); break;
                case 5: showHistory(u); break;
                case 6: return;

            }
        }
    }
    static void viewBooks(){
        System.out.println("+----+---------------------------+----------------------+---------------+-------+");
        System.out.printf("| %-2s | %-25s | %-20s | %-13s | %-5s |\n",
                "ID","TITLE","AUTHOR","GENRE","RATE");
        System.out.println("+----+---------------------------+----------------------+---------------+-------+");
        for(int i=0;i<books.size();i++){
            Book b = books.get(i);
            System.out.printf("| %-2d | %-25s | %-20s | %-13s | %-5d |\n",
                    (i+1),b.title,b.author,b.genre,b.rating);
        }
        System.out.println("+----+---------------------------+----------------------+---------------+-------+");
    }
    static void searchBook(){
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        int left=0;
        int right=books.size()-1;
        while(left<=right){
            int mid=(left+right)/2;
            Book b=books.get(mid);
            int cmp=b.title.compareToIgnoreCase(title);
            if(cmp==0){
                System.out.println("\nBook Found:");
                System.out.println("+---------------------------+----------------------+");
                System.out.printf("| %-25s | %-20s |\n","TITLE","AUTHOR");
                System.out.println("+---------------------------+----------------------+");
                System.out.printf("| %-25s | %-20s |\n",b.title,b.author);
                System.out.println("+---------------------------+----------------------+");
                return;
            }
            if(cmp<0) left=mid+1;
            else right=mid-1;
        }
        System.out.println("Book not found");
    }
    static void recommendBooks(){
        PriorityQueue<Book> pq = new PriorityQueue<>(
                (a,b)->b.rating-a.rating
        );
        pq.addAll(books);
        System.out.println("\nTOP RECOMMENDED BOOKS");
        System.out.println("+----+---------------------------+----------------------+-------+");
        System.out.printf("| %-2s | %-25s | %-20s | %-5s |\n",
                "ID","TITLE","AUTHOR","RATE");
        System.out.println("+----+---------------------------+----------------------+-------+");
        int count=0;
        while(!pq.isEmpty() && count<5){
            Book b=pq.poll();
            System.out.printf("| %-2d | %-25s | %-20s | %-5d |\n",
                    count+1,b.title,b.author,b.rating);
            count++;
        }
        System.out.println("+----+---------------------------+----------------------+-------+");
    }
    static void sortBooks(){
        books.sort((a,b)->b.rating-a.rating);
        System.out.println("\nBooks Sorted by Rating");
        viewBooks();
    }
    static void showHistory(String user){
        List<Book> list = history.getOrDefault(user,new ArrayList<>());
        if(list.isEmpty()){
            System.out.println("No reading history");
            return;
        }
        System.out.println("\nYour Reading History:");
        for(Book b:list){
            System.out.println("- "+b.title);
        }
    }
    public static void main(String[] args){
        loadBooks();
        while(true){
            System.out.println("\n===== BOOK AI RECOMMENDATION SYSTEM =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");
            int ch=Integer.parseInt(sc.nextLine());
            switch(ch){
                case 1: register(); break;
                case 2: login(); break;
                case 3: System.exit(0);

            }
        }
    }
}