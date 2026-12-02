public class Breakfast1(1){
	public static String toUpper(String s) {
		String result = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c >= 'a' && c <= 'z') {
				c = (char) (c - 32);
			}
			result += c;
		}
		return result;
	}
}