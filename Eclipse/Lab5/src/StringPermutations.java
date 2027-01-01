class StringPermutations {
	public static int permute(String str, String formed, String[] result, int index) {
		if (str.length() == 0) {
			result[index] = formed;
			index++;
		} else {
			for (int i = 0; i < str.length(); i++) {
				String rem = str.substring(0, i) + str.substring(i + 1);
				index = permute(rem, formed + str.charAt(i), result, index);
			}
		}
		return index;
	}
	public static int fact(int x) {
		if(x<0) return -1;
		int prod=1;
		if(x<=1) return 1;
		while((x-1)!=0) {
			prod*=x--;
		}
		return prod;
	}
	public static void main(String[] args) {
		String input="abc";
		String[] solution=new String[fact(input.length())];
		permute(input,"",solution,0);
		for(String str:solution) {
			System.out.println(str);
		}
	}
}
