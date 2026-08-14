package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimilarTitles {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] titles = {"duel", "dule", "speed", "spede", "deul", "cars"};
		
		List<List<String>> groupedTitles = getGroupTitles(titles);
		String queryStr = "duel";
		for (List<String> list : groupedTitles) {
			if (list.contains(queryStr))
				System.out.print(list);
		}		
		
	}

	private static List<List<String>> getGroupTitles(String[] titles) {
		
		if (titles.length == 0) return new ArrayList<List<String>>();
		Map<String, List<String>> res = new HashMap<String, List<String>>();
		
		//construct special key
		int[] count = new int[26];
		for (String str : titles) {
			Arrays.fill(count, 0);
			for (char c: str.toCharArray()) {
				count[c-'a']++;
			}
			//construct the key with # inbetween 
			StringBuilder delimiter = new StringBuilder("");
			for (int i=0; i<26; i++) {
				delimiter.append("#");
				delimiter.append(count[i]);
			}			
			
			String key = delimiter.toString();			
			if (!res.containsKey(key)) {
				res.put(key, new ArrayList<String>());
			}
			res.get(key).add(str);
		}
		return new ArrayList<List<String>>(res.values());
	}

}
