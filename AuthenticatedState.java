package ATMDesignPattern;

public class AuthenticatedState implements ATMState {

	private final ATMMachineContext context;
	
	public AuthenticatedState(ATMMachineContext context) {
		super();
		this.context = context;
	}

	@Override
	public void insertState(Card card) {
		System.out.println("Can't Insert Card.");
	}

	@Override
	public void enterPin(String pin) {
		System.out.println("Operation not allowed");
	}

	@Override
	public void selectOption(String options) {
		System.out.println("Option Selected: withdrawl");
		context.setAtmState(new DispenseCashState(context));
	}

	@Override
	public void dispenseCash(long amount) {
		System.out.println("Invalid operation");
	}

	@Override
	public void ejectCard() {
		System.out.println("removing the card");
		context.setAtmState(new IdleState(context));
	}

	@Override
	public ATMStatus getStatus() {
		return ATMStatus.AUTHENTICATED;
	}

}
