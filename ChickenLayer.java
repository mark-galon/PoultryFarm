class ChickenLayer extends ChickenType {
    int numOfChickens;
    int eggsPerday;
 
    ChickenLayer(int id, String breed, int age, String chickenType, int numOfChickens, int eggsPerday) {
        super(id, breed, age,chickenType);
        this.numOfChickens = numOfChickens;
        this.eggsPerday = eggsPerday;
    }
    //Calculates the daily
    int Daily() {
        return numOfChickens * eggsPerday; 
    }
    //Calculates the weekly
    int Weekly() {
        return Daily() * 7;
    }
    //Calculates the monthly
    int Monthly() {
        return Daily() * 30;
    }
    //Calculates monthly earn
    double Earnings(double price) {
        return Monthly() * price;
    }
    public void Displayinfo() {
        super.Displayinfo();
        System.out.println(" Flock  : "+ numOfChickens +" chickens");
        System.out.println(" Rate   : "+ eggsPerday    +" egg(s)/chicken/day"); 
        System.out.println();


        System.out.println("||======================================||");
        System.out.println("||=========== EGG PRODUCTION ===========||");
        System.out.println("||======================================||");
        System.out.println();
        System.out.println(" Daily Production      : " + Daily());
        System.out.println(" Weekly Production     : " + Weekly());
        System.out.println(" Monthly Production    : " + Monthly());
    
        
    }
}