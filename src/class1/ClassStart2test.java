package class1;

public class ClassStart2test {
    public static void main(String[] args) {
        String[] studentNames = {"학생1", "학생2"};
        int[] student1Age = {15, 90};
        int[] student1Grade = {90, 80};
        for(int i = 0; i < studentNames.length; i++) {
            System.out.println("이름:" + studentNames[i]+ "나이" + student1Age[i] + "성적" + student1Grade[i]);
        }


    }
}
