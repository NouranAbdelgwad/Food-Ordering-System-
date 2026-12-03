package interfaces;


public interface PaymentMethod {

    boolean pay(double amount);

    // ---------- Cash ----------
    class CashPayment implements PaymentMethod {

        @Override
        public boolean pay(double amount) {
            return amount > 0;
        }
    }

    // ---------- Card ----------
    class CardPayment implements PaymentMethod {

        private final String cardNumber;

        public CardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        @Override
        public boolean pay(double amount) {
            if (amount <= 0) {
                return false;
            }
            return cardNumber != null && cardNumber.matches("\\d{16}");
        }
    }
}