package games.tictactoe;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * TTTModelTest
 */
public class TTTModelTest {
//    '1', '2', '3',
//    '4', '5', '6',
//    '7', '8', '9'

    @ParameterizedTest
    @MethodSource("winningBoards")
    public void winningBoardTest(char[] board) {
        assertTrue(isWinningBoard(board));
    }

    static Stream<char[]> winningBoards() {
        return Stream.of(
                new char[]{
                        'X', 'X', 'X',
                        '4', '5', '6',
                        '7', '8', '9'
                },
                new char[]{
                        '1', '2', '3',
                        'X', 'X', 'X',
                        '7', '8', '9'
                },
                new char[]{
                        '1', '2', '3',
                        '4', '5', '6',
                        'X', 'X', 'X'

                },
                new char[]{
                        'X', '2', '3',
                        'X', '5', '6',
                        'X', '8', '9'
                },
                new char[]{
                        '1', 'X', '3',
                        '4', 'X', '6',
                        '7', 'X', '9'
                },
                new char[]{
                        '1', '2', 'X',
                        '4', '5', 'X',
                        '7', '8', 'X'
                },
                new char[]{
                        'X', '2', '3',
                        '4', 'X', '6',
                        '7', '8', 'X'
                },
                new char[]{
                        '1', '2', 'X',
                        '4', 'X', '6',
                        'X', '8', '9'
                }
        );
    }
    private boolean isWinningBoard(char[] board) {

        char[][] winningLines = {
                {'1', '2', '3'}, // horizontal
                {'4', '5', '6'},
                {'7', '8', '9'},
                {'1', '4', '7'}, // vertical
                {'2', '5', '8'},
                {'3', '6', '9'},
                {'1', '5', '9'}, // diagonal
                {'3', '5', '7'}
        };

        for (char[] line : winningLines) {

            int l1 = line[0] - '1';
            int l2 = line[1] - '1';
            int l3 = line[2] - '1';

            if (board[l1] == 'X'
                    && board[l2] == 'X'
                    && board[l3] == 'X') {
                return true;
            }
        }

        return false;
    }
}