package mis.javafxScore;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppScore extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 建立計算物件
        Scores scoreCalc = new Scores();

        // 建立畫面元件
        Label lblTitle = new Label("成績等第計算器");
        lblTitle.getStyleClass().add("title-label");

        Label lblChinese = new Label("國文分數：");
        TextField txtChinese = new TextField();
        txtChinese.setPromptText("請輸入 0~100");

        Label lblEnglish = new Label("英文分數：");
        TextField txtEnglish = new TextField();
        txtEnglish.setPromptText("請輸入 0~100");

        Label lblMath = new Label("數學分數：");
        TextField txtMath = new TextField();
        txtMath.setPromptText("請輸入 0~100");

        Button btnCalc = new Button("計算");
        Label lblResult = new Label("請輸入三科分數後按計算");
        lblResult.getStyleClass().add("result-label");

        // 使用 GridPane 排版
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblChinese, 0, 1);
        grid.add(txtChinese, 1, 1);
        grid.add(lblEnglish, 0, 2);
        grid.add(txtEnglish, 1, 2);
        grid.add(lblMath, 0, 3);
        grid.add(txtMath, 1, 3);
        grid.add(btnCalc, 1, 4);
        grid.add(lblResult, 0, 5, 2, 1);
        grid.setAlignment(Pos.CENTER);

        // 按鈕點擊事件
        btnCalc.setOnAction(e -> {
            try {
                int c = Integer.parseInt(txtChinese.getText().trim());
                int en = Integer.parseInt(txtEnglish.getText().trim());
                int m = Integer.parseInt(txtMath.getText().trim());

                // 檢查分數是否在合理範圍 (0~100)
                if (c < 0 || c > 100 || en < 0 || en > 100 || m < 0 || m > 100) {
                    lblResult.setText("分數請輸入 0 到 100 之間！");
                    return;
                }

                // 交給 Score 類別計算
                scoreCalc.setScores(c, en, m);
                double avg = scoreCalc.getAverage();
                String grade = scoreCalc.getGrade();

                // 顯示結果
                lblResult.setText(String.format("平均 %.1f，等第 %s", avg, grade));

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入整數數字！");
            }
        });

      
        Scene scene = new Scene(grid, 500, 400);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        primaryStage.setTitle("成績等第計算");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}