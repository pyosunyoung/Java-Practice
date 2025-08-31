package class1;

public class ClassStart4test {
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

        Student[] students = new Student[2];
        students[0] = student1; // student1에는 참조값이 들어있고 이것을 배열 0번째에 집어넣은것
        students[1] = student2;
        //!!!!!자바에서 대입은 항상 변수에 들어 있는 값을 복사한다.!!!!
        //이제 배열에는 x001,x002의 참조값을 가질 수 있음
        //변수에는 인스턴스 자체가 들어있는 것이 아니다! 인스턴스의 위치를 가리키는 참조값이 들어있을 뿐이다!
        // 따라서 대입 ( = )시에 인스턴스가 복사되는 것이 아니라 참조값만 복사된다.
        System.out.println(student1);
        System.out.println("이름:" + students[0].name + " 나이:" + students[0].age + " 성적:" + students[0].grade);
        System.out.println("이름:" + students[1].name + " 나이:" + students[1].age + " 성적:" + students[1].grade);
        //class는 설계도 이다.
    }

}
