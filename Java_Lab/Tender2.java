import java.util.Scanner;

class Tender{
    double cost;
    String company;
    void setDetail(double cs, String nm){
        cost=cs;
        company=nm;
    }
}

public class Tender2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Tender[] t= new Tender[5];
        for(int i=0;i<5;i++){
            t[i]=new Tender();
            System.out.print("Enter company name: ");
            String name=sc.nextLine();
            System.out.println("Enter cost: ");
            double cost=sc.nextDouble();
            sc.nextLine();
            t[i].setDetail(cost, name);
        }
        double min=t[0].cost;
        String companyname=t[0].company;
        for (int i=1;i<5;i++){
            if (t[i].cost<min){
                min=t[i].cost;
                companyname=t[i].company;
            }
        }
        System.out.println("Company with minimum cost: "+companyname);
        System.out.println("Minimum cost: "+min);
        sc.close();
    }    
}
