package ATMDesignPattern;

public class CardInsertedState implements ATMState {
	
	private final ATMMachineContext context;
	
	public CardInsertedState(ATMMachineContext context) {
		super();
		this.context = context;
	}

	@Override
	public void insertState(Card card) {
		System.out.println("Card Already Inserted.");
	}

	@Override
	public void enterPin(String pin) {
		if(context.getCard().getPin().equals(pin)) {
			System.out.println("PIN Correect. Authenticated");
			context.setAtmState(new AuthenticatedState(context));
		}else {
			
		}
			
	}

	@Override
	public void selectOption(String options) {
		System.out.println("Please enter the pin first");
	}

	@Override
	public void dispenseCash(long amount) {
		System.out.println("Please enter the pin first");
	}

	@Override
	public void ejectCard() {
		System.out.println("Removing the card");
		context.setAtmState(new IdleState(context));
	}

	@Override
	public ATMStatus getStatus() {
		return ATMStatus.CARD_INSERTED;
	}

}
