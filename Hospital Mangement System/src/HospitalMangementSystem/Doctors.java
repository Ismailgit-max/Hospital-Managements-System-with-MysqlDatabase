package HospitalMangementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {



        private Connection connection;


    public Doctors(Connection connection, Scanner scanner) {
        this.connection = connection;

    }


        public void viewDoctors() {
        String query = "select * from doctors";
        try {

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("Doctors:");
            System.out.println("+------------+------------------+-----------------------+");
            System.out.printf("| %-10s | %-16s | %-21s |\n",
                    "Doctor ID", "Name", "Specialization");
            System.out.println("+------------+------------------+-----------------------+");

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");

                System.out.printf("| %-10d | %-16s | %-21s |\n",
                        id, name, specialization);


            System.out.println("+------------+------------------+-----------------------+");


        }



        } catch (SQLException e) {
            e.printStackTrace();


        }

    }

        public boolean getDoctorsById(int id) {
        String query = "select * from Doctors where id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return true;

            }else  {
                return false;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    }

