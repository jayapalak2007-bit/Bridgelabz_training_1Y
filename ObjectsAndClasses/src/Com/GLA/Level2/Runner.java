package Com.GLA.Level2;

public class Runner {
        public static void main(String[] args) {
            Student s1 = new Student("Rahul", 101, 85);
            s1.displayDetails();


            BankAccount acc = new BankAccount("Amit", 12345, 5000);

            acc.deposit(2000);
            acc.withdraw(1000);
            acc.displayBalance();

                    MovieTicket t = new MovieTicket("Avengers", 0, 300);
                    t.bookTicket(12);
                    t.displayTicket();


                    CartItem item = new CartItem("Shoes", 1500, 1);

                    item.addItem(2);
                    item.removeItem(1);
                    item.displayTotalCost();
                }
            }





