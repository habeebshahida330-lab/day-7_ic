import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {

            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Display Doctor Details");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble();

                    Patient patient = new Patient(
                            id, name, age, disease,
                            doctorName, fee);

                    dao.registerPatient(patient);
                    break;

                case 2:
                    dao.displayAllPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();

                    Patient found = dao.searchPatient(searchId);

                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctor = sc.nextLine();

                    dao.updateDoctor(updateId, newDoctor);

                    Patient updated = dao.searchPatient(updateId);

                    if (updated != null) {
                        updated.displayDetails();
                    }
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    int deleteId = sc.nextInt();

                    dao.deletePatient(deleteId);
                    break;

                case 6:
                    System.out.print("Enter Doctor Name: ");
                    String docName = sc.nextLine();

                    System.out.print("Enter Doctor Age: ");
                    int docAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    Doctor doctor = new Doctor(
                            docName, docAge, specialization);

                    doctor.displayDetails();
                    break;

                case 7:
                    System.out.println("Program ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}