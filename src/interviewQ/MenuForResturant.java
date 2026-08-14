package interviewQ;

/**
 * 
 * <String manupilation, HashMap>

You have been tasked with parsing menus from a large restaurant group. Each menu is streamed to clients via a provided interface. You must design object(s) that represents a menu and can be instantiated with data from the provided interface. Your design should contain an appropriate class structure to contain the parsed data, as well as a function or set of functions to perform the parsing.																									

Consumers will use your object(s) to access a complete representation of the data sent by the menu stream after it has finished loading. Your objects should provide easy access to the full representation of the menu. It should be possible to reconstruct the menu stream from your object.																									

The menu stream represents a list of menu items. Each line in the stream is a property of a menu item, and each item will be separated by an empty string. The attributes of each item are as follows:																									

Line 0: The ID of the item																									
Line 1: The item type, either CATEGORY, DISH or OPTION																									
Line 2: The name of the item																									
Line 3: The price of the item for DISH and OPTION. Not present for CATEGORY items.																									
Any other line: A list of item IDs that are linked to the current item. OPTIONs do not have any linked items.																									

4	      - ID																								
DISH	  - [CATEGORY, DISH or OPTION]																								
Spaghetti - [name of item]																									
10.95	  - [price of the item for DISH and Option | empty for CATEGORY]																								
2		  - [LIST OF ITEM idS for - CATEGORY, DISH | empty for OPTIONS]																							
3																									
""       - RECORD SEPARATOR 																									
1        - ID																									
CATEGORY - [CATEGORY, DISH or OPTION]																									
Pasta	 - [name of item]																								
4		 - [LIST OF ITEM idS for - CATEGORY, DISH | empty for OPTIONS]																								
5																									
"" 		 - RECORD SEPARATOR 																								
2	     - ID																								
OPTION	 - [CATEGORY, DISH or OPTION]																								
Meatballs- [name of item]																								
1.00	 - [price of the item for DISH and Option]																								
""		 - RECORD SEPARATOR 																							
3																									
OPTION																									
Chicken																									
2.00																									
""																									
5																									
DISH																									
Lasagna																									
12.00																									
""																									
6																									
DISH																									
Caesar Salad																									
9.75																									
3																									
""	
																								
**/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

interface MenuStream {
	/**
	 * @return Next input line or null when the stream is empty.
	 */
	String nextLine();
}

class MenuStreamImpl implements MenuStream {
	private final List<String> lines = new ArrayList<>(Arrays.asList("4", "DISH", "Spaghetti", "10.95", "2", "3", "",
			"1", "CATEGORY", "Pasta", "4", "5", "", "2", "OPTION", "Meatballs", "1.00", "", "3", "OPTION", "Chicken",
			"2.00", "", "5", "DISH", "Lasagna", "12.00", "", "6", "DISH", "Caesar Salad", "9.75", "3", ""));

	private final Iterator<String> it = lines.iterator();

	@Override
	public String nextLine() {
		if (it.hasNext()) {
			return it.next();
		} else {
			return null;
		}
	}
}

class Solution {
	
	/**
	 1.	Provide menu data for consumers	 
	 2. Instantiate data provided in the interface
	 3. Parse data function
	 4. Data structure to hold parsed data
	 5. Provide data to Reconstruct menu stream 
	 		- menu stream - list of menu items
	 		- each line is menu item, each item is separated by empty string
	 
	 I/p MenuStream = 
	 List<String> menuStream = List.of("4", "DISH", "Spaghetti", "10.95", "2", "3", "",
			"1", "CATEGORY", "Pasta", "4", "5", "", "2", "OPTION", "Meatballs", "1.00", "", "3", "OPTION", "Chicken",
			"2.00", "", "5", "DISH", "Lasagna", "12.00", "", "6", "DISH", "Caesar Salad", "9.75", "3", "");
	 
	 o/p Menu =  	
	 CATEGORY : Pasta (id = 1)
			DISH : Spaghetti(id = 4) - $10.95
		   		OPTION : Meatballs (id = 2) - $1.00
		   		OPTION : Chicken (id = 3) - $2.00
		   	DISH : Lasagna(id = 5) - $12.00
	 CATEGORY : ""
		   	DISH : Ceasar Salad(id = 6) - $9.75
				OPTION : Chicken (id = 3) - $2.00
					 
	 Summary :
	 Input is List<String>
	 Output is Menu Object
	 note: output must be parsed back to streams	  
	 
	 */
}
