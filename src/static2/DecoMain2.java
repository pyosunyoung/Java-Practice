package static2;

public class DecoMain2 {

    public static void main(String[] args) {
        String s = "hello java";
        String deco = DecoUtil2.deco(s);
        //이렇게 static을 하면 new decoutil를 할 필요가 없어짐 아주 굿
        System.out.println("before: " + s);
        System.out.println("after: " + deco);
    }
}
