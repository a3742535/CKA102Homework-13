package Hw6;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Calculator {
    private int x;
    private int y;
    private Scanner scanner = new Scanner(System.in);

    public void setup() throws CallException {
        try {
            int x = getOneNum("請輸入 x 的值: ");
            int y = getOneNum("請輸入 y 的值: ");
            
            if( x == 0 && y == 0 )
                throw new CallException("0的0次方沒有意義！");
            if( y < 0 )
                throw new CallException("次方為負值，結果回傳不為整數！");
            setX(x);
            setY(y);
        } catch (InputMismatchException e) {
            System.err.println("輸入格式不正確");
            scanner.nextLine(); // 清除錯誤輸入
            setup();
        } catch (CallException e) {
            System.err.println(e.getMessage());
            setup();
        }
    }

    public void powerXY(){
        int result = (int) Math.pow(this.x, this.y);
        
        System.out.println(x + "的" + y + "次方等於" + result);
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    int getOneNum(String prompt) {
        prompt = prompt.length() <= 0 ? "請輸入數字: " : prompt;
        System.out.print(prompt);
        int num = scanner.nextInt();
        return num;
    }

    protected boolean exitProgram() {
        System.out.print("要繼續執行嗎? (y/n): ");
        String input = scanner.next();
        System.out.println("===================================");
        if (!input.equalsIgnoreCase("y")) {
            return true;
        }
        return false;
    }
}
