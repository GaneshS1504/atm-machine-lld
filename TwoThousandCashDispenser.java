package ATMDesignPattern;

public class TwoThousandCashDispenser implements CashDispenser {

	private CashDispenser cashDispenser;

	@Override
	public void setNextDispenser(CashDispenser cashDispenser) {
		this.cashDispenser = cashDispenser;
	}

	@Override
	public boolean canDispense(long amount, ATM atm) {

		long count = atm.getTwoThousandCount();
		long notes = Math.min(amount / 2000, count);
		long remainder = amount - notes * 2000;
		return remainder == 0 || (cashDispenser != null && cashDispenser.canDispense(remainder, atm));
	}

	@Override
	public void dispense(long amount, ATM atm) {

		long count = atm.getTwoThousandCount();
		long notes = Math.min(amount / 2000, count);

		atm.setTwoThousandCount(count - notes);
		long remainder = amount - notes * 2000;

		if (notes > 0) {
			System.out.println("Dispensed " + notes + "x 2000 notes");
		}

		if (remainder > 0 && cashDispenser != null) {
			this.cashDispenser.dispense(remainder, atm);
		}
	}

}
