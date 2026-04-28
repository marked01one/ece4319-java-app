import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.FlowLayout;

public class CardLayoutFrame extends JFrame {
  JPanel cardPanel;
  JButton startButton;
  JButton usernameButton;
  JButton playButton;
  JButton nextButton;
  JButton restartButton;

  JTextField inputField;
  JLabel questionLabel;
  JLabel totalScoreLabel;
  JButton[] optionButtons;
<<<<<<< HEAD

  JPanel welcomePanel;
  JPanel usernamePanel;
  JPanel gamePanel;
  JPanel resultPanel;
  CardLayout cardLayout;

  String username;

  int currentQuestionIdx;
  List<List<String>> questionPair;
  List<Integer> correctAnswers;

  int score;


  public CardLayoutFrame() {
    currentQuestionIdx = 0;
    score = 0;
    username = "Untitled";
    importQuestions();

    cardLayout = new CardLayout();
    cardPanel = new JPanel(cardLayout);

    // Welcome Page
    createWelcomePanel();

    // Username Page
    createUsernamePanel();

    // Game page
    createGamePanel();

    // Results page
    createResultPanel();

    ButtonHandler handler = new ButtonHandler();
    startButton.addActionListener(handler);
    nextButton.addActionListener(handler);
    playButton.addActionListener(handler);
    usernameButton.addActionListener(handler);
    restartButton.addActionListener(handler);

    // Add all panels to cardPanel
    cardPanel.add(welcomePanel, "W");
    cardPanel.add(usernamePanel, "U");
    cardPanel.add(gamePanel, "G");
    cardPanel.add(resultPanel, "R");

    add(cardPanel);
  }

  public void createUsernamePanel() {
    usernamePanel = new JPanel(new BorderLayout());
    inputField = new JTextField(username);
    inputField.setFont(new Font("Arial", Font.PLAIN, 24));

    usernameButton = new JButton("Save username");

    // Inner username inputField panel
    JPanel usernameButtonPanel = new JPanel(new FlowLayout());
    usernameButtonPanel.add(inputField);
    usernameButtonPanel.add(usernameButton);
    usernamePanel.add(usernameButtonPanel, BorderLayout.NORTH);

    // Inner button panel
    JPanel buttonPanel = new JPanel(new FlowLayout());
    playButton = new JButton("Play!");
    buttonPanel.add(playButton);
    usernamePanel.add(buttonPanel, BorderLayout.SOUTH);
  }

  public void createResultPanel() {
    resultPanel = new JPanel(new BorderLayout());
    JLabel resultPanelTitle = new JLabel("Results Screen - " + username, SwingConstants.CENTER);
    resultPanelTitle.setFont(new Font("Arial", Font.BOLD, 24));
    resultPanel.add(resultPanelTitle, BorderLayout.NORTH);

    totalScoreLabel = new JLabel("Total Score: " + score + "/" + correctAnswers.size(), SwingConstants.CENTER);
    totalScoreLabel.setFont(new Font("Arial", Font.BOLD, 50));
    resultPanel.add(totalScoreLabel, BorderLayout.CENTER);

    restartButton = new JButton("Play again!");
    restartButton.setFont(new Font("Arial", Font.BOLD, 50));
    resultPanel.add(restartButton, BorderLayout.SOUTH);
  }

  public void createGamePanel() {
    gamePanel = new JPanel(new BorderLayout());

    questionLabel = new JLabel(questionPair.get(0).get(0), SwingConstants.CENTER);
    questionLabel.setFont(new Font("Arial", Font.BOLD, 28));
    gamePanel.add(questionLabel, BorderLayout.NORTH);

    nextButton = new JButton("Go to results");
    gamePanel.add(nextButton, BorderLayout.SOUTH);


    JPanel buttonPanel = new JPanel(new GridLayout(2,2,10,10));
    optionButtons = new JButton[4];
    for (int i = 0; i < 4; i++) {
      optionButtons[i] = new JButton(questionPair.get(0).get(i+1));
      optionButtons[i].addActionListener(new OptionButtonHandler(i+1));
      buttonPanel.add(optionButtons[i]);
    }
    gamePanel.add(buttonPanel);
  }

