public class PaymentGateway {

    public static void main(String[] args) {

        UserBean user = new UserBean();
        user.setName("Sharvani");
        user.setEmail("sksharvani@gmail.com");

        PaymentBean payment = new PaymentBean();
        payment.setAmount(150000);
        payment.setPaymentMethod("UPI");

        TransactionBean transaction = new TransactionBean();
        transaction.setTransactionId(101);

        NotificationBean notification = new NotificationBean();

        System.out.println("----- Payment Details -----");
        System.out.println("User Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Amount: Rs." + payment.getAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());

        if (payment.getAmount() > 0) {
            transaction.setStatus("Successful");
        } else {
            transaction.setStatus("Failed");
        }

        System.out.println("Transaction ID: " + transaction.getTransactionId());
        System.out.println("Status: " + transaction.getStatus());

        notification.sendNotification("Payment " + transaction.getStatus());
    }
}