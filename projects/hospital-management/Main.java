import java.util.ArrayList;
import java.util.Scanner;

// 1. Interface (Matches UML)
interface IManageable {
    void displayInfo();
}

// 2. Abstract Class Person (Matches UML)
abstract class Person implements IManageable {
    
    private String name;
    private int age;
    private String gender;

    public Person(String name, int age, String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    @Override
    public abstract void displayInfo();
}

// 3. Doctor Class (Matches UML)
class Doctor extends Person {
    
    private String doctorId;
    private String specialization;
    
    public Doctor(String name, int age, String gender, String doctorId, String specialization){
        super(name, age, gender);
        this.doctorId = doctorId;
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public String getDoctorId() { return doctorId; } // Renamed to match UML (Id vs ID)
    
    @Override
    public void displayInfo() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Specialization: " + specialization);
        System.out.println("---------------------------");
    }
}

// 4. Patient Class (Matches UML)
class Patient extends Person {
    
    private String patientId;
    private String ailment;
    
    public Patient(String name, int age, String gender, String patientId, String ailment){
        super(name, age, gender);
        this.patientId = patientId;
        this.ailment = ailment;
    }

    public String getPatientId() { return patientId; }
    public String getAilment() { return ailment; }

    @Override
    public void displayInfo(){
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Ailment: " + ailment);
        System.out.println("---------------------------");
    }
}

// 5. Hospital Manager Class (Matches UML)
class HospitalManager {
    
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();
    
    public void addDoctor(Doctor d){
        doctors.add(d);
        System.out.println("Success: Doctor added.");
    }
    
    public void addPatient(Patient p){
        patients.add(p);
        System.out.println("Success: Patient added.");
    }
    
    public Doctor findDoctor(String id){
        for(Doctor d : doctors){
            if(d.getDoctorId().equals(id)){
                return d;
            }
        }
        return null;
    }
    
    // Added check to see if list is empty
    public void listAllDoctors(){
        System.out.println("\n--- Doctor List ---");
        if(doctors.isEmpty()){
            System.out.println("No doctors found.");
        } else {
            for(Doctor d : doctors){
                d.displayInfo();
            }
        }
    }

    // Added this method to match your latest UML
    public void listAllPatients(){
        System.out.println("\n--- Patient List ---");
        if(patients.isEmpty()){
            System.out.println("No patients found.");
        } else {
            for(Patient p : patients){
                p.displayInfo();
            }
        }
    }
}

// 6. Main Class
public class Main {
    
    public static void show(){
        System.out.println("\n.......Hospital Management.....");
        System.out.println("1. Add a Doctor");
        System.out.println("2. Register a Patient");
        System.out.println("3. Book an Appointment");
        System.out.println("4. View all Doctors");
        System.out.println("5. View all Patients");
        System.out.println("6. Exit");
    }
        
    public static void main(String[] args){
      
        Scanner sc = new Scanner(System.in);
        HospitalManager hospital = new HospitalManager();
        
        boolean running = true;
        
        while(running){
            Main.show(); 
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consumes the 'Enter' key so nextLine works properly

            switch(choice){
                case 1:
                    System.out.print("Enter Doctor Name: ");
                    String dName = sc.nextLine();
                    // I used a scanner here so you can type different IDs
                    System.out.print("Enter Doctor ID: ");
                    String dId = sc.nextLine();
                    
                    Doctor d = new Doctor(dName, 40, "Male", dId, "Heart");
                    hospital.addDoctor(d);
                    break;
                        
                case 2:
                    System.out.print("Enter Patient Name: ");
                    String pName = sc.nextLine();
                    System.out.print("Enter Patient ID: ");
                    String pId = sc.nextLine();
                    
                    Patient p = new Patient(pName, 25, "Female", pId, "Fever");
                    hospital.addPatient(p);
                    break;
                
                case 3: // Book Appointment (Uses findDoctor)
                    System.out.print("Enter Doctor ID to book: ");
                    String searchId = sc.nextLine();
                    Doctor found = hospital.findDoctor(searchId);
                    
                    if(found != null){
                        System.out.println("Appointment Confirmed with Dr. " + found.getName());
                    } else {
                        System.out.println("Error: Doctor not found.");
                    }
                    break;

                case 4:
                    hospital.listAllDoctors();
                    break; 

                case 5:
                    hospital.listAllPatients();
                    break;

                case 6:
                    running = false;
                    System.out.println("Thank You!");
                    break;
                    
                default:
                    System.out.println("Enter valid choice");
            }
        }
    }  
}