package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}
	@Test 
	//S3
	void  MoneyInsufficient() {
		machine.insertMoney(PRICE -4);
		assertFalse(machine.printTicket(), "Pas de ticket, montant insufisant");
	}
	@Test 
	//S4
	void MoneySufficient(){
	machine.insertMoney(PRICE);
	assertTrue(machine.printTicket(), "Bon montant, ticket imprimé");
	}

	@Test 
	//S5
	void MoneyDecrement(){
		machine.insertMoney(PRICE + 10);
		machine.printTicket();
		assertEquals(10, machine.getBalance(), "La balance doit être décrémentée du prix du ticket");
	}
	@Test 
	//S6
	void MoneyNotUpdate(){
		machine.insertMoney(PRICE + 10);
		assertEquals(0, machine.getTotal(), "Le total ne doit pas augmenter avant l'impression");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour avec le prix du ticket");
	}
	@Test
	// S7 : refund() rend correctement la monnaie
	void refundReturnsBalance() {
		machine.insertMoney(20);
		machine.insertMoney(15);
		assertEquals(35, machine.refund(), "refund() doit retourner le montant de la balance");
	}

	@Test
	// S8 : refund() remet la balance à zéro
	void refundResetsBalance() {
		machine.insertMoney(50);
		machine.refund();
		assertEquals(0, machine.getBalance(), "La balance doit être remise à 0 après refund()");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void insertNegativeAmountThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(-10);
		}, "Insérer un montant négatif doit lever une IllegalArgumentException");
	}

	@Test
	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void negativePriceThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(-10);
		}, "Créer une machine avec un prix négatif doit lever une IllegalArgumentException");
	}

}
