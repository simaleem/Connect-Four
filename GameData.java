public class GameData {
    public static final int PLAYING = 0;
    public static final int RED_WINS = 1;
    public static final int BLACK_WINS = 2;
    public static final int DRAW = 3;
    public static final int RED = 4;
    public static final int BLACK = 5;
    public static final int EMPTY = 6;
    private int[][] board = new int[6][7];

    public GameData() {
        reset();
    }

    public int[][] getBoard() {
        return board;
    }

    public void reset()
    {

        for(int r = 0; r < this.board.length; ++r) {
            for(int c = 0; c < this.board[0].length; ++c) {
                this.board[r][c] = EMPTY;
            }
        }
    }

    public boolean dropPiece(int column, int player) {
        for(int r = 5; r >= 0; --r) {
            if (this.board[r][column] != 4 && this.board[r][column] != 5) {
                this.board[r][column] = player;
                return true;
            }
        }

        return false;
    }

    public int status() {
        int count;
        int r;
        //vertical
        for(count = 0; count < 3; ++count) {
            for(r = 0; r <= 3; ++r) {
                if (this.board[count][r] == RED && this.board[count][r + 1] == RED && this.board[count][r + 2] == RED && this.board[count][r + 3] == RED) {
                    return RED_WINS;
                }

                if (this.board[count][r] == BLACK && this.board[count][r + 1] == BLACK && this.board[count][r + 2] == BLACK && this.board[count][r + 3] == BLACK) {
                    return BLACK_WINS;
                }
            }
        }

        //diagonal
        for(count = 0; count < 3; ++count) {
            for(r = 0; r < 3; ++r) {
                if (this.board[count][r] == RED && this.board[count + 1][r + 1] == RED && this.board[count + 2][r + 2] == RED && this.board[count + 3][r + 3] == RED) {
                    return RED_WINS;
                }

                if (this.board[count][r] == BLACK && this.board[count + 1][r + 1] == BLACK && this.board[count + 2][r + 2] == BLACK && this.board[count + 3][r + 3] == BLACK) {
                    return BLACK_WINS;
                }
            }
        }

        //diagonal
        for(count = 0; count >= 3; --count) {
            for(r = 0; r < 3; ++r) {
                if (this.board[count][r] == RED && this.board[count - 1][r + 1] == 4 && this.board[count - 2][r + 2] == 4 && this.board[count - 3][r + 3] == 4) {
                    return RED_WINS;
                }

                if (this.board[count][r] == 5 && this.board[count - 1][r + 1] == 5 && this.board[count - 2][r + 2] == 5 && this.board[count - 3][r + 3] == 5) {
                    return BLACK_WINS;
                }
            }
        }


        for(count = 0; count < 3; count++) {
            for(r = 0; r <= 2; r++) {
                if (this.board[r][count] == 4 && this.board[r + 1][count] == 4 && this.board[r + 2][count] == 4 && this.board[r + 3][count] == 4) {
                    return RED_WINS;
                }

                if (this.board[r][count] == 5 && this.board[r + 1][count] == 5 && this.board[r + 2][count] == 5 && this.board[r + 3][count] == 5) {
                    return BLACK_WINS;
                }
            }
        }

        count = 0;

        for(r = 0; r < this.board.length; ++r) {
            for(int c = 0; c < this.board[0].length; ++c) {
                if (this.board[r][c] != 6) {
                    ++count;
                }
            }

            if (count == 42) {
                return DRAW;
            }
        }

        return PLAYING;
    }

    public boolean columnFull(int column) {
        return this.getSpot(column, 0) != 6;
    }


    public int getSpot(int col, int row) {
        int val = 0;
        if (col < 7 && col >= 0 && row < 7 && row >= 0) {
            val = this.board[row][col];
            return val;
        } else {
            return -1;
        }
    }
}
