
public class Member {
	String userId;
	String userPassword;
	private Receipt receipt;
	
	public Member(String userId, String userPassword) {
		this.userId = userId;
		this.userPassword = userPassword;
		this.receipt = new Receipt();
	}
	
	public String getId() {
        return userId;
    }

    public boolean checkPassword(String inputPw) {
        return this.userPassword.equals(inputPw);
    }

    
    public Receipt getReceipt() {
        return receipt;
    }
}

