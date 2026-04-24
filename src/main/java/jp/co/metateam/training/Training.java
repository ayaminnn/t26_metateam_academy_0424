package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int N = 30;      // 現在の体重
        int before = 10; // 1年前の体重

        int increase = N - before;

        System.out.println(increase);

        // 問2
        int n = 50; // カードの総数
        int m = 3;  // 人数
        int p = 10; // 1人あたりの枚数

        int result = n - (m * p);

        System.out.println(result);
    
        // 問3
        String[] words = {"book", "pen", "car", "computer"};

        int max = words[0].length();
        int min = words[0].length();

        for (int i = 0; i < words.length; i++) {
            int length = words[i].length();

            if (length > max) {
                max = length;
            }

            if (length < min) {
                min = length;
            }
        }

        System.out.println(max - min);

    }
}
