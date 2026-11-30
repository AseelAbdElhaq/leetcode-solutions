class Solution {
  public  boolean isPalindrome(int x) {
		if (x < 0) {
			return false;
		} else {
			if (RevDig(x) == x)
				return true;
			else
				return false;
		}
	}

	public  int RevDig(int num) {
		int reverse = 0;
		if (num == 0 && num < 10) {
			return num;
		} else {
			while (num != 0) {
				reverse = reverse * 10 + num % 10;
				num = num / 10;
			}
			return reverse;
		}
	}
}