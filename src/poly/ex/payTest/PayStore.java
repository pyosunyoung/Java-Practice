package poly.ex.payTest;


public abstract class PayStore { // 이 클래스는 생성되어지면 안되니 바로 추상클래스로 설정
    public static Pay findPay(String option) {
        if (option.equals("kakao")) {
            return new KaKaoPay();
        } else if (option.equals("naver")) {
            return new NaverPay();
        } else if (option.equals("new")) {
            return new NewPay();
        } else {
            return new DefaultPay();
        }
    }
}
