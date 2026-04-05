public class Poultry {
    int id;
    String breed;
    int age;
     
    Poultry(int id,String breed, int age) {
        this.breed = breed;
        this.age = age;
        this.id  = id;
   
    }
    // Method to display info
    public void Displayinfo() {
        System.out.println();
        System.out.println(" ID     : " + id);
        System.out.println(" Breed  : " + breed);
        System.out.println(" Age    : " + age + " months");
    
    
    
    
    }


}