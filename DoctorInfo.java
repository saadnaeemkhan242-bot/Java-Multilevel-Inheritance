package doctorInformation;
//Parent Class
public class person {
String name;
int age;
String gender;

//Contructor of person class
person(String n, int age, String gen){
    this.name = n;
    this.age = age;
    this.gender = gen;
}

//Method to display person details 
public void displayPerson(){
    System.out.println("\nName :" +name);
    System.out.println("Age :" +age);
    System.out.println("Gender :" +gender);
}
}

// Child Class inheriting Person
public class assistant extends person{
   int id;
   
   //Constructor of assistant class
   assistant(String n, int age, String gen, int id){
      super(n, age, gen); //Calls person constructor
      this.id = id;
   }
   
   //Method to display assiatant details
   public void displayAssistant(){
       super.displayPerson(); //Calls person method
       System.out.println("ID :" +id);
   }
}

//Grandchild Class inheriting assistant
public class doctor extends assistant{
    String specialist;
    
    //Constructor of Doctor class
   doctor(String n, int age, String gen, int id, String pro){
       super(n, age, gen, id); //Calls assistant constructor
       this.id = id;
       this.specialist = pro;
   } 
   
   //Method to display doctor details
   public void displayDoctor(){
       super.displayAssistant();
       System.out.println("Specialization :" +specialist);
   }
}

//Main Class
public class DoctorInfo {

    public static void main(String[] args) {
        //Creating doctor objrect
        doctor d = new doctor("Joe", 32, "Male", 107, "Heart Specialist");
        
        System.out.println("---Doctor Details---");
        
        //Dispaly all details  
        d.displayDoctor();
    }
}

