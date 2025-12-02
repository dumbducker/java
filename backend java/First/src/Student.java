package First.src;

public class Student {
    //객체 : 의사나 행위가 미치는 대상 즉, 어떤 대상
    //객체 지향 : 객체 사이에 일어나는 일을 구현 => 클래스로 프로그래밍을 한다.
    //클래스 : 객체의 속성과 기능을 코드로 구현하는 것. => 학생의 특성 필요 : 클래스 이름, 맴버 변수, 메서드

    //맴버 변수: 클래스가 가진 속성
    //학생의 학번, 이름, 학년, 사는곳

    String Department;
    int grade;
    int schoolClass; //낙타체(소문자로 시작해서 단어가 바뀔때 대문자)
    int number;
    String name;
    
    //메서드: 클래스가 가진 행동
    void introduce(){
        System.out.println("저는 " + Department + "과 " + grade + "학년 " + schoolClass + "반 " + number + "번 " + name + "입니다.");
    }
    
    public static void main(String[] args) {
        Student s1 = new Student(); //생성자: 클래스 사용하려면 클래스를 생성해야함
        s1.Department = "클라우드보안";
        s1.grade = 2;
        s1.schoolClass = 1;
        s1.number = 16;
        s1.name = "정현우";
        s1.introduce(); //실행

        Student s2 = new Student();
        s2.Department = "클라우드보안";
        s2.grade = 2;
        s2.schoolClass = 2;
        s2.number = 7;
        s2.name = "김원욱";
        s2.introduce();
    }
}
