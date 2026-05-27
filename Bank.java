class Bank{
    private int balance;
    public void setBalance(int balance){
        this.balance=balance;
    }
    public int getBalance(){
        return balance;
    }
    public static void main(String arg[])
    {
        Bank b1=new Bank();
        b1.setBalance(10000);
        System.out.println("Balance is:"+b1.getBalance());
    }
    }
