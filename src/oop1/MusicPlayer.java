package oop1;

public class MusicPlayer {

    int volume = 0;
    boolean isOn = false;
    //데이터와 기능이 분리되어있던 음악 플레이어가 객체로 한곳에 온전히 만들어서 코딩한 것
    //음악 플레이어의 속성, 기능을 한곳에 관리하는 것 => 캡슐화
    void on() {
        isOn = true;
        System.out.println("음악 플레이어를 시작합니다");
    }

    void off() {
        isOn = false;
        System.out.println("음악 플레이어를 종료합니다.");
    }

    void volumeUp() {
        volume++;
        System.out.println("음악 플레이어 볼륨:" + volume);
    }

    void volumeDown() {
        volume--;
        System.out.println("음악 플레이어 볼륨:" + volume);
    }

    void showStatus() {
        System.out.println("음악 플레이어 상태 확인");
        if (isOn) {
            System.out.println("음악 플레이어 ON, 볼륨:" + volume);
        } else {
            System.out.println("음악 플레이어 OFF");
        }
    }

}
