import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class QuestionsLoader {
  public List<List<String>> questionPairs;
  public List<Integer> correctAnswers;

  public QuestionsLoader(String fileName) {
    questionPairs = new ArrayList<>();
    correctAnswers = new ArrayList<>();

    try {
      FileReader fileReader = new FileReader(fileName);
      BufferedReader bufferedReader = new BufferedReader(fileReader);

      String line = "";
      List<String> questionPair = new ArrayList<>();
      while (true) {
        line = bufferedReader.readLine();
        if (line == null) {
          bufferedReader.close();
          return;
        };

        // Extract the answer and add both the question and answer to the pair object
        if (line.contains("ANSWER:")) {
          switch (line.charAt(8)) {
            case 'A':
              correctAnswers.add(0);
              break;
            case 'B':
              correctAnswers.add(1);
              break;
            case 'C':
              correctAnswers.add(2);
              break;
            case 'D':
              correctAnswers.add(3);
              break;
            default:
              break;
          }
          questionPairs.add(questionPair);
          questionPair = new ArrayList<>();
          line = "";
        }
        else {
          questionPair.add(line);
        }
      }

    }
    catch (Exception e) {
      System.err.println(e);
    }
  }
}
