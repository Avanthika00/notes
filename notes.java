import java.util.Scanner;

public class notes {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int choice;

        System.out.println("Welcome to my notes");
        do{
            System.out.println("Select any option:");

            System.out.println("1.Write your notes here:");

            System.out.println("2:Notify me");

            System.out.println("3.Archive my note:");

            System.out.println("4.Exit:");
            choice=sc.nextInt();

            
            switch(choice){
                case 1:
                System.out.println("Type your notes");
                break;

                case 2:
                System.out.println("Mention date. ");
                break;

                case 3:
                System.out.println("Notes archived");
                break;

                default:
                System.out.println("Successfully exited.");
                
                
            }
        }
        while(choice != 4);

        sc.close();
    }
}
