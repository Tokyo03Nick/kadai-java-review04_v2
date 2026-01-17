package animal;

public class Human extends Animal implements Thinkable {
    private String hobby;

    // コンストラクタ
    public Human(String name, int age, String hobby) {
        // スーパークラス（Animal）のコンストラクタを利用して名前と年齢を初期化
        super(name, age);
        // 自身のフィールドを初期化
        this.hobby = hobby;
    }

    @Override
    // 趣味を紹介するメソッド
    public void think() {
        System.out.println("私は" + hobby + "について考えています。");

    }

}
