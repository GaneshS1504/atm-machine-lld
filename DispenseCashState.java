package ATMDesignPattern;

public class DispenseCashState implements ATMState {

	private final ATMMachineContext context;
	private final CashDispenser chain = CashDispenserChainBuilder.buildChain();

	public DispenseCashState(ATMMachineContext context) {
		super();
		this.context = context;
	}

	@Override
	public void insertState(Card card) {
		System.out.println("Invalid Operation");
	}

	@Override
	public void enterPin(String pin) {
		System.out.println("Invalid Operation");
	}

	@Override
	public void selectOption(String options) {
		System.out.println("Invalid Operation");
	}

	@Override
	public void dispenseCash(long amount) {
		double acctBalance = context.getCard().getAccount().getBalance();
		long atmBalance = context.getAtm().getTotalAmount();
		
		if(amount > atmBalance) {
			System.out.println("ATM has Insufficient Cash. Can't dispense "+amount);
			ejectCard();
			return;
		}
		
		if(amount > acctBalance) {
			System.out.println("Insufficient Balance.");
			ejectCard();
			return;
		}
		
		if(chain.canDispense(amount, context.getAtm())) {
			chain.dispense(amount, context.getAtm());
			
			context.getAtm().setTotalAmount(atmBalance-amount);
			context.getCard().getAccount().setBalance(atmBalance-amount);
			
			ejectCard();
			System.out.println("Cash Dispensed: "+amount);
			
		}else {
			System.out.println("Cannot dispense requested amount with available denominations");
			ejectCard();
		}
		
	}

	@Override
	public void ejectCard() {
		context.setCard(null);
		System.out.println("Removing the Card");
		context.setAtmState(new IdleState(context));
	}

	@Override
	public ATMStatus getStatus() {
		return ATMStatus.DISPENSE_CASH;
	}

}
