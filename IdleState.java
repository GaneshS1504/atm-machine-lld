package ATMDesignPattern;

public class IdleState implements ATMState {

	private final ATMMachineContext context;

	public IdleState(ATMMachineContext context) {
		super();
		this.context = context;
	}

	@Override
	public void insertState(Card card) {
		context.setCard(card);
		System.out.println("Card Inserted.");
		context.setAtmState(new CardInsertedState(context));
	}

	@Override
	public void enterPin(String pin) {
		System.out.println("Insert the Card fIRST");
	}

	@Override
	public void selectOption(String options) {
		System.out.println("Insert the Card fIRST");
	}

	@Override
	public void dispenseCash(long amount) {
		System.out.println("Insert the Card fIRST");
	}

	@Override
	public void ejectCard() {
		System.out.println("Please collec the card");
	}

	@Override
	public ATMStatus getStatus() {
		return ATMStatus.IDLE;
	}

}
