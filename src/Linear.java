import java.util.Locale;

public class Linear {
    static void maia (String[] args) {
        String[] arr = {"E","A","I","R"};
        char letter = 'a';
        for (int i = 0; i < arr.length; i++) {
            if (arr.equals(letter)){
                System.out.println("Target index: "+i);
            }
        }
    }
}
