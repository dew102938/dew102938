import java.util.Scanner;
import java.util.InputMismatchException;
	
public class Admin {
	private int id;
	private String pw;
	
	private int inputInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("숫자만 입력 가능합니다.");
                scanner.nextLine(); 
            }
        }
    }
	
	public void SetAdmin(Scanner scanner) {
		System.out.println("관리자를 생성합니다.");
		this.id = inputInt(scanner, "새로운 id를 생성하세요(숫자만 생성가능): ");
		System.out.print("새로운 pw를 생성하세요(숫자, 영문_대소문자 생성가능): ");
		this.pw = scanner.next();
		String showpw="";
		for(int i = 0; i < pw.length(); i++)
			showpw += "*";
		System.out.println("새로운 관리자 id: " + id + "\tpw: " + showpw );
		}
		
	public boolean checkAdmin(Scanner scanner) {
		System.out.println("\n관리자 권한이 있어야 하는 메뉴입니다.");
		int checkId = inputInt(scanner, "id: ");
		System.out.print("pw: ");
		String checkPw = scanner.next();
		return (checkId == id && checkPw.equals(pw));
	}
}
