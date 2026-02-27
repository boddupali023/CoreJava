package ExceptionHandling;

public class swapofstrings {

	public static void main(String[] args) {
    String s="ABC";
    
    char[] ch = s.toCharArray();
    permute(ch,0,ch.length-1);
    System.out.println(ch);
	}
    static void permute(char[] ch, int l, int r) {
    	if(l == r) {
    		System.out.println(new String(ch));
    		return;
    	}
    	  //System.out.println(ch);
    	 
    for(int i=l;i<=r;i++) {
    	
    	swap(ch,l,i);
    	permute(ch,l+1,r);
    	swap(ch,l,i);
    	 
    }
  
    }
    static void swap(char[] ch, int i, int j) {
    	char temp = ch[i];
    	ch[i] = ch[j];
    	ch[j] = temp;
    	 // System.out.println(ch);
    	}
    
}
