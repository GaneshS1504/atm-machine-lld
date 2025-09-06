package ATMDesignPattern;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ATMRepository {
	
	private Map<String,ATM> db = new HashMap<String, ATM>();
	
	public void saveMachine(String id, ATM machine) {
		this.db.put(id, machine);
	}
	
	public Optional<ATM> findById(String id) {
		return Optional.ofNullable(db.get(id));
	}
	
	
}
