package use;

import used.AddCalc;
import used.Calculator;
import used.SubCalc;

public class Call {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		//加算クラスをインスタンス化
		Calculator calculator = new AddCalc();
		//メソッドを実行
		Integer result = calculator.calc(10, 5);
		//結果の表示
		System.out.println("計算結果は「" + result + "」です。");
		
		//減算クラスをインスタンス化
		Calculator calculator2 = new SubCalc();
		//メソッドを実行
		Integer result2 = calculator2.calc(10, 5);
		//結果の表示
		System.out.println("計算結果は「" + result2 + "」です。");
	}

}
