package poly.ex.payTest;

public class PayService {
    public void processPay(String payOption, int amount) {
        boolean result;
        System.out.println("결제를 시작합니다: option=" + payOption + ", amount=" + amount);

        Pay payservice = PayStore.findPay(payOption); //여기에 new KaKaopay, naverPay 이런게 들어가는거
        //부모는 자식을 담을 수 있으니.
        result = payservice.pay(amount);

        if (result) {
            System.out.println("결제가 성공했습니다.");
        } else {
            System.out.println("결제가 실패했습니다.");
        }

    }
}
