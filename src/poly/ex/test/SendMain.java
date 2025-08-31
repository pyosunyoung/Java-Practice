package poly.ex.test;

public class SendMain {
    public static void main(String[] args) {
        Sender[] sender = {new EmailSender(), new SmsSender(), new FaceBookSender()};
        for (Sender sender1 : sender) {
            sender1.sendMessage("환영합니다!");
        }
    }
}
