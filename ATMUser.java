package ATMDesignPattern;

public class ATMUser {

	public static void main(String[] args) {
		
		Card card = new Card("card1234", "ganesh", "1504", 
				new Account(1234, 50000)
				);
		
		ATM atm1 = new ATM(1, "operational", 5500, 2, 5, 2);
		ATM atm2 = new ATM(2, "operational", 8000, 3, 10, 2);
		
		ATMRepository atmRepo = new ATMRepository();
		atmRepo.saveMachine("bank1", atm1);
		atmRepo.saveMachine("bank2", atm2);
		
		ATMMachineContext context = new ATMMachineContext("bank1", atmRepo);
		context.insertState(card);
		context.enterPin("1504");
		context.selectOption("WITHDRAW");
		context.dispenseCash(1410);
		context.ejectCard();
	}

}
