package ATMDesignPattern;

public interface ATMState {
	
	public void insertState(Card card);
	public void enterPin(String pin);
	public void selectOption(String options);
	public void dispenseCash(long amount);
	public void ejectCard();
	public ATMStatus getStatus();
	
}
