import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //HEADER INFORMATION
        System.out.print("Enter the school name: ");
        String school_name = input.nextLine();

        System.out.print("Enter the teacher's name: ");
        String teacher_name = input.nextLine();

        System.out.print("Enter the student's grade: ");
        int grade = input.nextInt();

        System.out.print("Enter the academic year: ");
        int year = input.nextInt();
        input.nextLine(); // Clear buffer


        //Defining the number of students
        int numStudents = 2;

        //STUDENT ARRAYS
        String[] names = new String[numStudents];
        double[] english = new double[numStudents];
        double[] math = new double[numStudents];
        double[] history = new double[numStudents];
        double[] geography = new double[numStudents];
        double[] science = new double[numStudents];
        double[] programming = new double[numStudents];
        double[] total = new double[numStudents];
        char[] gradeLetter = new char[numStudents];


        // INPUT STUDENT DATA
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter data for Student " + (i + 1));

            System.out.print("Student Name: ");
            names[i] = input.nextLine();

            System.out.print("English: ");
            english[i] = input.nextDouble();

            System.out.print("Math: ");
            math[i] = input.nextDouble();

            System.out.print("History: ");
            history[i] = input.nextDouble();

            System.out.print("Geography: ");
            geography[i] = input.nextDouble();

            System.out.print("Science: ");
            science[i] = input.nextDouble();

            System.out.print("Programming: ");
            programming[i] = input.nextDouble();

            input.nextLine(); // Clear buffer

            // Compute total marks
            total[i] = english[i] + math[i] + history[i] + geography[i] + science[i] + programming[i];

            // Grading criteria
            if (total[i] >= 540) {
                gradeLetter[i] = 'A';
            } else if (total[i] >= 480) {
                gradeLetter[i] = 'B';
            } else if (total[i] >= 420) {
                gradeLetter[i] = 'C';
            } else if (total[i] >= 360) {
                gradeLetter[i] = 'D';
            } else {
                gradeLetter[i] = 'F';
            }
        }


        //SUBJECT TOTALS and AVERAGES
        double totalEng = 0, totalMath = 0, totalHist = 0;
        double totalGeo = 0, totalSci = 0, totalProg = 0;
        double grandtotal = 0;

        for (int i = 0; i < numStudents; i++) {
            totalEng += english[i];
            totalMath += math[i];
            totalHist += history[i];
            totalGeo += geography[i];
            totalSci += science[i];
            totalProg += programming[i];

            grandtotal +=total[i];
        }

        double avgEng = totalEng / numStudents;
        double avgMath = totalMath / numStudents;
        double avgHist = totalHist / numStudents;
        double avgGeo = totalGeo / numStudents;
        double avgSci = totalSci / numStudents;
        double avgProg = totalProg / numStudents;
        double grandAvg = grandtotal / numStudents;


        // Counting the Grades
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        for (int i = 0; i < numStudents; i++) {
            switch (gradeLetter[i]) {
                case 'A': countA++; break;
                case 'B': countB++; break;
                case 'C': countC++; break;
                case 'D': countD++; break;
                case 'F': countF++; break;
            }
        }


        //FINAL REPORT
        System.out.println("\n---------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("                                  School Name: " + school_name);
        System.out.println("                                       Teacher: " + teacher_name);
        System.out.println("                                          Grade: " + grade);
        System.out.println("                                           Year: " + year);
        System.out.println("========================================================================================================================================");
        System.out.println("Student Name         English\t\t Math\t\t History\t\t Geography\t\t Science\t\t Programming\t\t Total\t\t Rank");
        System.out.println("========================================================================================================================================");

        for (int i = 0; i < numStudents; i++) {
            System.out.printf("%-15s %10.2f        %8.2f    %8.2f      %10.2f        %9.2f    %12.2f             %8.2f      %c\n",
                    names[i], english[i], math[i], history[i], geography[i],
                    science[i], programming[i], total[i], gradeLetter[i]);
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("TOTALS:           %8.2f        %8.2f    %8.2f      %10.2f        %9.2f    %12.2f           %10.2f\n",
                totalEng, totalMath, totalHist, totalGeo, totalSci, totalProg, grandtotal);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("AVERAGES:         %8.2f        %8.2f    %8.2f      %10.2f        %9.2f    %12.2f           %10.2f\n",
                avgEng, avgMath, avgHist, avgGeo, avgSci, avgProg, grandAvg);

        System.out.println("=========================================================================================================================================");
        System.out.printf("\t\t\tRanks: A's: %d | B's: %d | C's: %d | D's: %d | F's: %d\n",
                countA, countB, countC, countD, countF);


        input.close();
    }
}
