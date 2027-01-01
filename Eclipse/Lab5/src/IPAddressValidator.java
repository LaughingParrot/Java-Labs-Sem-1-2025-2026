import java.util.StringTokenizer;

class IPAddressValidator {
	public static void main(String[] args) {
		System.out.println(checkIP("255.100.49.0"));
	}
	public static boolean checkIP(String ip) {
		if((ip==null)||(ip.length()==0))
			return false;
		StringTokenizer st=new StringTokenizer(ip,".");
//		System.out.println(1);
		int totalTokens=st.countTokens();
		if(totalTokens!=4) return false;
//		System.out.println(2);
//		String[] tokenArray=new String[totalTokens];
		while(st.hasMoreTokens()) {
			try {
				String token=st.nextToken();
				int value=Integer.parseInt(token);
				System.out.println(value);
				if((value<0)||(value>255)) return false;
//				System.out.println(3);
			}
			catch(Exception e) {
				System.out.println(e);
				return false;
			}
//			System.out.println(4);
		}
		return true;
	}
}
