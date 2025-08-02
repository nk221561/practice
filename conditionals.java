import java.util.Scanner;

public class conditionals {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        double basic= s.nextDouble();
        String str=s.next();
        char temp_grade=str.charAt(0);
        char grade=Character.toUpperCase(temp_grade);
        double hra= (0.2*basic);
        double da= (0.5*basic);
        double pf= (0.11*basic);
        double allow;
        if(grade=='A'){
            allow= 1700;
        }
        else if(grade=='B'){
            allow= 1500;
        }
        else{
            allow= 1300;
        }
        double total_salary;
        total_salary = (basic+allow+da+hra) - pf ;

        System.out.println(Math.round(total_salary));

    }
}
