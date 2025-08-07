import javax.swing.*;

public class QuizApp {
    JFrame frame;
    JLabel questionLabel;
    JRadioButton[] options;
    ButtonGroup group;
    JButton nextBtn;

    String[] questions = {
            "Q1: Which of the following is not a primitive data type in Java?",
            "Q2: What is the default value of a boolean variable in Java?",
            "Q3: Which keyword is used to inherit a class in Java?",
            "Q4: What will System.out.println(10 + 20 + \"Java\"); print?"
    };

    String[][] choices = {
            {"int","boolean","String","double"},
            {"true","1","false","null"},
            {"implements","inherits","extends","import"},
            {"Java1020","30Java","10Java20","Java30"}
    };

    int[] correctAnswers = {2, 2, 2, 1}; // index of correct options
    int currentQuestion = 0;
    int score = 0;

    public QuizApp() {
        frame = new JFrame("Quiz Application");
        frame.setSize(500, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        questionLabel = new JLabel();
        questionLabel.setBounds(50, 30, 400, 30);
        frame.add(questionLabel);

        options = new JRadioButton[4];
        group = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setBounds(50, 70 + (i * 30), 400, 25);
            group.add(options[i]);
            frame.add(options[i]);
        }

        nextBtn = new JButton("Next");
        nextBtn.setBounds(180, 220, 100, 30);
        frame.add(nextBtn);

        nextBtn.addActionListener(e -> checkAnswerAndNext());

        loadQuestion();

        frame.setVisible(true);
    }

    void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionLabel.setText(questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                options[i].setText(choices[currentQuestion][i]);
                options[i].setSelected(false);
            }
        } else {
            showResult();
        }
    }

    void checkAnswerAndNext() {
        int selectedIndex = -1;
        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(frame, "Please select an answer!");
            return;
        }

        if (selectedIndex == correctAnswers[currentQuestion]) {
            score++;
        }

        currentQuestion++;
        loadQuestion();
    }

    void showResult() {
        frame.getContentPane().removeAll();
        frame.repaint();
        JLabel resultLabel = new JLabel("You got " + score + " out of " + questions.length + " correct!");
        resultLabel.setBounds(100, 120, 300, 40);
        frame.add(resultLabel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
