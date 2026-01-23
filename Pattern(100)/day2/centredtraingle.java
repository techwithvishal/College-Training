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
