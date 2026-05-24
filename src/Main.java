
public class Main {

	public static void main(String[] args) {
		
		  PayrollSystem payrollSystem = new PayrollSystem();
		  
		  FullTimeEmployee emp1 = new FullTimeEmployee("Vikas",101,45000);
		  
		  PartTimeEmployee emp2 = new PartTimeEmployee("Raj",102,8,500);
		  
		  payrollSystem.addEmployee(emp1);
		  payrollSystem.addEmployee(emp2);
		  
		  payrollSystem.display();
		  

	}

}
