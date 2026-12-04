package models;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

/**
 * Tests SudokuBoard.checkEndGame(), the method GameController calls to decide
 * whether the player has won. The game is over only when every field is
 * filled AND the board is a valid Sudoku.
 */
public class SudokuBoardEndGameTest {

    private SudokuBoard createSolvedBoard() throws Exception {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        return board;
    }

    @Test
    void emptyBoardIsNotFinished() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());

        assertFalse(board.checkEndGame());
    }

    @Test
    void fullyFilledValidBoardIsFinished() throws Exception {
        SudokuBoard board = createSolvedBoard();

        assertTrue(board.checkEndGame());
    }

    @Test
    void boardWithOneEmptyFieldIsNotFinished() throws Exception {
        SudokuBoard board = createSolvedBoard();

        board.setField(4, 4, 0); // clear the centre field

        assertFalse(board.checkEndGame());
    }

    @Test
    void fullButInvalidBoardIsNotFinished() throws Exception {
        SudokuBoard board = createSolvedBoard();

        // Copy the value of the field next to (0,0) into (0,0):
        // the board stays full but row 0 now has a duplicate.
        int neighbourValue = board.getField(1, 0).getValue();
        board.setField(0, 0, neighbourValue);

        assertFalse(board.isValidSudoku());
        assertFalse(board.checkEndGame());
    }
}
