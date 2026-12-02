class Solution {
    public String longestCommonPrefix(String[] strs) {
        	String longestPrefix = "";
		
		for(int i=0;i<strs.length;i++) {
			String s = "";
			
			for(char ch : strs[i].toCharArray()) {
				s = s + ch;
				boolean isStarts = true;
				for(int j = 0;j<strs.length;j++) {
					
					if(!strs[j].startsWith(s)) {
						isStarts = false;
						break;
					}
				}
				
				if(isStarts  && longestPrefix.length()<s.length()) {
					longestPrefix = s;
				}
				
			}
			
		}
		
		return longestPrefix;
    }
}