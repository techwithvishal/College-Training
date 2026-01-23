// Hollow Triangle kya hota hai?

// 👉 Triangle jisme:

// First row → stars

// Last row → stars

// Left & Right border → stars

// Beech me space (hollow)



public class hollowtriangle {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {          // rows
            for (int j = 1; j <= i; j++) {      // columns

                // border condition
                if (j == 1 || j == i || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

// 🔷 Logic (Step-by-step Hinglish)
// 1️⃣ Outer loop (rows)
// for (int i = 1; i <= n; i++)


// 👉 Ye decide karta hai kitni rows hongi

// 2️⃣ Inner loop (columns)
// for (int j = 1; j <= i; j++)


// 👉 Har row me kitne characters print honge

// 3️⃣ Border condition (MAIN LOGIC)
// if (j == 1 || j == i || i == n)


// Iska matlab:

// j == 1 → left border

// j == i → right border

// i == n → last row (full stars)

// 👉 Agar ye condition true → *
// 👉 Nahi to → space " "
