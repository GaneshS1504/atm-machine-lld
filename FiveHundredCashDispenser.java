package ATMDesignPattern;

public class FiveHundredCashDispenser implements CashDispenser {

	private CashDispenser cashDispenser;

	@Override
	public void setNextDispenser(CashDispenser cashDispenser) {
		this.cashDispenser = cashDispenser;
	}

	@Override
	public boolean canDispense(long amount, ATM atm) {

		long count = atm.getHundredCount();
		long notes = Math.min(amount / 500, count);

		long reminder = amount - notes * 500;
		return reminder == 0 || (cashDispenser != null && cashDispenser.canDispense(reminder, atm));
	}

	@Override
	public void dispense(long amount, ATM atm) {

		long count = atm.getFiveHundredCount();
		long notes = Math.min(amount / 500, count);

		atm.setFiveHundredCount(count - notes);
		long remainder = amount - notes * 500;

		if (notes > 0) {
			System.out.println("Dispensed " + notes + "x 500 notes");
		}

		if (remainder > 0 && cashDispenser != null) {
			this.cashDispenser.dispense(remainder, atm);
		}

	}

}
