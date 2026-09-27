public class SalaryCheck {

    public static void main(String[] args) {

        String data = "Salary: XYZ";

        try {
            // Extract data after "Salary: "
            String salary = data.substring(8);

            // Convert String to integer
            int amount = Integer.parseInt(salary);

            System.out.println("Salary = " + amount);
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Salary must be a number.");
        }
    }
}