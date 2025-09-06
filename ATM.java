package ATMDesignPattern;

public class ATM {

	private int id;
	private String state;
	private long totalAmount;
	private long TwoThousandCount;
	private long HundredCount;
	private long FiveHundredCount;

	public ATM(int id, String state, long totalAmount, long twoThousandCount, long hundredCount,
			long fiveHundredCount) {
		super();
		this.id = id;
		this.state = state;
		this.totalAmount = totalAmount;
		TwoThousandCount = twoThousandCount;
		HundredCount = hundredCount;
		FiveHundredCount = fiveHundredCount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public long getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(long totalAmount) {
		this.totalAmount = totalAmount;
	}

	public long getTwoThousandCount() {
		return TwoThousandCount;
	}

	public void setTwoThousandCount(long twoThousandCount) {
		TwoThousandCount = twoThousandCount;
	}

	public long getHundredCount() {
		return HundredCount;
	}

	public void setHundredCount(long hundredCount) {
		HundredCount = hundredCount;
	}

	public long getFiveHundredCount() {
		return FiveHundredCount;
	}

	public void setFiveHundredCount(long fiveHundredCount) {
		FiveHundredCount = fiveHundredCount;
	}

}
