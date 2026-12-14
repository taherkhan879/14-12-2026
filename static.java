class Customer{
    static String password="old";
}

 class CoffeShop{
    public static void main(String [] args){
        Customer c1=new Customer();
        Customer c2= new Customer();
        System.out.println("Customer 1: "+c1.password);
        
        System.out.println("Customer 1: "+c2.password);
        Customer.password="new";
        
         System.out.println("Customer 1: "+c1.password);
         System.out.println("Customer 1: "+c2.password);
    }
}
