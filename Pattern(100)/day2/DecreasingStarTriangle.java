
//  logic 
// program Profile (Ye program kya karta hai?)

// 👉 Ye program Decreasing Star Triangle print karta hai
// 👉 Har next row me stars 2 kam ho jaate hain

// 🔹 Output pattern:
// *******
// *****
// ***
// *


// First row → 7 stars

// Second row → 5 stars

// Third row → 3 stars

// Fourth row → 1 star


// ------------------------------------------------------------------------

public class DecreasingStarTriangle {
    public static void main(String[] args) {
        
        int n = 7;

        for (int i = 7; i >= 1; i -= 2) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}