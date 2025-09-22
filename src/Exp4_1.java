
public class Exp4_1 {

	public static void main(String[] args) {
		
		int month = 9;
		
		switch(month) {
		case 3, 4, 5 -> System.out.println("春です");
		
		case 6, 7, 8 -> System.out.println("夏です");
		
		case 9, 10, 11 -> System.out.println("秋です");
		
		case 12, 1, 2 -> System.out.println("冬です");
		
		default -> {System.out.println("無効な入力＆不正な月です。1～12の数字を入力してください");
			System.out.println("入力されたのは「" + month + "」です");
			}
		};
	}

}
