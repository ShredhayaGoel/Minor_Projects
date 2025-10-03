package AGE_Calculator;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class age{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Welcome to the Age Calculator!");
             
        LocalDate currentDate = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


        try{
                    System.out.println("Enter your birth date (DD-MM-YYYY): ");

        String birthdate = sc.nextLine();
        LocalDate BirthDate = LocalDate.parse(birthdate , formatter);
        Period age = Period.between(BirthDate, currentDate);

            if(BirthDate.isAfter(currentDate)){
                System.out.println("Birth date cannot be in the future.");
            }
            else{
                System.out.println("Your age is: " + age.getYears() + " years, " + age.getMonths() + " months, and " + age.getDays() + " days.");
            }
        } catch (Exception e){
            System.out.println("An error occurred: ");
        }
        System.out.println("Do you want to calculate again? (yes/no): ");
        String choice = sc.nextLine().trim().toLowerCase();
        if(choice.equals("no")){
            System.out.println("Thank you for using the Age Calculator. Goodbye!");
            break;
        }
        }
        sc.nextLine();
        sc.close();

    }
}   
