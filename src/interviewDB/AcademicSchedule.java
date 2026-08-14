package interviewDB;

import java.util.List;
import java.util.*;


public class AcademicSchedule {

	public AcademicSchedule() {
		// TODO Auto-generated constructor stub
	}
	
	private static Map<String, List<String>> findPairs(List<String[]> enrollments){
		Map<String, List<String>> result = new HashMap<>();
		
		//build student, course map
		Map<String, Set<String>> studentCourseMap = new HashMap<>();
		for (String[] enrollment : enrollments) {
			String studentId = enrollment[0];
			String course = enrollment[1];	
			
//			System.out.println(course);
			studentCourseMap.computeIfAbsent(studentId, s->new HashSet<>()).add(course);
		}
		
		//Iterate the student pairs to collect the result
		List<String> students = new ArrayList<>(studentCourseMap.keySet());
		for (int i=0; i<students.size(); i++) {
			for(int j=i+1; j<students.size(); j++) {
				String s1 = students.get(i);
				String s2 = students.get(j);
				
				Set<String> course1 = studentCourseMap.get(s1);
				Set<String> course2 = studentCourseMap.get(s2);
				
//				System.out.println(course1 + " -> "+course2);
				
				//computeIntersection - common courses between the two students
				Set<String> sharedCourse = new HashSet<>(course1);
				sharedCourse.retainAll(course2); // retainAll computes the intersection of two collections, keeping only the common elements in the calling collection and removing all others
				
				String studentPair = s1.compareTo(s2)<0 ? s1+","+s2 : s2+","+s1;
				result.put(studentPair, new ArrayList<>(sharedCourse));
			}					
		}
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String[]> enrollments1 = Arrays.asList(
											new String[]{"58", "Linear Algebra"},
											new String[]{"94", "Art History"},
											new String[]{"94", "Operating Systems"},
											new String[]{"17", "Software Design"},
											new String[]{"58", "Mechanics"},
											new String[]{"58", "Economics"},
											new String[]{"17", "Linear Algebra"},
											new String[]{"17", "Political Science"},
											new String[]{"94", "Economics"},
											new String[]{"25", "Economics"},
											new String[]{"58", "Software Design"}
											);
		
//		<StudentId, Course>
//		58 - Linear Algebra, Mechanics, Economics, Software Design
//		94 - Art History, Operating Systems, Economics
//		17 - Software Design,Linear Algebra, Political Science
//		25 - Economics
		
		Map<String, List<String>> result = AcademicSchedule.findPairs(enrollments1);
		for (Map.Entry<String, List<String>> entry : result.entrySet()) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		
	}
	

}
