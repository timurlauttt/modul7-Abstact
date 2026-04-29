public class Main {
	public static void main(String[] args) {

        // Employee e = new Employee("John", "Smith", "111-11-1111");

		// SalariedEmployee se = new SalariedEmployee("John", "Smith", "111-11-1111", 800.00);

		// System.out.println(se.toString());
		// System.out.printf("earnings: $%,.2f\n\n", se.earnings());
        // se.setSocialSecurityNumber("10");

        // Payable p = new Payable();

		Invoice invoice = new Invoice("01234", "seat", 2, 375.00);

		System.out.println(invoice.toString());
		System.out.printf("payment due: $%,.2f\n\n", invoice.getPaymentAmount());

		Payable payable = invoice; // interface reference
		System.out.printf("Payable reference payment: $%,.2f\n", payable.getPaymentAmount());
	}
}
