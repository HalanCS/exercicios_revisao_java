package bloco2;

import java.math.BigDecimal;

public class Teste {
	public static void main(String args[]) {
		try {
			exercicio8_BankAccount myAccount = new exercicio8_BankAccount();
			
			myAccount.setBalance(new BigDecimal("1500.50"));
			
			myAccount.withDraw(new BigDecimal("2000.00"));
			
		} catch (exercicio8_InsufficientBalanceException e){
			System.out.println(e.getMessage());
		}
	}
}