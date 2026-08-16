package bloco2;

import java.math.BigDecimal;

public class exercicio8_BankAccount {
	private String accountNumber;
	private String agency;
	private String accountHolder;
	private BigDecimal balance;
	private Boolean isActive;
	private String password;
	
	public exercicio8_BankAccount() {
		
	}
	/**
	 * 
	 * @param amount
	 * @throws exercicio8_InsufficientBalanceException
	 */
	public void withDraw(BigDecimal amount) throws exercicio8_InsufficientBalanceException {
		if (amount.compareTo(balance) > 0) {
			throw new exercicio8_InsufficientBalanceException("Insufficient Balance!");
		}
		this.balance = this.balance.subtract(amount);
	}
	
	/**
	 * 
	 * @return A BigDecimal representing the balance value
	 */
	public BigDecimal getBalance() {
		return balance;
	}
	
	/**
	 * 
	 * @param balance
	 */
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
}
