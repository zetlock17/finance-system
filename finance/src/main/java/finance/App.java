package finance;

import finance.service.WalletService;
import finance.service.WalletServiceImpl;
import finance.storage.InMemoryStorage;
import finance.storage.Storage;
import finance.ui.ConsoleUI;

/**
 * Personal Finance Manager Application
 */
public class App 
{
    public static void main( String[] args )
    {
        Storage storage = new InMemoryStorage();
        WalletService walletService = new WalletServiceImpl(storage);
        ConsoleUI ui = new ConsoleUI(walletService);
        ui.start();
    }
}
