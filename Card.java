package ATMDesignPattern;

public class Card {
	
	private String cardId;
	private String cardHolderName;
	private String pin;
	private Account account;
	
	public Card(String cardId, String cardHolderName, String pin, Account account) {
		super();
		this.cardId = cardId;
		this.cardHolderName = cardHolderName;
		this.pin = pin;
		this.account = account;
	}

	public String getCardId() {
		return cardId;
	}

	public void setCardId(String cardId) {
		this.cardId = cardId;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}
		
}