  public void createWelcomePanel() {
    welcomePanel = new JPanel(new BorderLayout());

    JLabel title = new JLabel("Welcome Screen", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 50));
    welcomePanel.add(title, BorderLayout.CENTER);

    startButton = new JButton("Start game!");
    startButton.setFont(new Font("Arial", Font.BOLD, 50));
    welcomePanel.add(startButton, BorderLayout.SOUTH);
  }

  private void importQuestions() {
    QuestionsLoader loader = new QuestionsLoader("questions.txt");

    questionPair = loader.questionPairs;
    correctAnswers = loader.correctAnswers;

  }

  private void loadNextQuestion() {
    if (questionPair == null || currentQuestionIdx >= correctAnswers.size()) {
      totalScoreLabel.setText("Total Score: " + score + "/" + correctAnswers.size());
      cardLayout.show(cardPanel, "R");
      return;
    }
    questionLabel.setText(questionPair.get(currentQuestionIdx).get(0));
    for (int i = 0; i < 4; i++) {
      optionButtons[i].setText(questionPair.get(currentQuestionIdx).get(i+1));
    }
  }

  private class ButtonHandler implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource() == startButton) {
        cardLayout.show(cardPanel, "U");
      }
      if (e.getSource() == playButton) {
        score = 0;
        currentQuestionIdx = 0;
        loadNextQuestion();
        cardLayout.show(cardPanel, "G");
      }
      if (e.getSource() == nextButton) {
        totalScoreLabel.setText("Total Score: " + score + "/" + correctAnswers.size());
        cardLayout.show(cardPanel, "R");
      }
      if (e.getSource() == usernameButton) {
        username = inputField.getText();
        JOptionPane.showMessageDialog(null, "Welcome " + username + "!");
      }
      if (e.getSource() == restartButton) {
        cardLayout.show(cardPanel, "U");
      }
    }
  }

  private class OptionButtonHandler implements ActionListener {
    int optionId;

    public OptionButtonHandler(int idx) {
      this.optionId = idx;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (optionId-1 == correctAnswers.get(currentQuestionIdx)) {
        score++;
        JOptionPane.showMessageDialog(null, "Correct!");
      }
      else {
||||||| (empty tree)
=======
  JLabel resultPanelTitle;

  JPanel welcomePanel;
  JPanel usernamePanel;
  JPanel gamePanel;
  JPanel resultPanel;
  CardLayout cardLayout;

  String username;

  int currentQuestionIdx;
  List<List<String>> questionPair;
  List<Integer> correctAnswers;

  int score;

  public CardLayoutFrame() {
    currentQuestionIdx = 0;
    score = 0;
    username = "Untitled";
    importQuestions();

    cardLayout = new CardLayout();
    cardPanel = new JPanel(cardLayout);

    // Welcome Page
    createWelcomePanel();

    // Username Page
    createUsernamePanel();

    // Game page
    createGamePanel();

    // Results page
    createResultPanel();

    ButtonHandler handler = new ButtonHandler();
    startButton.addActionListener(handler);
    nextButton.addActionListener(handler);
    playButton.addActionListener(handler);
    usernameButton.addActionListener(handler);
    restartButton.addActionListener(handler);

    // Add all panels to cardPanel
    cardPanel.add(welcomePanel, "W");
    cardPanel.add(usernamePanel, "U");
    cardPanel.add(gamePanel, "G");
    cardPanel.add(resultPanel, "R");

    add(cardPanel);
  }

  public void createUsernamePanel() {
    usernamePanel = new JPanel(new BorderLayout());
    inputField = new JTextField(username);
    inputField.setFont(new Font("Arial", Font.PLAIN, 24));

    usernameButton = new JButton("Save username");

    // Inner username inputField panel
    JPanel usernameButtonPanel = new JPanel(new FlowLayout());
    usernameButtonPanel.add(inputField);
    usernameButtonPanel.add(usernameButton);
    usernamePanel.add(usernameButtonPanel, BorderLayout.NORTH);

    // Inner button panel
    JPanel buttonPanel = new JPanel(new FlowLayout());
    playButton = new JButton("Play!");
    buttonPanel.add(playButton);
    usernamePanel.add(buttonPanel, BorderLayout.SOUTH);
  }

  public void createResultPanel() {
    resultPanel = new JPanel(new BorderLayout());
    resultPanelTitle = new JLabel("Results Screen - " + username, SwingConstants.CENTER);
    resultPanelTitle.setFont(new Font("Arial", Font.BOLD, 24));
    resultPanel.add(resultPanelTitle, BorderLayout.NORTH);

    totalScoreLabel = new JLabel("Total Score: " + score + "/" + correctAnswers.size(), SwingConstants.CENTER);
    totalScoreLabel.setFont(new Font("Arial", Font.BOLD, 50));
    resultPanel.add(totalScoreLabel, BorderLayout.CENTER);

    restartButton = new JButton("Play again!");
    restartButton.setFont(new Font("Arial", Font.BOLD, 50));
    resultPanel.add(restartButton, BorderLayout.SOUTH);
  }

  public void createGamePanel() {
    gamePanel = new JPanel(new BorderLayout());

    questionLabel = new JLabel(questionPair.get(0).get(0), SwingConstants.CENTER);
    questionLabel.setFont(new Font("Arial", Font.BOLD, 28));
    gamePanel.add(questionLabel, BorderLayout.NORTH);

    nextButton = new JButton("Go to results");
    gamePanel.add(nextButton, BorderLayout.SOUTH);

    JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
    optionButtons = new JButton[4];
    for (int i = 0; i < 4; i++) {
      optionButtons[i] = new JButton(questionPair.get(0).get(i + 1));
      optionButtons[i].addActionListener(new OptionButtonHandler(i + 1));
      buttonPanel.add(optionButtons[i]);
    }
    gamePanel.add(buttonPanel);
  }

  public void createWelcomePanel() {
    welcomePanel = new JPanel(new BorderLayout());

    JLabel title = new JLabel("Welcome Screen", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 50));
    welcomePanel.add(title, BorderLayout.CENTER);

    startButton = new JButton("Start game!");
    startButton.setFont(new Font("Arial", Font.BOLD, 50));
    welcomePanel.add(startButton, BorderLayout.SOUTH);
  }

  private void importQuestions() {
    QuestionsLoader loader = new QuestionsLoader("questions.txt");

    questionPair = loader.questionPairs;
    correctAnswers = loader.correctAnswers;

  }

  private void loadNextQuestion() {
    if (questionPair == null || currentQuestionIdx >= correctAnswers.size()) {
      totalScoreLabel.setText("Total Score: " + score + "/" + correctAnswers.size());
      cardLayout.show(cardPanel, "R");
      return;
    }
    questionLabel.setText(questionPair.get(currentQuestionIdx).get(0));
    for (int i = 0; i < 4; i++) {
      optionButtons[i].setText(questionPair.get(currentQuestionIdx).get(i + 1));
    }
  }

  private class ButtonHandler implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource() == startButton) {
        cardLayout.show(cardPanel, "U");
      }
      if (e.getSource() == playButton) {
        score = 0;
        currentQuestionIdx = 0;
        loadNextQuestion();
        cardLayout.show(cardPanel, "G");
      }
      if (e.getSource() == nextButton) {
        totalScoreLabel.setText("Total Score: " + score + "/" + correctAnswers.size());
        cardLayout.show(cardPanel, "R");
      }
      if (e.getSource() == usernameButton) {
        username = inputField.getText();
        resultPanelTitle.setText("Results Screen - " + username);
        JOptionPane.showMessageDialog(null, "Welcome " + username + "!");
      }
      if (e.getSource() == restartButton) {
        cardLayout.show(cardPanel, "U");
      }
    }
  }

  private class OptionButtonHandler implements ActionListener {
    int optionId;

    public OptionButtonHandler(int idx) {
      this.optionId = idx;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (optionId - 1 == correctAnswers.get(currentQuestionIdx)) {
        score++;
        JOptionPane.showMessageDialog(null, "Correct!");
      } else {
>>>>>>> 21848cf (initial commit 2)
        JOptionPane.showMessageDialog(null, "That was incorrect.");
      }

      currentQuestionIdx++;
      loadNextQuestion();
    }
  }
}
