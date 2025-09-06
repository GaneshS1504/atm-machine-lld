package ATMDesignPattern;

public class ATMMachineContext {
	
	private final ATM atm;
	private ATMState atmState;
	private Card card;
	private final ATMRepository repo;
	
	public ATMMachineContext(String atmId, ATMRepository atmRepo) {
		
		this.repo = atmRepo;
		this.atm = atmRepo.findById(atmId)
					.orElseThrow(() -> new RuntimeException("ATM Not Found"));
		this.atmState = new IdleState(this);
	}
		
	public Card getCard() {
		return card;
	}

	public void setCard(Card card) {
		this.card = card;
	}
	
	public void setAtmState(ATMState atmState) {
		this.atmState = atmState;
	}

	public ATM getAtm() {
		return atm;
	}

	public void insertState(Card card) {
		this.atmState.insertState(card);
	}
	
	public void enterPin(String pin) {
		this.atmState.enterPin(pin);
	}
	
	public void selectOption(String options) {
		this.atmState.selectOption(options);
	}
	
	public void dispenseCash(long amount) {
		this.atmState.dispenseCash(amount);
	}
	
	public void ejectCard() {
		this.atmState.ejectCard();
	}

}
