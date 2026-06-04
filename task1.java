import java.util.Scanner;
public class task1 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        String address = scan.nextLine();
        int age = scan.nextInt();
        System.out.println(name);
        System.out.println(address);
        System.out.println(age);
  scan.close();
    }
    
}