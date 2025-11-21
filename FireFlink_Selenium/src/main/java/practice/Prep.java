package practice;

import java.util.HashMap;
import java.util.Map;

public class Prep {
	public static void main(String[] args) {
		String name = "lm;dlmg;lmbd;lgm;lbmd;mbdflkbm";
		Map<Character,Integer> map=new HashMap<>();
		for(int i=0;i<name.length();i++) {
			 if (map.containsKey(name.charAt(i))) {
				map.put(name.charAt(i), map.get(name.charAt(i))+1);
			}else {
				map.put(name.charAt(i),1);
			}
			
		}
		System.out.println(map);
	}
}
