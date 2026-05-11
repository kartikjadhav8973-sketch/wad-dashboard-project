// import java.util.Scanner;
// public class Takinginput {
//     public static void main(String [] arg){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your name:");
//         String name = sc.nextLine();
//         System.out.println("Hello, "+ name);
//         sc.close();
        
//     }
// }

import java.util.Scanner;

public class Takinginput {
    public static void main(String[] args) {   // String must be capital S

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Hello, " + name);

        sc.close();
    }
}
