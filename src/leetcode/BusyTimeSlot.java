package leetcode;

import java.util.*;

/**
 * Amazon interview problem
 * 
 * Given the schedule (busy time-slots) of N employees (5 in this case):

A : 9-10, 11-12, 3-4
B : 9-11, 2-4
C : 1-4
D : 9-1, 2-4
E : 9-4

Assume that there is a DB that contains the schedule of all employees
However, you need to define how you would like the calendar schedule to be returned to your implementation

The below APIs are to convey intent. You are free and encouraged to adapt them as you deem suitable

Write a routine for,
1) given a list of employees, find a timeslot when all of them are available
So, for example, if you were given the list, A, B and C, then you would return, for this example, 12-1 which is the time slot when all 3 are free
So, populate the routine,
timeSlots[] getAvailableTimeslot(employees_of_interest[])

2) given a list of employees, find all timeslots when most of them are available
So if you were given the list, A,B,C,D, then you would return, for this example, ABC:12-1, ABD:1-2
So, populate the routine,
List(<timeSlots, employees>) getMostAvailableTimeslot(employees_of_interest[])
 */

public class BusyTimeSlot {
	
	public class Employee{
		
		String emp;
		int[][] busyTime;
		
		Employee(String emp, int[][] busyTime){
			this.emp = emp;
			this.busyTime = busyTime;
		}
	}
	

	public BusyTimeSlot() {		
	}
	
	private List<Integer> getAvailableTimeslot(List<Employee> employees){
		int len = employees.size();
//		PriorityQueue<Employee> timeslots = new PriorityQueue<>(Comparator.comparingInt(Employee::busyTime[0]));
		
		
		return new ArrayList<>();
	}
	
	private List getMostAvailableTimeslot(List<Employee> employees){
		for (Employee e : employees) {
			
		}
		
		return new ArrayList<>();
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[][] a = {{9, 10}, {11, 12}, {3, 4}};
//		int[][] b = {{9, 11}, {2, 4}};
//		int[][] c = {{1, 4}};
//		int[][] d = {{9, 1}, {2, 4}};
//		int[][] e = {{9, 4}};
		
		//to do: fix the input to correct time notations
		int[][] a = {{9, 10}, {11, 12}, {15, 16}};
		int[][] b = {{9, 11}, {14, 16}};
		int[][] c = {{13, 16}};
		int[][] d = {{9, 13}, {14, 16}};
		int[][] e = {{9, 16}};
		
		
		
		
	}

}
