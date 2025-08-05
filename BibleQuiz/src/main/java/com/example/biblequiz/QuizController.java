package com.example.biblequiz;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizController {

    @FXML
    public Label question;

    @FXML
    public Label questionNumber;

    @FXML
    public Label timerLabel;

    @FXML
    public Label scoreLabel;

    @FXML
    public ProgressBar progressBar;

    @FXML
    public Button opt1, opt2, opt3, opt4;

    private List<Question> allQuestions;
    private List<Question> selectedQuestions;
    private int currentQuestionIndex = 0;
    private int correct = 0;
    private int wrong = 0;
    private final int TOTAL_QUESTIONS = 15;
    private final int TIME_LIMIT = 30; // seconds
    
    private Timeline timer;
    private int timeRemaining;
    private boolean quizEnded = false;
    private boolean answerSelected = false;

    @FXML
    private void initialize() {
        loadQuestionsFromJson();
        selectRandomQuestions();
        loadCurrentQuestion();
    }

    private void loadQuestionsFromJson() {
        try {
            InputStreamReader reader = new InputStreamReader(
                getClass().getResourceAsStream("bible_questions.json")
            );
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Question>>(){}.getType();
            allQuestions = gson.fromJson(reader, listType);
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
            // Fallback to empty list if JSON loading fails
            allQuestions = new ArrayList<>();
        }
    }

    private void selectRandomQuestions() {
        selectedQuestions = new ArrayList<>(allQuestions);
        Collections.shuffle(selectedQuestions);
        selectedQuestions = selectedQuestions.subList(0, Math.min(TOTAL_QUESTIONS, selectedQuestions.size()));
    }

    private void loadCurrentQuestion() {
        if (currentQuestionIndex < selectedQuestions.size() && !quizEnded) {
            Question currentQ = selectedQuestions.get(currentQuestionIndex);
            
            // Update question display
            question.setText(currentQ.getQuestion());
            opt1.setText(currentQ.getOption_a());
            opt2.setText(currentQ.getOption_b());
            opt3.setText(currentQ.getOption_c());
            opt4.setText(currentQ.getOption_d());
            
            // Update progress indicators
            questionNumber.setText("Question " + (currentQuestionIndex + 1) + " of " + TOTAL_QUESTIONS);
            scoreLabel.setText("Score: " + correct + "/" + TOTAL_QUESTIONS);
            progressBar.setProgress((double) currentQuestionIndex / TOTAL_QUESTIONS);
            
            // Reset button styles
            resetButtonStyles();
            enableButtons();
            answerSelected = false;
            
            // Reset and start timer
            resetTimer();
        }
    }

    private void startTimer() {
        timeRemaining = TIME_LIMIT;
        updateTimerDisplay();
        
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeRemaining--;
            updateTimerDisplay();
            
            if (timeRemaining <= 10) {
                timerLabel.setTextFill(Color.RED);
            }
            
            if (timeRemaining <= 0) {
                timeUp();
            }
        }));
        timer.setCycleCount(TIME_LIMIT);
        timer.play();
    }

    private void resetTimer() {
        if (timer != null) {
            timer.stop();
        }
        startTimer();
    }

    private void updateTimerDisplay() {
        timerLabel.setText("Time: " + timeRemaining);
        if (timeRemaining > 10) {
            timerLabel.setTextFill(Color.web("#FF6B6B"));
        }
    }

    private void timeUp() {
        if (!quizEnded && !answerSelected) {
            wrong++;
            disableButtons();
            endQuiz();
        }
    }

    private void resetButtonStyles() {
        String defaultStyle = "-fx-background-color: dodgerblue; -fx-background-radius: 10px; -fx-border-radius: 10px;";
        opt1.setStyle(defaultStyle);
        opt2.setStyle(defaultStyle);
        opt3.setStyle(defaultStyle);
        opt4.setStyle(defaultStyle);
    }

    private void enableButtons() {
        opt1.setDisable(false);
        opt2.setDisable(false);
        opt3.setDisable(false);
        opt4.setDisable(false);
    }

    private void disableButtons() {
        opt1.setDisable(true);
        opt2.setDisable(true);
        opt3.setDisable(true);
        opt4.setDisable(true);
    }

    private void handleAnswerSelection(String selectedAnswer, Button selectedButton) {
        if (quizEnded || answerSelected) return;
        
        answerSelected = true;
        timer.stop();
        disableButtons();
        
        Question currentQ = selectedQuestions.get(currentQuestionIndex);
        boolean isCorrect = selectedAnswer.equals(currentQ.getAnswer());
        
        if (isCorrect) {
            correct++;
            showCorrectAnswer(selectedButton);
        } else {
            wrong++;
            showIncorrectAnswer(selectedButton);
            highlightCorrectAnswer(currentQ.getAnswer());
        }
        
        // Update score display immediately
        scoreLabel.setText("Score: " + correct + "/" + TOTAL_QUESTIONS);
        
        // Move to next question after a delay
        Timeline delay = new Timeline(new KeyFrame(Duration.seconds(2), e -> nextQuestion()));
        delay.play();
    }

    private void showCorrectAnswer(Button button) {
        button.setStyle("-fx-background-color: #4CAF50; -fx-background-radius: 10px; -fx-border-radius: 10px;");
    }

    private void showIncorrectAnswer(Button button) {
        // Blinking red effect
        Timeline blink = new Timeline(
            new KeyFrame(Duration.seconds(0.1), e -> button.setStyle("-fx-background-color: #F44336; -fx-background-radius: 10px; -fx-border-radius: 10px;")),
            new KeyFrame(Duration.seconds(0.2), e -> button.setStyle("-fx-background-color: dodgerblue; -fx-background-radius: 10px; -fx-border-radius: 10px;")),
            new KeyFrame(Duration.seconds(0.3), e -> button.setStyle("-fx-background-color: #F44336; -fx-background-radius: 10px; -fx-border-radius: 10px;")),
            new KeyFrame(Duration.seconds(0.4), e -> button.setStyle("-fx-background-color: dodgerblue; -fx-background-radius: 10px; -fx-border-radius: 10px;")),
            new KeyFrame(Duration.seconds(0.5), e -> button.setStyle("-fx-background-color: #F44336; -fx-background-radius: 10px; -fx-border-radius: 10px;"))
        );
        blink.play();
    }

    private void highlightCorrectAnswer(String correctAnswer) {
        Button correctButton = null;
        if (opt1.getText().equals(correctAnswer)) correctButton = opt1;
        else if (opt2.getText().equals(correctAnswer)) correctButton = opt2;
        else if (opt3.getText().equals(correctAnswer)) correctButton = opt3;
        else if (opt4.getText().equals(correctAnswer)) correctButton = opt4;
        
        if (correctButton != null) {
            showCorrectAnswer(correctButton);
        }
    }

    private void nextQuestion() {
        currentQuestionIndex++;
        if (currentQuestionIndex >= TOTAL_QUESTIONS || currentQuestionIndex >= selectedQuestions.size()) {
            endQuiz();
        } else {
            loadCurrentQuestion();
        }
    }

    private void endQuiz() {
        quizEnded = true;
        if (timer != null) {
            timer.stop();
        }
        
        // Navigate to results screen
        try {
            Stage thisStage = (Stage) question.getScene().getWindow();
            thisStage.close();
            
            FXMLLoader resultLoader = new FXMLLoader(getClass().getResource("result.fxml"));
            Scene resultScene = new Scene(resultLoader.load());
            resultScene.setFill(Color.TRANSPARENT);
            Stage resultStage = new Stage();
            resultStage.setScene(resultScene);
            resultStage.initStyle(StageStyle.TRANSPARENT);
            resultStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void opt1clicked(ActionEvent event) {
        handleAnswerSelection(opt1.getText(), opt1);
    }

    @FXML
    public void opt2clicked(ActionEvent event) {
        handleAnswerSelection(opt2.getText(), opt2);
    }

    @FXML
    public void opt3clicked(ActionEvent event) {
        handleAnswerSelection(opt3.getText(), opt3);
    }

    @FXML
    public void opt4clicked(ActionEvent event) {
        handleAnswerSelection(opt4.getText(), opt4);
    }

    // Getters for ResultController
    public static int getCorrect() {
        return getCurrentController().correct;
    }

    public static int getWrong() {
        return getCurrentController().wrong;
    }

    private static QuizController currentController;
    
    public QuizController() {
        currentController = this;
    }
    
    private static QuizController getCurrentController() {
        return currentController;
    }
}
