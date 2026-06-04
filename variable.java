import java.util.Scanner;
class variable{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        int a = Integer.parseInt(scan.nextLine());
        int age = scan.nextInt();
        System.out.println("Hi, my name is" + " " + name);
        System.out.println("my age is"  +  " "  + age);
        System.out.println(a);

    scan.close();
    }
}