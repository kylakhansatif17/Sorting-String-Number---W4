import java.util.Scanner;

public class Strings
{
    public static void main(String[] args)
    {
        String[] wordList;
        int size;

        Scanner scan = new Scanner(System.in);

        System.out.print("How many words do you want to sort? ");
        size = scan.nextInt();
        scan.nextLine();

        wordList = new String[size];

        System.out.println("Enter the words:");

        for(int i = 0; i < size; i++)
            wordList[i] = scan.nextLine();

        Sorting.insertionSort(wordList);

        System.out.println("\nWords sorted (descending):");

        for(int i = 0; i < size; i++)
            System.out.println(wordList[i]);
    }
}