package animal;

public class Review04 {

    public static void main(String[] args) {

    // コンストラクタで、フィールドで変数名を宣言し、名前、年齢、趣味を初期化する
    Human tanaka = new Human("田中太郎", 25, "電車");
    Human suzuki = new Human("鈴木次郎", 30, "野球");
    Human sato = new Human("佐藤花子", 20, "映画");

    //　3人の各インスタンスで say と think メソッドを実行する

        tanaka.say();
        tanaka.think();
        suzuki.say();
        suzuki.think();
        sato.say();
        sato.think();

    }

}
