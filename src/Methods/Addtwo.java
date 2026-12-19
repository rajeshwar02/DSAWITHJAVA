package Methods;

public class Addtwo {

    int Sumtwo(int a , int b){
    return a + b ;
    }
    public static void main(String[]args){

        Addtwo obj = new Addtwo();

        int result = obj.Sumtwo(20 , 30 );
        System.out.println("Sum = " + result );
    }
}
