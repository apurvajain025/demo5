
public class OOPSBannerApp {

    public static void main(String[] args) {

        // Declare and initialize banner lines using inline array initialization
        String[] lines = {
            String.join("   ",
                " ***** ",
                " ***** ",
                " ***** ",
                " ***** "
            ),
            String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "*      "
            ),
            String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
            ),
            String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "      *"
            ),
            String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "*     *"
            ),
            String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "*     *"
            ),
            String.join("   ",
                " ***** ",
                " ***** ",
                " ***** ",
                " ***** "
            )
        };

        // Enhanced for-loop to print banner
        for (String line : lines) {
            System.out.println(line);
        }
    }
}