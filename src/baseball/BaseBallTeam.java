package baseball;

public class BaseBallTeam {

    // フィールド
    public String name; // 球団名
    public int win; // 勝ち数
    public int lose; // 負け数
    public int draw; // 引分け数

    // 引数ありのコンストラクタ
    public BaseBallTeam(String name, int win, int lose, int draw) {
        this.name = name;
        this.win = win;
        this.lose = lose;
        this.draw = draw;
    }

    // 勝率を計算するメソッド
    public double getRate() {
        // 勝数を勝数と負数の合計で除した結果を勝率とする（RPGのdamageのようにwinRateを計算結果とする）
        // double result1 = win + lose;
        double winRate = win / ((double) win + lose);
        return winRate;
    }

    // 勝率を報告するメソッド
    public void report() {
        double rate = getRate();
        System.out.println(
                this.name + "の2022年の成績は" + this.win + "勝" + this.lose + "敗" + this.draw + "分、勝率は" + rate + "です。");
    }
}
