package access;

public class SpeakerMain {
    public static void main(String[] args) {
        Speaker speaker = new Speaker(90);
        speaker.showVolume();

        speaker.volumeUp();
        speaker.showVolume();

        speaker.volumeUp();
        speaker.showVolume();

        //필드에 직접 접근
        System.out.println("volume 필드 직접 접근 수정");
//        speaker.volume = 200;
        speaker.showVolume();
        //이렇게 직접 접근을 수정해 버리면 정상적으로 볼륨값이 수정됨 200
        //하지만 스피커에 100이 넘으면 안된다고 가정해놨는데 이렇게 직접 접근시 수정이 가능하게되는 오류가 발생
        //그래서 이 볼륨 필드의 외부 접근을 막을 수 있는 방법이 private int volume으로 설정해주면됨
        //private 붙이면 이제 클래스 내부에서만 접근할 수 있고 외부에서는 접근할 수 없음
    }
}
