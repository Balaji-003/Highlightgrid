import java.util.*;
public class  HighlightGrid
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        while (true) 
        {
            System.out.print("Enter array size (for NxN array): ");
            String input = sc.nextLine();

            try 
            {
                n = Integer.parseInt(input);
                if (n > 0)
                    break;
                else
                    System.out.println("Please enter a positive integer.");
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        int[][] grid = new int[n][n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                grid[i][j] = (rand.nextInt(10) + 1) * 2;
            }
        }

        System.out.println("\nGenerated 2D array:");
        printGrid(grid, -1);  

        int highlight = 0;

        while (true) 
        {
            System.out.print("\nEnter a number to highlight (even number 2-20): ");
            String input = sc.nextLine();

            try 
            {
                highlight = Integer.parseInt(input);

                if (highlight >= 2 && highlight <= 20 && highlight % 2 == 0)
                    break;
                else
                    System.out.println("Enter only even numbers from 2 to 20.");
            }
            catch (Exception e) 
            {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        System.out.println("\nArray with " + highlight + " highlighted:");
        int count = printGrid(grid, highlight);

        System.out.println("\nNumber " + highlight + " appeared " + count + " time(s)");
    }

    public static int printGrid(int[][] grid, int highlight) 
    {
        int n = grid.length;
        int count = 0;

        System.out.print("    ");
        for (int i = 0; i < n; i++) 
        {
            System.out.printf("%02d  ", i);
        }
        System.out.println();

        System.out.print("   +");
        for (int i = 0; i < n; i++) System.out.print("----");
        System.out.println("+");

        for (int i = 0; i < n; i++) 
        {
            System.out.printf("%02d | ", i);

            for (int j = 0; j < n; j++) 
            {
                int val = grid[i][j];

                if (val == highlight) 
                {
                    System.out.printf("[%02d] ", val);
                    count++;
                } 
                else 
                {
                    System.out.printf("%02d  ", val);
                }
            }
            System.out.println("|");
        }

        System.out.print("   +");
        for (int i = 0; i < n; i++) System.out.print("----");
        System.out.println("+");

        return count;
    }
}
