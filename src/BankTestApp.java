 class TestApp{
    public static void main(String[]args){
        BankIntf acc=new BankAccountImp1();
        acc.deposit(5000);
        acc.withdraw(600);
        System.out.println("Balance" +acc.getBalance());
    }
}



//class TestApp{

//    public static void main(String[]args){
//        BankIntf acc=new BankAccountImp1();
//        acc.deposit(5000);
//                acc.withdraw(5000);
//                System.out.println("checkBalance: "+acc.getCheckBalance());
//    }
//
//}