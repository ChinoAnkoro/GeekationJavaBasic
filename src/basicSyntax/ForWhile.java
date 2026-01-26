package basicSyntax;

public class ForWhile {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		
		//1問目
		int num = 1;
		while(num <= 100) {
			if(num % 3 == 0 && num % 5 == 0) {
				System.out.println("FizzBuzz");
			} else if(num % 5 == 0) {
				System.out.println("Buzz");
			} else if(num % 3 == 0){
				System.out.println("Fizz");
			}
			System.out.println(num);
			num++;
		}
		
		//2問目
		String langs[] = {"Ruby", "Golang", "Java", "Python", "Typescript", "HTML", "Javascript"};
		
		for(String lang: langs) {
			if(lang.equals("Java")) {
				System.out.println("現在学習中の言語はJavaです。");
				continue;
				
			}else if(lang.equals("HTML")) {
				System.out.println("HTMLはプログラミング言語ではありません。");
				break;
			}
			
			System.out.println(lang);
		}
	}

}
