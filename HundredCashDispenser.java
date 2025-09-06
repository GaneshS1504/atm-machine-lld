package ATMDesignPattern;

public class HundredCashDispenser implements CashDispenser {

	private CashDispenser cashDispenser;

	@Override
	public void setNextDispenser(CashDispenser cashDispenser) {
		this.cashDispenser = cashDispenser;
	}

	@Override
	public boolean canDispense(long amount, ATM atm) {

		long count = atm.getHundredCount();
		long notes = Math.min(amount / 100, count);

		long reminder = amount - notes * 100;
		return reminder == 0;
	}

	@Override
	public void dispense(long amount, ATM atm) {

		long count = atm.getHundredCount();
		long notes = Math.min(amount / 100, count);

		atm.setHundredCount(count - notes);
		long remainder = amount - notes * 100;

		if(notes > 0)
			System.out.println("Dispensed " + notes + "x 100 notes");

		if (remainder > 0 && cashDispenser != null) {
			this.cashDispenser.dispense(remainder, atm);
		}
	}

}
