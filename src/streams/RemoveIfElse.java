package streams;

import java.util.Optional;

public class RemoveIfElse {
	
	public int getStatus(int id) {
	    Employee emp = getEmployeeById(id);
	    if (emp == null) {
	        return 1;
	    } else {
	        return emp.getStatus();
	    }
	}
	
	public int improvedGetStatus(int id) {
	    Employee emp = getEmployeeById(id);
	    return Optional.ofNullable(emp).map(Employee::getStatus).orElse(0);
	}
	
	private Employee getEmployeeById(int id) {
		if (id > 0)
			return new Employee(id);
		return null;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	private class Employee{
		int employeeId;
		int status;
		
		public Employee(int employeeId) {
			this.employeeId = employeeId;
		}
		
		private int getEmployeeId(int id) {
			return employeeId;
		}
		
		private int getStatus() {
			return status;
		}
	}

}
