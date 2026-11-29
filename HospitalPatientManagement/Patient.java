package HospitalPatientManagement;

class Patient extends Person{
    private int age;
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient(int patientId,String patientName,int age,String disease,String doctorName,double consultationFee){
        super(patientId,patientName);
        this.age=age;
        this.disease=disease;
        this.doctorName=doctorName;
        this.consultationFee=consultationFee;
    }

    public int getAge(){
        return age;
    }

    public String getDisease(){
        return disease;
    }

    public String getDoctorName(){
        return doctorName;
    }

    public double getConsultationFee(){
        return consultationFee;
    }

    @Override
    public void displayDetails(){
        System.out.println("Patient ID : "+getId());
        System.out.println("Patient Name : "+getName());
        System.out.println("Age : "+age);
        System.out.println("Disease : "+disease);
        System.out.println("Doctor : "+doctorName);
        System.out.println("Fee : "+consultationFee);
    }
}