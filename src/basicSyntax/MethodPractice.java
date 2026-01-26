package basicSyntax;

public class MethodPractice {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		int a = 12;
		int b = 4;
		
		outputNumbers(sumNumbers(a,b));
		outputNumbers(diffNumbers(a,b));
		outputNumbers(proNumbers(a,b));
		outputNumbers(quoNumbers(a,b));

	}
	//足し算
	public static int sumNumbers(int num1, int num2) {
		int sum = num1 + num2;
		
		return sum;
	}
	
	//引き算
	public static int diffNumbers(int num1, int num2) {
		int diff = num1 - num2;
		return diff;
	}
	
	//かけ算
	public static int proNumbers(int num1, int num2) {
		int pro = num1 * num2;
		return pro;
	}
	
	//割り算
	public static int quoNumbers(int num1, int num2) {
		int quo = num1 / num2;
		return quo;
	}
	
	//出力
	public static void outputNumbers(int result) {
		System.out.println("計算結果は"+ result + "です");
	}

}
