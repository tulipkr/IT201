class Item{
    int code;
    double price;
    void setDetail(int cd, double pc){
        code=cd;
        price=pc;
    }
    void display(){
        System.out.println("Item code:"+code);
        System.out.println("Item price: "+price);
    }
}

public class Item2{
    public static void main(String[] args) {
        Item[] items = new Item[5];
        double total=0;
        items[0]=new Item();
        items[0].setDetail(1011, 290.58);
        items[1]=new Item();
        items[1].setDetail(1012, 261.25);
        items[2]=new Item();
        items[2].setDetail(1013, 279.58);
        items[3]=new Item();
        items[3].setDetail(1014, 642.39);
        items[4]=new Item();
        items[4].setDetail(1015, 915.67);
        System.out.println("Item Details: ");
        for (int i=0;i<5;i++){
            items[i].display();
            total+=items[i].price;
        }
        System.out.println("Total price: "+total);
    }
}