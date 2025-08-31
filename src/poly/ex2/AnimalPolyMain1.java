package poly.ex2;

public class AnimalPolyMain1 {

    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Caw caw = new Caw();
        Duck duck = new Duck();

        soundAnimal(dog);
        soundAnimal(cat);
        soundAnimal(caw);
        soundAnimal(duck);
    }
    //부모는 자식을 담을 수 있음 즉 animal = dog,cat,caw,duck 이런느낌이죠 (다형적 참조) ㅎ
    private static void soundAnimal(Animal animal) {
        System.out.println("동물 소리 테스트 시작");
        animal.sound(); // animal의 메서드를 실행하는 것이 아니라 오버라이딩이 우선권을 가지기 때문에 각각 동물 메서드가 호출
        System.out.println("동물 소리 테스트 종료");
        //실행과정 animal => sound() 근데 오버라이딩이라 => 각 동물의 => 사운드로 이동

    }
}
