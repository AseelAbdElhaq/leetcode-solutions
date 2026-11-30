class Solution {
    public static int addDigits(int num) {
		int sum = SumDig(num);
		if (sum < 10) {
			return sum;
		} else {
			int newSum = SumDig(sum);
			int s = 0;
			if (newSum >= 10) {
				s = SumDig(newSum);
			} else {
				return newSum;
			}
			return s;
		}
	}

	public static int SumDig(int num) {
		int sum = 0;
		if (num == 0 && num < 10) {
			return num;
		} else {
			while (num > 0) {
				sum += num % 10;
				num /= 10;
			}
			return sum;
		}
	}
}