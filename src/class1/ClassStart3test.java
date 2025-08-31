package class1;

public class ClassStart3test {
    public static void main(String[] args) {
        Student student1; // Studnet 타입을 받을 수 있는 변수를 선언한다.
        student1 = new Student(); // 메모리에 해당 class 학생 정보를 가져온것
        student1.name = "학생1"; //student1에는 메모리의 참조값(주소)을 보관하고 있음 그래서 .name 이렇게 메모리에 접근 가능
        student1.age = 15; // new Studnet() = x001이렇게 참조값으로 바뀜 그것이 studnet1에 들어간것
        student1.grade = 90;

        Student student2 = new Student(); // 설계도 클래스를 사용해서 실제 메모리에 만들어진 객체 또는 인스턴스를 생성
        student2.name = "학생2"; //예는 하나 더 생성해서 x002가 됨
        student2.age = 20;
        student2.grade = 80;

        System.out.println(student1);
        System.out.println("이름:" + student2.name + " 나이:" + student2.age + " 성적:" + student2.grade);
        //class는 설계도 이다.
    }

}
