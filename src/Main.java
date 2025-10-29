import java.rmi.MarshalledObject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello World!"); // Hello World wird angezeiget

        for (int i = 1; i <= 6; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
        int j = 1;
        int k = 2;
        // j ist gleich 1
        // k ist gleich 2
        int l = j + k;
        System.out.println(l); // 3 wird angezeiget
        System.out.println(j + k); // 3 wird nochmal angezeiget
    }
    System.out.println("Hallo from Mari Branch!");
    int j = 10;
}