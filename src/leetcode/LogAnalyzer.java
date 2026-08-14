package leetcode;

import java.util.*;
import java.util.stream.Collectors;

public class LogAnalyzer {

	public LogAnalyzer() {
		// TODO Auto-generated constructor stub
	}
	
	private static List<String> analyzeLogs(String logs){
		List<String> logList = new ArrayList<>(Arrays.asList(logs.split(", ")));
		HashMap<Integer, int[]> timeDict = new HashMap<>();
		
		TreeMap<Integer, Integer> lifeDict = new TreeMap<>();
		
		for (String log : logList) {
			String[] tokens = log.split(" ");
			int groupId = Integer.parseInt(tokens[0]);
			String action = tokens[1];
			String time = tokens[2];
			
			int hour = Integer.parseInt(time.substring(0, 2));
			int minute = Integer.parseInt(time.substring(3, 5));
			
			int currentTime = hour+60*minute;
			
			if (action.equals("create")) {
				timeDict.put(groupId, new int[]{hour, minute});
			}else {
				//it is delete
				//calculate the time diff
				int creationTime = timeDict.get(groupId)[0]*60 + timeDict.get(groupId)[1];
				int lifeTime = currentTime - creationTime;
				
				lifeDict.put(groupId, lifeDict.getOrDefault(groupId, 0)+lifeTime);
				
				timeDict.remove(groupId);
			}
		}
		
		return findMaxLifeLine(lifeDict);
	}
	
	private static List<String> findMaxLifeLine(TreeMap<Integer, Integer> lifeDict) {
		int maxLife = (int)Collections.max(lifeDict.entrySet(), Map.Entry.comparingByValue()).getValue();
		
		List<String> result = new ArrayList<>();
		for (Object obj : lifeDict.entrySet()) {
			Map.Entry<Integer, Integer> entry = (Map.Entry<Integer, Integer>)obj;
			if (entry.getValue() == maxLife) {
				int hr = entry.getValue()/60;
				int min = entry.getValue()%60;
				
				String timeString = String.format("%02d:02d", hr, min);
				result.add(entry.getKey()+" "+timeString);
			}
		}
		
		result.sort(Comparator.comparing(s->Integer.parseInt(s.split(" ")[0])));
		return result;
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String logs = "1 create 09:00, 2 create 10:00, 1 delete 12:00, 3 create 13:00, 2 delete 15:00, 3 delete 16:00";
        List<String> result = analyzeLogs(logs);
        for (String entry : result) {
            System.out.println("Group " + entry.split(" ")[0] + " lifetime: " + entry.split(" ")[1]);
        }
	}

}
