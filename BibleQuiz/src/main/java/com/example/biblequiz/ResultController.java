package com.example.biblequiz;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class ResultController {

    @FXML
    public Label remark, marks, markstext, correcttext, wrongtext;

    @FXML
    public ProgressIndicator correct_progress, wrong_progress;

    @FXML
    public Button playAgainBtn, exitBtn;

    int correct;
    int wrong;
    private final int TOTAL_QUESTIONS = 15;

    @FXML
    private void initialize() {
        correct = QuizController.getCorrect();
        wrong = QuizController.getWrong();

        correcttext.setText("Correct Answers : " + correct);
        wrongtext.setText("Incorrect Answers : " + wrong);

        marks.setText(correct + "/" + TOTAL_QUESTIONS);
        float correctf = (float) correct / TOTAL_QUESTIONS;
        correct_progress.setProgress(correctf);

        float wrongf = (float) wrong / TOTAL_QUESTIONS;
        wrong_progress.setProgress(wrongf);

        markstext.setText(correct + " Marks Scored");

        // Updated remarks for Bible quiz
        if (correct < 3) {
            remark.setText("Keep studying God's Word! 'Study to shew thyself approved unto God.' - 2 Timothy 2:15. Practice daily to improve your Bible knowledge!");
        } else if (correct >= 3 && correct < 6) {
            remark.setText("Good start! 'Thy word is a lamp unto my feet, and a light unto my path.' - Psalm 119:105. Continue reading the Bible to improve your knowledge.");
        } else if (correct >= 6 && correct <= 9) {
            remark.setText("Well done! 'Faith cometh by hearing, and hearing by the word of God.' - Romans 10:17. Keep studying to grow in wisdom.");
        } else if (correct >= 10 && correct <= 12) {
            remark.setText("Excellent! 'Blessed are they that hear the word of God, and keep it.' - Luke 11:28. Your dedication to Bible study shows!");
        } else if (correct >= 13 && correct <= 15) {
            remark.setText("Outstanding! 'Man shall not live by bread alone, but by every word of God.' - Luke 4:4. You have excellent Bible knowledge!");
        }

    }

    @FXML
    public void playAgain(ActionEvent event) {
        try {
            Stage thisStage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            thisStage.close();

            FXMLLoader homeLoader = new FXMLLoader(getClass().getResource("home.fxml"));
            Scene homeScene = new Scene(homeLoader.load());
            homeScene.setFill(Color.TRANSPARENT);
            Stage homeStage = new Stage();
            homeStage.setScene(homeScene);
            homeStage.initStyle(StageStyle.TRANSPARENT);
            homeStage.setTitle("Bible Quiz Challenge");
            homeStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void exitQuiz(ActionEvent event) {
        Stage thisStage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        thisStage.close();
    }
}
