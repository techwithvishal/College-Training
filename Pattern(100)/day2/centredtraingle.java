// ----------------------Logic-------------

// Centered Triangle (Star Pattern) – Theory / Logic

// Maan lo hume 5 rows ka centered triangle print karna hai:

//     *
//    ***
//   *****
//  *******
// *********

// 🔍 Observation (Pattern ko tod ke samjho)

// Har row me 2 cheezein hoti hain:

// 1️⃣ Spaces (Left side)

// Har row ke start me kuch spaces hote hain taaki triangle center me aaye

// Formula:

// Spaces = (Total Rows - Current Row)


// Example (rows = 5):

// Row 1 → 4 spaces

// Row 2 → 3 spaces

// Row 3 → 2 spaces

// Row 4 → 1 space

// Row 5 → 0 spaces

// 2️⃣ Stars (*)

// Har row me odd number of stars hote hain

// Pattern:

// Stars = (2 × Current Row - 1)


// Example:

// Row 1 → 1 star

// Row 2 → 3 stars

// Row 3 → 5 stars

// Row 4 → 7 stars

// Row 5 → 9 stars

// 🧠 Overall Logic (Step-by-Step)

// Outer loop → rows ke liye (1 se n tak)

// Inner loop 1 → spaces print kare

// Inner loop 2 → stars print kare

// Har row ke baad → println() (next line)



class centeredtriangle {
    public static void main(String[] args) {

        int rows = 5;  // total number of rows

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {

            // 1️⃣ Print spaces
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }

            // 2️⃣ Print stars
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }

            // Move to next line after each row
            System.out.println();
        }
    }
}
