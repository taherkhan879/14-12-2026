class Box <T>{
    private T item;
    public Box(T item){
    
        this.item=item;
        
    }
    public T getItem(){
        return item;
    }
     public void  setItem(T item){
         
        this.item=item;
    }
}

class Main {
    public static void main(String[] args) {
        Box<String> stringBox =new Box<>("Hello World");
        System.out.println(stringBox.getItem());
    }
}
