package interfaces;

@FunctionalInterface
public interface TransactionAction {
    void execute() throws Exception;
}
