package Com.Gla.Level2.AccessModifiers;

public class Runners {
    public static void main(String[] args) {
        System.out.println("*******************************POST GRADUATE**************************************************************");
        PostGraduate s = new PostGraduate();
        s.rollNumber = 27;
        s.name = "Jaya";
        s.setCGPA(8.5);
        s.display();
        System.out.println("******************************EBOOK***********************************************************************");
        Ebook b = new Ebook();
        b.ISBN = "12345";
        b.title = "The KING Of Rings";
        b.setAuthor("Janvi");
        b.display();
        System.out.println("******************************SAVING ACCOUNT***********************************************************************");
        SavingAccount s1 = new SavingAccount();
        s1.accountNumber = 1001;
        s1.accountHolder = "Gargi Dixit";
        s1.setBalance(5000);
        s1.display();
        System.out.println("******************************Manager***********************************************************************");
        Manger m = new Manger();
        m.employeeID = 501;
        m.department = "IT";
        m.setSalary(60000);
        m.display();

    }
}

