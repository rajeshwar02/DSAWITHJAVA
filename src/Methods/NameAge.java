package Methods;

public class NameAge {
    void PrintNameAge(String a  , int b){

        System.out.println("name :  " + a);
        System.out.println("Age :  " + b);

    }
    public static void main(String[] args){
        NameAge obj = new NameAge();

        obj.PrintNameAge("Rajeshwar", 22);

    }
}
