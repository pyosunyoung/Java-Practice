package poly.ex2;

public class AnimalPolyMain3 {

    public static void main(String[] args) {
        Animal[] animalArr = {new Dog(), new Cat(), new Caw(), new Duck(), new Pig()};
        for (Animal animal : animalArr) {
            soundAnimal(animal);
        }
    }
    //기능이 추가되었을 떄 코드가 변화하는 부분을 최소화하는 것이 좋은 코드임.^^
    //변하지 않는 부분
    private static void soundAnimal(Animal animal) {
        System.out.println("동물 소리 테스트 시작");
        animal.sound();
        System.out.println("동물 소리 테스트 종료");
    }
    //문제1 animal 클래스를 생성할 수 있는 문제. => 동물이란 추상적 개념이 실제로 존재하면 이상함.
    // 하지만 생성할 수 있기 때문에 생성해도 제대로된 기능을 수행하지 않음.
    // 문제2 오버라이딩 할 필요가 없을 때, 오버라이딩 까먹었을 때, 하지 않았을 때
    // 그떄 자식에 오버라이딩이 없기 때문에 부모 클래스의 Animal.sound()가 호출될 것임.
    // 이 부분을 해결할 수 있는 것이 추상 클래스임.

}
