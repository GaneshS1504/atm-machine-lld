package ATMDesignPattern;

public class CashDispenserChainBuilder {
	
	public static CashDispenser buildChain() {
		
		CashDispenser d1 = new TwoThousandCashDispenser();
		CashDispenser d2 = new FiveHundredCashDispenser();
		CashDispenser d3 = new HundredCashDispenser();
		
		d1.setNextDispenser(d2);
		d2.setNextDispenser(d3);
		
		return d1;
	}
}
