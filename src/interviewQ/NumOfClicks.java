package interviewQ;

import java.util.HashMap;

public class NumOfClicks {
	
	public NumOfClicks() {	}
			// TODO Auto-generated constructor stu
			/*
			 You are in charge of a display advertising program. Your ads are displayed on websites all over the internet. You have some CSV input data that counts how many times that users have clicked on an ad on each individual domain. Every line consists of a click count and a domain name, like this:
			counts = 
			  [ "900,google.com",
			    "60,mail.yahoo.com",
			    "10,mobile.sports.yahoo.com",
			    "40,sports.yahoo.com",
			    "300,yahoo.com",
			    "10,stackoverflow.com",
			    "20,overflow.com",
			    "5,com.com",
			    "2,en.wikipedia.org",
			    "1,m.wikipedia.org",
			    "1,mobile.sports",
			    "1,google.co.uk"]

			Write a function that takes this input as a parameter and returns a data structure containing the number of clicks that were recorded on each domain AND each subdomain under it. For example, a click on "mail.yahoo.com" counts toward the totals for "mail.yahoo.com", "yahoo.com", and "com". (Subdomains are added to the left of their parent domain. So "mail" and "mail.yahoo" are not valid domains. Note that "mobile.sports" appears as a separate domain near the bottom of the input.)

			Sample output (in any order/format):

			calculateClicksByDomain(counts) =>
			com:                     1345
			google.com:              900
			stackoverflow.com:       10
			overflow.com:            20
			yahoo.com:               410
			mail.yahoo.com:          60
			mobile.sports.yahoo.com: 10
			sports.yahoo.com:        50
			com.com:                 5
			org:                     3
			wikipedia.org:           3
			en.wikipedia.org:        2
			m.wikipedia.org:         1
			mobile.sports:           1
			sports:                  1
			uk:                      1
			co.uk:                   1
			google.co.uk:            1

			n: number of domains in the input
			(individual domains and subdomains have a constant upper length)

			 */
	
		private static HashMap<String, Integer> process(String[] counts) {
			HashMap<String, Integer> domainCountMap = new HashMap<>();
			for (String str : counts) {
				if (str == null || str.isEmpty()) continue;
				
				String[] tokens = str.split(",");
				if (tokens.length != 2) continue;
				
				if (tokens[0].isEmpty() || tokens[1].isEmpty()) continue;				
				
				int clicks = Integer.parseInt(tokens[0].trim());
				String domainsToken =  tokens[1].trim();
				
				String[] parts = domainsToken.split("\\.");	// in java split(".") means any, hence need to escape with "\\."			
				if (parts.length == 0) continue;				
				
				StringBuilder suffix = new StringBuilder();
				for (int i=parts.length-1; i>=0; i--) {
					
					if (suffix.length()==0) 
						suffix.append(parts[i]);
					else 
						suffix.insert(0,parts[i] + ".");					
					
					String fullDomain = suffix.toString();
					
					domainCountMap.put(fullDomain, domainCountMap.getOrDefault(fullDomain, 0) + clicks);
				}
			}
			return domainCountMap;
		}
		
		private static void printSortedByClick(HashMap<String, Integer> map) {
			map.entrySet().stream().sorted((a, b)->b.getValue()-a.getValue()).forEach(e -> System.out.printf("%-30s %d%n", e.getKey() + ":", e.getValue())
			        );
		}
		
		public static void main(String args[]) {
			String[] counts = new String[]{
					"900,google.com",
		            "60,mail.yahoo.com",
		            "10,mobile.sports.yahoo.com",
		            "40,sports.yahoo.com",
		            "300,yahoo.com",
		            "10,stackoverflow.com",
		            "20,overflow.com",
		            "5,com.com",
		            "2,en.wikipedia.org",
		            "1,m.wikipedia.org",
		            "1,mobile.sports",
		            "1,google.co.uk"	
			};
			
			printSortedByClick(process(counts));
		}
}
