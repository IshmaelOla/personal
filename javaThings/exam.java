import java.util.ArrayList;

public class exam {

    // ===== Ready-made code — do NOT change =====
    record Book(String title, int pages, String category) { }
    // ===========================================

    // ---- Task 1 (2 pts): print the difference between
    // the first and second parameter. ----
    static void printDifference(int first, int second) {
        System.out.println(first - second);
    }

    // ---- Task 2 (2 pts): return the total price including VAT.
    // price * (100 + vat) / 100. ----
    static double priceWithVat(double price, double vat) {
        double vattedPrice = price * (100 + vat) / 100;
        return vattedPrice;
    }

    // ---- Task 3 (4 pts): return the index of the first
    // space character in the sentence, or -1 if absent. ----
    static int findFirstSpace(String sentence) {
        int i = sentence.indexOf(" ");
        return i;
    }

    // ---- Task 4 (3 pts): return how many values are
    // greater than the given limit. ----
    static int countAbove(int[] measurements, int limit) {
       int above = 0;
        for ( int values : measurements ){
            if (limit < values) {
                above++;
            }
        } return above;
    }

    // ---- Task 5 (4 pts): return the product of all
    // values in the array. ----
    static int multiplyAll(int[] values) {
    int product = 1;  
        for ( int factors : values ){
            product = product * factors;
        } return product;
    }

    // ---- Task 6 (10 pts): records in a list ----

    // Return how many books belong to the given category.
    static int countCategory(ArrayList<Book> library, String category) {
        int count = 0;
        for (Book books : library){
            if (books.category.equals(category)) {
                count++;
            }
        }
        
        
        return count; // TODO
    }

    // Return the book with the highest page count.
    // If there is a tie, return the first one found.
    static Book findLongestBook(ArrayList<Book> library) {

        Book longest = library.get(0);
        for (Book books : library){
            if (books.pages > longest.pages) {
                longest = books;
            }
        }
        
        
        return longest; // TODO
    }

    // ---- Task 7 (10 pts): 2D array ----

    // Return the sum of all values in one row.
    static int calculateRowTotal(int[][] data, int rowIndex) {
        int row = 0;
        for (int i = 0; i < data[rowIndex-1].length;  i ++){
            row = data[rowIndex-1][i] + row;
        }
        return row; 
    }

    // Return the smallest value anywhere in the entire grid.
    static int findGridMinimum(int[][] data) {
       int min = data[0][0];
        for (int[] rows : data){
            for (int cols : rows){
                if(cols < min){
                    min = cols;
                }
            }
        }

        return min; 
    }

    public static void main(String[] args) {
        System.out.println("=== Task 1 ===");
        printDifference(18, 7);

        System.out.println("=== Task 2 ===");
        System.out.println("Total price: " + priceWithVat(100, 25.5));

        System.out.println("=== Task 3 ===");
        System.out.println("Hello world: " + findFirstSpace("Hello world"));
        System.out.println("Programming: " + findFirstSpace("Programming"));

        System.out.println("=== Task 4 ===");
        int[] temperatures = {12, 25, 18, 31, 9, 27};
        System.out.println("Above 20: " + countAbove(temperatures, 20));

        System.out.println("=== Task 5 ===");
        int[] factors = {2, 3, 4, 5};
        System.out.println("Product: " + multiplyAll(factors));

        System.out.println("=== Task 6 ===");
        var library = new ArrayList<Book>();
        library.add(new Book("The Hobbit", 310, "Fantasy"));
        library.add(new Book("Dune", 500, "Science Fiction"));
        library.add(new Book("Animal Farm", 112, "Fiction"));
        library.add(new Book("The Lord of the Rings", 1178, "Fantasy"));
        System.out.println("Fantasy books: " + countCategory(library, "Fantasy"));
        Book longest = findLongestBook(library);
        if (longest != null) {
            System.out.println("Longest book: " + longest.title());
        }

        System.out.println("=== Task 7 ===");
        int[][] sales = {
            {120, 150, 90},
            {200, 175, 130},
            {80, 110, 95}
        };
        System.out.println("Row 1 total: " + calculateRowTotal(sales, 1));
        System.out.println("Grid minimum: " + findGridMinimum(sales));
    }
}
