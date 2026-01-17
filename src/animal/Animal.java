package animal;

public class Animal {
    // フィールドで名前と年齢を宣言（≒定義）する
    private String name;
    private int age;

    //　コンストラクタ（指図書）でフィールドに引数を代入する　これは｛　｝で囲む。コンストラクタ名はクラス名と同じにする
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;

    }

    //　名前と年齢を出力するsayというメソッドを作成する。これも｛　｝で囲む
    public void say() {
        System.out.println(name + "です。" + age + "歳です。");
    }

}
