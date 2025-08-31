package pack;

import pack.a.User;

public class PackageMain3 {

    public static void main(String[] args) {
        User userA = new User();
        pack.b.User userB = new pack.b.User();
        //import 이름이 같은 경우 둘중 하나는 풀네임 패키지로 적어줘야 함.
        //자주사용하는 클래스를 import하고 나머지 패키지는 전체 경로를 적어주면 됨
    }
}
