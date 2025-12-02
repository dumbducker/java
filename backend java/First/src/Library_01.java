package First.src;
import java.util.*;

public class Library_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map <String, String> books = new HashMap<>(); //Map 배열과 비슷함 키와 값으로 이루어짐

        while (true) {
            System.out.println("1. 도서추가 | 2. 목록 출력 | 3. 검색 | 0. 종료");
            int sel = sc.nextInt();
            sc.nextLine();
            
            if (sel == 1) {
                System.out.print("책 제목 : ");
                String tilte = sc.nextLine(); //'\n' 개행 기준으로 한줄 전체 
                System.out.print("저자 : ");
                String author = sc.nextLine();
                books.put(tilte, author);
                System.out.println("도서가 추가되었습니다.");
            }
            else if (sel == 2) {
                for(String t: books.keySet()){
                    System.out.println(t + " - " + books.get(t));
                }
            }
            else if (sel == 3) {
                
            }
            else if (sel == 0) {
                break;
            }
        }
    }    
}
