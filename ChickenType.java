class ChickenType extends Poultry {
    String chickenType;
    
 
    ChickenType( int id, String breed, int age, String chickenType) {
        super(id,breed, age);
        this.chickenType = chickenType;
    }
    
    public void Displayinfo() {
        super.Displayinfo();
        System.out.println(" Type   : " + chickenType + " Chicken");
    }
}