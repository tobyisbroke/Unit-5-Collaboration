import java.util.Scanner;

public class SpoonerismGenerator {

    private final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        SpoonerismGenerator generator = new SpoonerismGenerator();
        generator.run();
    }

    public void run() {
        String firstWord;
        String secondWord;
        String spoonWord1;
        String spoonWord2;
        String outputLine;

        int vowelNdx1;
        int vowelNdx2;
    

        firstWord = getWord("first");
        secondWord = getWord("second");

        vowelNdx1 = vowelIndex(firstWord);
        vowelNdx2 = vowelIndex(secondWord);
        if (vowelNdx1 > 0 && vowelNdx2 > 0) {
            spoonWord1 = secondWord.substring(0, vowelNdx2) + firstWord.substring(vowelNdx1);
            spoonWord2 = firstWord.substring(0, vowelNdx1) + secondWord.substring(vowelNdx2);
            outputLine = firstWord + " and " + secondWord + " spoonerized are "
                    + spoonWord1 + " " + spoonWord2;
        } 
        else {
            outputLine = firstWord + " and " + secondWord + " cannot be spoonerized";
        }
        System.out.println(outputLine);
    }
    public String getWord(String position) {
        System.out.print("Enter " + position + " word to Spoonerize: ");
        return input.nextLine().trim();
    }
    public int vowelIndex(String word) {
        char letter;
        int index;
        for (index = 0; index < word.length(); ++index) {
            letter = Character.toUpperCase(word.charAt(index));
            if (index > 0 && letter == 'Y') {
                break;
            } else if (letter == 'A' || letter == 'E' || letter == 'I'
                    || letter == 'O' || letter == 'U') {
                break;
            }
        }
        return index;
    }
}