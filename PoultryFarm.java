import java.util.Scanner;
public class PoultryFarm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     
    
    while(true){
        System.out.println("====== POULTRY FARM MANAGEMENT SYSTEM ======");
        System.out.print("Enter Chicken breed (Rode Island Red/White Leghorn etc.): ");
        String breed = sc.nextLine();

        System.out.print("Enter ID               : ");
        int id = sc.nextInt();
 
        System.out.print("Enter age (months)     : ");
        int age = sc.nextInt();
 
        System.out.print("Enter number of hens   : ");
        int numChicken = sc.nextInt();
 
        System.out.print("Eggs per hen per day   : ");
        int eggsPerDay = sc.nextInt();
 
        System.out.print("Price per egg          : ");
        double price = sc.nextDouble();
 
        ChickenLayer Layer = new ChickenLayer(id,breed, age,"Layer", numChicken, eggsPerDay);
        System.out.println("||======================================||");
        System.out.println("||========= FLOCK INFORMATION ==========||");
        System.out.println("||======================================||");

        Layer.Displayinfo();

        System.out.println(" Estimate Monthly Earn : PHP." + Layer.Earnings(price));
        System.out.println();
        System.out.println("==========================================");
        
        
        System.out.print("Do you want to enter another flock? (yes/no): ");
        sc.nextLine(); 
        String choice = sc.nextLine();
        
        if (choice.equalsIgnoreCase("no")) {
            System.out.println("Exiting program.....");
            break;
        
        
        }
        

    }
}   


}







































































































        
        
     
        
        
        
        
    
