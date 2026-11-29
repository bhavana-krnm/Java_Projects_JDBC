package HospitalPatientManagement;

import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        PatientDAO dao=new PatientDAO();

        Patient p1=new Patient(
                101,
                "Bhavana",
                21,
                "Fever",
                "Dr.Ravi",
                5000
        );

        dao.registerPatient(p1);

        System.out.println("\nAll Patients");
        dao.displayPatients();

        System.out.print("\nEnter Patient ID to Search : ");
        int searchId=sc.nextInt();

        dao.searchPatient(searchId);

        System.out.print("\nEnter Patient ID to Update Doctor : ");
        int updateId=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Doctor Name : ");
        String doctorName=sc.nextLine();

        dao.updateDoctor(updateId,doctorName);

        dao.searchPatient(updateId);

        System.out.print("\nEnter Patient ID to Delete : ");
        int deleteId=sc.nextInt();

        dao.deletePatient(deleteId);

        System.out.println("\nRemaining Patients");
        dao.displayPatients();
    }
}