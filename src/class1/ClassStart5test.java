package class1;

public class ClassStart5test {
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

        Student[] students = {student1, student2};
        //!!!!!자바에서 대입은 항상 변수에 들어 있는 값을 복사한다.!!!
//        for (int i = 0; i < students.length; i++) {
//            System.out.println("이름:" + students[i].name + " 나이:" + students[i].age + " 성적:" + students[i].grade);
//        }

//        for (int i = 0; i < students.length; i++) {
//            Student s = students[i]; // 최적화
//            System.out.println("이름:" + s.name + " 나이:" + s.age + " 성적:" + s.grade);
//        }
        for(Student s : students) {
            System.out.println("이름:" + s.name + " 나이:" + s.age + " 성적:" + s.grade);
        } //for문 최적화 iter for문 위처럼 자동생성
    }

}
