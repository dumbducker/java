package First.src;
import java.util.Scanner;

public class Avg {
    public static void main(String[] args) {
        int countSubjects = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("국어 점수 : ");
        int a = sc.nextInt(); countSubjects++;
        System.out.print("수학 점수 : ");
        int b = sc.nextInt(); countSubjects++;
        System.out.print("영어 점수 : ");
        int c = sc.nextInt(); countSubjects++;
        
        int sum = a + b + c;

        System.out.println("평균 점수 : " + sum/countSubjects );

        sc.close();
    }
}