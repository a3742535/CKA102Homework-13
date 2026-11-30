package Hw6;

public class CalTest {
    public static void main(String[] args) {
        Calculator cal = new Calculator();
        
        while (true) {
            try {
                cal.setup();
                cal.powerXY();
            } catch (CallException e) {
                System.err.println(e.getMessage());
            }
            if (cal.exitProgram()) {
                break;
            }
        }
    }
}
