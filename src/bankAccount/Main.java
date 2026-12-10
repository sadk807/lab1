package bankAccount;

public class Main {
    static void main(){
        Terminal terminal = new Terminal();
        CustomerAccount account = new CustomerAccount();
        account.login= "ABC123";
        account.password = "03122026";
        account.receiver="Nico";
        if (terminal.login(account)){
            terminal.Menu(account);
        }

    }
}
