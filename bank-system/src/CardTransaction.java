public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This is not a card account.");
        }

        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("The card is blocked.");
        }
        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive.");
        }

        card.setBalance(card.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This is not a card account.");
        }

        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("The card is blocked.");
        }
        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive.");
        }
        if (card.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on the card.");
        }

        card.setBalance(card.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(fromAccount instanceof CardAccount) || !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be card accounts.");
        }

        CardAccount fromCard = (CardAccount) fromAccount;
        CardAccount toCard = (CardAccount) toAccount;

        if (fromCard.getCardStatus() == CardStatus.BLOCKED
                || toCard.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("A blocked card cannot participate in a transfer.");
        }
        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive.");
        }
        if (fromCard.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough money on the source card.");
        }

        fromCard.setBalance(fromCard.getBalance() - amount);
        toCard.setBalance(toCard.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("This is not a card account.");
        }

        return account.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
