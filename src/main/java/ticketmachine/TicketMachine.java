package ticketmachine;

public class TicketMachine {
	private final int price;
	private int balance;
	private int total;

	public TicketMachine(int ticketCost) {
		if (ticketCost <= 0) {
			throw new IllegalArgumentException("Ticket price must be positive");
		}
		price = ticketCost;
		balance = 0;
		total = 0;
	}

	public int getPrice() {
		return price;
	}

	public int getTotal() {
		return total;
	}

	public int getBalance() {
		return balance;
	}

	/**
	 * Receive an amount of money in cents from a customer.
	 *
	 * @param amount the amount inserted, in cents (positive)
	 * @throws IllegalArgumentException if amount is not positive
	 */
	public void insertMoney(int amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		balance = balance + amount;
	}

	/**
	 * Refunds the balance to customer
	 *
	 * @return the balance
	 */
	public int refund() {
		int amountToRefund = balance;
		balance = 0; // Remise à zéro de la balance (S8)
		System.out.println("Je vous rends : " + amountToRefund + " centimes");
		return amountToRefund;
	}

	/**
	 * Print a ticket. Update the total collected and reduce the balance
	 *
	 * @return vrai si le ticket a été imprimé, faux sinon
	 */
	public boolean printTicket() {
		if (balance < price) { // Vérification du montant (S3)
			return false;
		}
		
		// Simulate the printing of a ticket.
		System.out.println("##################");
		System.out.println("# The BlueJ Line");
		System.out.println("# Ticket");
		System.out.println("# " + price + " cents.");
		System.out.println("##################");
		System.out.println();
		
		total = total + price;     // Mise à jour du total (S6)
		balance = balance - price; // Décrémentation de la balance (S5)
		return true;               // Confirmation d'impression (S4)
	}
}