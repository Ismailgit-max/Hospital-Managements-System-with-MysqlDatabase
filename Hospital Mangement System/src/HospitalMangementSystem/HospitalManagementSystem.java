package HospitalMangementSystem;


import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {

    private static final String url = "jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String password = "ismail";

     public static void main(String[] args) {

         try {
             Class.forName("com.mysql.cj.jdbc.Driver");
         } catch (ClassNotFoundException e){
             e.printStackTrace();
         }
         Scanner scanner = new Scanner(System.in);

         try{
             Connection connection = DriverManager.getConnection(url, username, password);
             Patient patient = new Patient(connection,scanner);
             Doctors doctors = new Doctors(connection,scanner);


             while(true){
                 System.out.println("HOSPITAL MANGEMENT SYSTEM");
                 System.out.println("1. Add Patient");
                 System.out.println("2.view Patients");
                 System.out.println("3.View Doctors");
                 System.out.println("4. Book Appointment");
                 System.out.println("5. Exits");
                 System.out.println("Enter your choice");
                 int choice = scanner.nextInt();
                 switch (choice){
                     case 1:
                         patient.addpatient();
                         System.out.println();
                         break;
                     case 2:
                         patient.viewPatient();
                         System.out.println();
                         break;

                         case 3:
                             doctors.viewDoctors();
                             System.out.println();
                             break;

                     case 4:
                         bookAppointment(patient,doctors,connection,scanner);
                         System.out.println();
                         break;


                         case 5:
                             System.out.println("THANK YOU FOR YOU!");
                             System.out.println("Bye!");
                             return;
                             default:
                                 System.out.println("Enter valid choice");
                 }
             }

         }catch (SQLException e){
             e.printStackTrace();

         }

    }
    public static void bookAppointment( Patient patient, Doctors doctors,Connection connection ,Scanner scanner){

        System.out.println("Enter Patient ID");
        int patientID = scanner.nextInt();
        System.out.println("Enter Doctor ID");
        int doctorID = scanner.nextInt();
        System.out.println("Enter appoinments9 date (yyyy-mm-dd):");
        String appoinmentDate = scanner.next();
        if(patient.getPatientById(patientID) && doctors.getDoctorsById(doctorID)){
            if(checkDoctorsAvailability(doctorID,appoinmentDate,connection)){
                String appointmentquery = "INSERT INTO appointments9 VALUES (patient_id ,doctor_id ,appoinment_date) VALUES (?,?,?)";
                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentquery);
                    preparedStatement.setInt(1,patientID);
                    preparedStatement.setInt(2,doctorID);
                    preparedStatement.setString(3,appoinmentDate);
                    int rowsAffected = preparedStatement.executeUpdate();
                    if(rowsAffected>0){
                        System.out.println("Appointment has been booked successfully");
                    }else{
                        System.out.println("Appointment has NOT been booked successfully");
                    }

                }catch (SQLException e){
                    e.printStackTrace();
                }


            }else {
                System.out.println("Doctors is not available");
            }

    }else{
            System.out.println("Patient ID or Doctor ID doesn't exist");
        }

}
      public static boolean checkDoctorsAvailability(int doctorID,String appoinmentDate,Connection connection){
         String query = "SELECT COUNT (*) FROM appointments9 WHERE doctor_id =? appoinments9_date = ?";
         try {
             PreparedStatement preparedStatement =connection.prepareStatement(query);
             preparedStatement.setInt(1,doctorID);
             preparedStatement.setString(2,appoinmentDate);
             ResultSet resultSet = preparedStatement.executeQuery();
             if(resultSet.next()){
                 int count = resultSet.getInt(1);
                 if(count==0){
                     return true;


                 }else {
                     return false;
                 }
             }
         }catch (SQLException e){
             e.printStackTrace();

         }
         return false;

      }
}
