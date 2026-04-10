package ec.edu.espoch.urbanlogistc;

public class UrbanLogistc {

    public static void main(String[] args) {
        
        Driver [] driver;
        driver = new Driver [4];
        
        driver[0] = new Driver("Juan", "Moreno", "220937", 3889 ,3 );
        driver[1] = new Driver("Michael", "Gaspar", "118292", 5527 ,2 );
        driver[2] = new Driver("Steve", "Gomez", "888393", 1289 , 4 );
        driver[3] = new Driver("Jose", "Castillo", "928282", 1922 , 4 );
        
        for (int i = 0; i < driver.length; i++) {
            System.out.println(" Driver "+ (i+1));
            driver[i].Imprimir();
        }
    }
}
