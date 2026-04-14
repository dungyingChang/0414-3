public class ying {
    public static void main(String[] args) {

        int[] scores = {60,70,80};

        addBonus(scores);

        // 印出結果
        for (int s : scores) {
            System.out.print(s + " ");
        }
    }

    public static void addBonus(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            scores[i] += 5;
        }
    }
}