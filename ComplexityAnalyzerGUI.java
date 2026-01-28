import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.*;

public class ComplexityAnalyzerGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ComplexityAnalyzerGUI().createAndShowGUI());
    }

    public void createAndShowGUI() {
        JFrame frame = new JFrame("Code Complexity Analyzer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // Text area for code input
        JTextArea codeInput = new JTextArea(10, 50);
        JScrollPane scrollPane = new JScrollPane(codeInput);

        // Analyze button
        JButton analyzeButton = new JButton("Analyze Code");

        // Result label
        JLabel resultLabel = new JLabel("Complexity Results will appear here.", SwingConstants.CENTER);

        // Add components to frame
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(analyzeButton, BorderLayout.SOUTH);
        frame.add(resultLabel, BorderLayout.NORTH);

        // Button action listener
        analyzeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String code = codeInput.getText();
                String result = analyzeCode(code);
                resultLabel.setText(result);
            }
        });

        frame.setVisible(true);
    }

    public static String analyzeCode(String code) {
        // Regular expressions for detecting loops
        String forLoopPattern = "\\bfor\\s*\\(.*?;.*?;.*?\\)";
        String whileLoopPattern = "\\bwhile\\s*\\(.*?\\)";
        
        Pattern forPattern = Pattern.compile(forLoopPattern);
        Pattern whilePattern = Pattern.compile(whileLoopPattern);

        Matcher forMatcher = forPattern.matcher(code);
        Matcher whileMatcher = whilePattern.matcher(code);

        // Count loops
        int forCount = 0, whileCount = 0;
        while (forMatcher.find()) forCount++;
        while (whileMatcher.find()) whileCount++;

        // Determine time complexity
        String timeComplexity;
        if (forCount + whileCount == 0) {
            timeComplexity = "O(1) - No loops detected.";
        } else if (forCount + whileCount == 1) {
            timeComplexity = "O(n) - Single loop detected.";
        } else {
            timeComplexity = "O(n^" + (forCount + whileCount) + ") - Nested loops detected.";
        }

        // Predict space complexity (basic estimation)
        int variableCount = countVariables(code);
        String spaceComplexity = variableCount > 3 ? "O(n) - Multiple variables used." : "O(1) - Few variables used.";

        return "<html>Time Complexity: " + timeComplexity + "<br>Space Complexity: " + spaceComplexity + "</html>";
    }

    public static int countVariables(String code) {
        String variablePattern = "\\b(int|double|float|String|char|boolean)\\s+[a-zA-Z_][a-zA-Z0-9_]*";
        Matcher matcher = Pattern.compile(variablePattern).matcher(code);
        
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }
}
