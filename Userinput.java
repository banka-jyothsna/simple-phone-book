import java.util.Scanner;

public class Userinput {
    public static void main(String[] args) {
        Operations op=new Operations();
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println(" 1. Add contact \n  2. search contact\n" +
                    " 3.delete contact \n 4.display contacts\n 5.exit");
            System.out.println("enter operation:");
            int el=sc.nextInt();
            sc.nextLine();
            if(el==5)
                break;
            switch (el){
                case 1:
                    System.out.println("enter name:");
                    String name=sc.nextLine();
                    System.out.println("enter type:");
                    String type=sc.nextLine();
                    System.out.println("enter phone number:");
                    String num=sc.nextLine();
                    op.Addcontact(name,type,num);
                    System.out.println("contact added..");
                    break;
                case 2:
                    System.out.println("enter name to search");
                    String n= sc.nextLine();
                    op.searchcontact(n);
                    break;
                case 3:
                    System.out.println("enter name to delete");
                    String del= sc.nextLine();
                    op.deletecontact(del);
                    break;
                case 4:op.displaycontacts();
                break;
                default: break;
            }
        }
    }
}
