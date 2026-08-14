package interviewDB;

import java.util.List;
import java.util.*;

public class ResourceLogs3 {

	public ResourceLogs3() {
		// TODO Auto-generated constructor stub
	}

	private static Map.Entry<String, Integer> getHigestResource(List<String[]> logs) {
		Map<String, List<Integer>> resourceTimeStampMap = new HashMap<>(); // resource, timestamp
		// 1. collect time per resource
		for (String[] log : logs) {
			int timeStamp = Integer.parseInt(log[0]);
			String resource = log[2];
			resourceTimeStampMap.computeIfAbsent(resource, k -> new ArrayList<>()).add(timeStamp);
		}

		// 2. For each resource, sortTimes and slide the window
		int bestCount = 0;
		String bestResource = "";	
		for (Map.Entry<String, List<Integer>> entry : resourceTimeStampMap.entrySet()) {
			String resource = entry.getKey();
			List<Integer> times = entry.getValue();
			// sort time
			Collections.sort(times);

			// sliding window
			// using sliding window technique calculate the access count within 5 min
			// (300sec). Also keep track of resource.
			int start = 0;
			for (int end = 0; end < times.size(); end++) {
				while (times.get(end) - times.get(start) > 300) {
					start++;
				}
				int windowSize = end - start + 1;

				// keep track of bestCount and bestresource
				if (windowSize > bestCount
						|| (windowSize == bestCount && bestResource.isEmpty() || !bestResource.equals(resource))) {
					bestCount = windowSize;
					bestResource = resource;
				}
			}			
		}

		return new AbstractMap.SimpleEntry(bestResource, bestCount);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String[]> logs = Arrays.asList(new String[] { "58523", "user_1", "resource_1" },
				new String[] { "62314", "user_2", "resource_2" }, new String[] { "54001", "user_1", "resource_3" },
				new String[] { "200", "user_6", "resource_5" }, new String[] { "215", "user_6", "resource_4" },
				new String[] { "54060", "user_2", "resource_3" }, new String[] { "53760", "user_3", "resource_3" },
				new String[] { "58522", "user_22", "resource_1" }, new String[] { "53651", "user_5", "resource_3" },
				new String[] { "2", "user_6", "resource_1" }, new String[] { "100", "user_6", "resource_6" },
				new String[] { "400", "user_7", "resource_2" }, new String[] { "100", "user_8", "resource_6" },
				new String[] { "54359", "user_1", "resource_3" });
		Map.Entry<String, Integer> result = getHigestResource(logs);
		

	}

}

/*
 * Suppose we have an unsorted log file of accesses to web resources. Each log
 * entry consists of an access time, the ID of the user making the access, and
 * the resource ID. The access time is represented as seconds since 00:00:00,
 * and all times are assumed to be in the same day. For example:
 * 
 * logs1 = [ ["58523", "user_1", "resource_1"], ["62314", "user_2",
 * "resource_2"], ["54001", "user_1", "resource_3"], ["200", "user_6",
 * "resource_5"], ["215", "user_6", "resource_4"], ["54060", "user_2",
 * "resource_3"], ["53760", "user_3", "resource_3"], ["58522", "user_22",
 * "resource_1"], ["53651", "user_5", "resource_3"], ["2", "user_6",
 * "resource_1"], ["100", "user_6", "resource_6"], ["400", "user_7",
 * "resource_2"], ["100", "user_8", "resource_6"], ["54359", "user_1",
 * "resource_3"], ]
 * 
 * Write a function that takes the logs and returns the resource with the
 * highest number of accesses in any 5 minute window, together with how many
 * accesses it saw.
 * 
 * Expected Output:
 * 
 * most_requested_resource(logs1) # => ('resource_3', 3)
 * 
 * 53651,53760,54001,54060,54359
 * 
 * 
 */
