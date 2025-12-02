package First.src;

public class Animal {
    String Department;
    int grade;
    int schoolClass;
    int number;
    String name;

    void introduce(){
        System.out.println("저는 " + Department + "과 " + grade + "학년 " + schoolClass + "반 " + number + "번 " + name + "입니다.");
    }
    
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.Department = "클라우드보안";
        s1.grade = 2;
        s1.schoolClass = 1;
        s1.number = 16;
        s1.name = "정현우";
        s1.introduce();

        Student s2 = new Student();
        s2.Department = "클라우드보안";
        s2.grade = 2;
        s2.schoolClass = 2;
        s2.number = 7;
        s2.name = "김원욱";
        s2.introduce();
    }
}
