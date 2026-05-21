//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                BankAccount user1=new BankAccount("Khushi");

                try{
                    user1.deposit(15000);

                }catch(InvalidBalanceException e){
                    System.out.println(e.getMessage());
                }
                try{
                    user1.withdraw(1000);

                }catch(InvalidBalanceException e){
                    System.out.println(e.getMessage());
                }
                user1.display();
            }
        }
