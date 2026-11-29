package HospitalPatientManagement;

class Doctor extends Person{

    public Doctor(int id,String name){
        super(id,name);
    }

    @Override
    public void displayDetails(){
        System.out.println("Doctor ID : "+getId());
        System.out.println("Doctor Name : "+getName());
    }
}