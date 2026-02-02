package metoder_array; //

public class Main {

    public static void main(String[] args) {

        String[] words = {"Hello", "World", "!"};

        printWords(words);
    }

    public static void printWords(String[] arr) {

        for (String word : arr) {
            System.out.print(word + " ");
        }
    }
}
