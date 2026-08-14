package interviewDB;

import java.util.List;
import java.util.*;

public class ResourceLogs2 {

	public ResourceLogs2() {
		// TODO Auto-generated constructor stub
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String[]> logs = Arrays.asList(
							new String[]{"58523", "user_1", "resource_1"},
							new String[]{"62314", "user_2", "resource_2"},
							new String[]{"54001", "user_1", "resource_3"},
							new String[]{"200",   "user_6", "resource_5"},
				            new String[]{"215",   "user_6", "resource_4"},
				            new String[]{"54060", "user_2", "resource_3"},
				            new String[]{"53760", "user_3", "resource_3"},
				            new String[]{"58522", "user_22","resource_1"},
				            new String[]{"53651", "user_5", "resource_3"},
				            new String[]{"2",     "user_6", "resource_1"},
				            new String[]{"100",   "user_6", "resource_6"},
				            new String[]{"400",   "user_7", "resource_2"},
				            new String[]{"100",   "user_8", "resource_6"},
				            new String[]{"54359", "user_1", "resource_3"}
				);
	}
}


/*
Suppose we have an unsorted log file of accesses to web resources. Each log entry consists of an access time, the ID of the user making the access, and the resource ID. The access time is represented as seconds since 00:00:00, and all times are assumed to be in the same day. For example:

logs1 = [
		["58523", "user_1", "resource_1"],
		["62314", "user_2", "resource_2"],
		["54001", "user_1", "resource_3"],
		["200", "user_6", "resource_5"],
		["215", "user_6", "resource_4"],
		["54060", "user_2", "resource_3"],
		["53760", "user_3", "resource_3"],
		["58522", "user_22", "resource_1"],
		["53651", "user_5", "resource_3"],
		["2", "user_6", "resource_1"],
		["100", "user_6", "resource_6"],
		["400", "user_7", "resource_2"],
		["100", "user_8", "resource_6"],
		["54359", "user_1", "resource_3"],
]

Write a function that takes the logs and returns each users min and max access timestamp Example Output:

user_3:[53760,53760]
user_2:[54060,62314]
user_1:[54001,58523]
user_7:[400,400]
user_6:[2,215]
user_5:[53651,53651]
user_4:[58522,58522]
user_8:[100,100]
  
*/



