package ATMDesignPattern;

public interface CashDispenser {

	public void setNextDispenser(CashDispenser cashDispenser);

	public boolean canDispense(long amount, ATM atm);

	public void dispense(long amount, ATM atm);
}
