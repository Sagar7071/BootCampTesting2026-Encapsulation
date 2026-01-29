package Encapsulation_;

public class bankAccount {
    private double balance;
    public void setBalance(double amount) {
    	if(amount>0) {
    		balance = amount;
    	}
    	
    }
    public double getBalance() {
    	
    	return balance;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   bankAccount acc = new bankAccount();
   acc.setBalance(1000);
   System.out.println(acc.getBalance());
	}

}
