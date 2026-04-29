public class Invoice implements Payable {
    
    private String partNumber;
    private String partDescription;
    private int quantity;
    private double pricePerItem;

    // four-argument constructor
    public Invoice(String part, String description, int count,
            double price) {
        partNumber = part;
        partDescription = description;
        setQuantity(count); // validate and store quantity
        setPricePerItem(price); // validate and store price per item
    } // end four-argument Invoice constructor
      // set part number

    public void setPartNumber(String part) {
        partNumber = part;
    } // end Method setPartNumber
      // get part number

    public String getPartNumber() {
        return partNumber;
    } // end Method getPartNumber
      // set description

    public void setPartDescription(String description) {
        partDescription = description;
    } // end Method setPartDescription
      // get description

    public String getPartDescription() {
        return partDescription;
    } // end Method getPartDescription
      // set quantity

    public void setQuantity(int count) {
        quantity = (count < 0) ? 0 : count; // quantity cannot be negative
    } // end Method setQuantity
      // get quantity

    public int getQuantity() {
        return quantity;
    } // end Method getQuantity
      // set price per item

    public void setPricePerItem(double price) {
        pricePerItem = (price < 0.0) ? 0.0 : price; // validate price
    } // end Method setPricePerItem
      // get price per item

    public double getPricePerItem() {
        return pricePerItem;
    } // end Method getPricePerItem
      // return String representation of Invoice Object

    public String toString() {
        return String.format("%s: \n%s: %s (%s) \n%s: %d \n%s: $%,.2f", "invoice", "part number", getPartNumber(),
                getPartDescription(),
                "quantity", getQuantity(), "price per item", getPricePerItem());
    }

    public double getPaymentAmount() {
        return getQuantity() * getPricePerItem(); // calculate total cost
    }
}
