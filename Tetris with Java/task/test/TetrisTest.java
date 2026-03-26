import org.hyperskill.hstest.stage.StageTest;
import org.hyperskill.hstest.testcase.CheckResult;
import org.hyperskill.hstest.testcase.TestCase;

import java.util.Arrays;
import java.util.List;

public class TetrisTest extends StageTest<String> {

    @Override
    public List<TestCase<String>> generate() {
        return List.of(
                new TestCase<String>().setInput("T").setAttach("- - - -\n- - - -\n- - - -\n- - - -\n\n- 0 - -\n0 0 0 -\n- - - -\n- - - -\n\n" +
                        "- 0 - -\n0 0 - -\n- 0 - -\n- - - -\n\n- - - -\n0 0 0 -\n- 0 - -\n- - - -\n\n" +
                        "- 0 - -\n- 0 0 -\n- 0 - -\n- - - -\n\n- 0 - -\n0 0 0 -\n- - - -\n- - - -\n\n"),
                new TestCase<String>().setInput("J").setAttach("- - - -\n- - - -\n- - - -\n- - - -\n\n- - 0 -\n- - 0 -\n- 0 0 -\n- - - -\n\n" +
                        "- - - -\n0 0 0 -\n- - 0 -\n- - - -\n\n- 0 0 -\n- 0 - -\n- 0 - -\n- - - -\n\n" +
                        "0 - - -\n0 0 0 -\n- - - -\n- - - -\n\n- - 0 -\n- - 0 -\n- 0 0 -\n- - - -\n\n"),
                new TestCase<String>().setInput("O").setAttach("- - - -\n- - - -\n- - - -\n- - - -\n\n- - - -\n- 0 0 -\n- 0 0 -\n- - - -\n\n"),
                new TestCase<String>().setInput("Z").setAttach("- - - -\n- - - -\n- - - -\n- - - -\n\n- - - -\n0 0 - -\n- 0 0 -\n- - - -\n\n" +
                        "- - 0 -\n- 0 0 -\n- 0 - -\n- - - -\n\n- - - -\n0 0 - -\n- 0 0 -\n- - - -\n\n" +
                        "- - 0 -\n- 0 0 -\n- 0 - -\n- - - -\n\n- - - -\n0 0 - -\n- 0 0 -\n- - - -\n\n")
        );
    }

    @Override
    public CheckResult check(String output, String expected) {
        String[] reply_board = output.trim().split("\n\n");
        String[] board = expected.trim().split("\n\n");

        if (board.length != reply_board.length) {
            String message = "A field with " + board.length + " grid" + (board.length != 1 ? "s" : "") + " is expected to be printed. ";

            if (reply_board.length == 1 && reply_board[0].isEmpty()) {
                return CheckResult.wrong(message + "The output is empty.");
            }

            message += "Found " + reply_board.length + " grid" + (reply_board.length != 1 ? "s." : ".");
            return CheckResult.wrong(message);
        }

        List<String[]> line = Arrays.stream(board).map(
                it -> it.trim().split("\n")
        ).toList();
        List<String[]> line_reply = Arrays.stream(reply_board).map(
                it -> it.trim().split("\n")
        ).toList();

        if (line.size() != line_reply.size()) {
            return CheckResult.wrong(
                    "A grid with " + line.size() + " rows is expected to be printed. Found " + line_reply.size() + " rows");
        }

        for (int i = 0; i < line.size(); ++i) {
            List<String[]> line_columns = Arrays.stream(line.get(i)).map(
                    it -> it.trim().split(" ")
            ).toList();
            List<String[]> reply_columns = Arrays.stream(line_reply.get(i)).map(
                    it -> it.trim().split(" ")
            ).toList();

            if (line_columns.size() != reply_columns.size()) {
                return CheckResult.wrong(
                        "A grid with " + line_columns.size() + " columns is expected to be printed. Found " + reply_columns.size() + " columns");
            }

            for (String[] one_col : reply_columns) {
                for (String symbol : one_col) {
                    if (!"-".equals(symbol) && !"0".equals(symbol)) {
                        return CheckResult.wrong("The field should contain zero (0) or short-dash (-) symbols. Found " + symbol);
                    }
                }
            }
        }

        for (int i = 0; i < reply_board.length; ++i) {
            String[] reply_board_per_line = reply_board[i].split("\n");
            String[] answer_board_per_line = board[i].split("\n");

            for (int j = 0; j < reply_board_per_line.length; ++j) {
                if (reply_board_per_line[j].endsWith(" ")) {
                    reply_board_per_line[j] = reply_board_per_line[j].stripTrailing();
                }
                if (!reply_board_per_line[j].equals(answer_board_per_line[j])) {
                    if ("".equals(reply_board_per_line[j])) {
                        return CheckResult.wrong(
                                "Wrong line " + (j + 1) + " in grid " + (i + 1) + ". Separate the grids from each other with one empty line.");
                    }
                    return CheckResult.wrong(
                            "Wrong line " + (j + 1) + " in grid " + (i + 1) + ": Should be " + answer_board_per_line[j] + " instead of " + reply_board_per_line[j]);
                }
            }
        }
        return CheckResult.correct();
    }
}