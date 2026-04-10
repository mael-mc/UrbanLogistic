
package ec.edu.espoch.urbanlogistc;

public class Driver {
    
    public String FirstName;
    public String LastName;
    public String IdentifNumber;
    public int LicenNumber;
    public int yearsExperiense;

    public Driver() {
    }

    public Driver(String FirstName, String LastName, String IdentifNumber, int LicenNumber, int yearsExperiense) {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.IdentifNumber = IdentifNumber;
        this.LicenNumber = LicenNumber;
        this.yearsExperiense = yearsExperiense;
    }

    public float CalculateRoute (){
        return 0;
    }
    
    public float LevelBattery (){
        return 0;
    }
    
    public void Imprimir(){
        System.out.println("Fisrt Name: " +FirstName);
        System.out.println("Last Name: " +LastName);
        System.out.println("Number Identification: " +IdentifNumber);
        System.out.println("Number License: " +LicenNumber);
        System.out.println("Years Experiense: " +yearsExperiense);
    }
}
