package basicSyntax;

public class ComparisonLogicalOperators {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		//1問目
		int a = 5;
		int b = 4;
		
		boolean isGreaterA = (a > b);
		
		System.out.println(isGreaterA);
		
		//2問目
		String sunny = "晴れ";
		String warm = "暖かい";
		
		boolean isSunny = (sunny == "晴れ");
		boolean isWarm = (warm == "暖かい");
		
		boolean result = (isSunny && isWarm);
		System.out.println(result);
		
		//3問目
		int x = 3;
		int y = 4;
		
		boolean isSum = (x >= 0 && y % 2 == 0);
		
		System.out.println(isSum);
		
		//4問目
		boolean hasPermission = false;
		boolean hasPermissionFalse = (hasPermission == false);
		
		System.out.println(hasPermissionFalse);
	}

}
