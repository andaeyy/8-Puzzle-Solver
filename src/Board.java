import java.util.ArrayList;
import java.util.List;

/**
 * One n-by-n slider-puzzle board. A Board is IMMUTABLE: once it is built,
 * its tiles never change. neighbors() and twin() build NEW boards.
 *
 * Tiles are the numbers 1 .. n*n-1, and 0 stands for the blank square.
 * Goal board (3-by-3):   1 2 3
 *                        4 5 6
 *                        7 8 0
 *
 * Fill in every method marked TODO, in the order of the handout's steps.
 * Run BoardTests after each step.
 */
public class Board {

    // Suggested fields. You may add more (for example, where the blank is).
    private int[][] tiles;   // your own private copy of the tiles
    private int n;           // the board is n-by-n
    private int hamming;     // Step B2: calculate once in the constructor, then return it
    private int manhattan;
    public int x; public int y;// Step B2: calculate once in the constructor, then return it

    /**
     * Build a board from an n-by-n array, where tiles[row][col] is the tile at (row, col).
     */
    public Board(int[][] tiles) {
        // TODO (Step B1): save n, and COPY the tiles into your own new array.
        //                 Do not just write this.tiles = tiles: the caller could change it later.
        n = tiles.length;
        this.tiles = new int[n][n];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                this.tiles[i][j] = tiles[i][j];
                if (tiles[i][j] == 0){ x = i; y = j;}
                int oldy = (tiles[i][j] -1) % n ; int oldx = (tiles[i][j]-1) / n;
                if (tiles[i][j] != 0) {
                    if (oldy != j || oldx != i) hamming++;
                    manhattan += Math.abs(oldx - i);
                    manhattan += Math.abs(oldy-j);
                }
            }
        }

        // TODO (Step B2): while you copy, add up hamming and manhattan.
        //                 Skip the blank (0): it is not a tile.
    }

    /** n, then the n rows of tiles (0 for the blank). Example for a 3-by-3 board:
     *   3
     *    8  1  3
     *    4  0  2
     *    7  6  5
     */
    @Override
    public String toString() {
        // TODO (Step B1): build the string with a StringBuilder.
        //                 Tip: String.format("%2d ", tile) lines the numbers up.
        String ans = "";
        ans += n;
        ans += "\n";
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                ans += tiles[i][j];
                ans += " ";
            }
            ans += "\n";
        }
        return ans;
    }

    /** The board size n. */
    public int dimension() {
        return n;
    }

    /** Number of tiles out of place (the blank does not count). */
    public int hamming() {
        return hamming;
    }

    /** Sum, over all tiles, of the rows + columns each tile is away from its goal spot. */
    public int manhattan() {
        return manhattan;
    }

    /** Is this the goal board? */
    public boolean isGoal() {
        return hamming == 0 || manhattan == 0;
    }

    /** Same size and the same tile in every position? */
    @Override
    public boolean equals(Object y) {
        // TODO (Step B3):
        //   1. if y is this same object, return true
        //   2. if y is null, or y.getClass() != this.getClass(), return false
        //   3. cast y to a Board; different n means not equal
        //   4. compare every tile
        if (this == y) return true;
        if (y == null || y.getClass() != this.getClass()) return false;
        Board newy = (Board) y;
        if (this.dimension() != newy.dimension()) return false;

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                if (newy.tiles[i][j]!= this.tiles[i][j]) return false;
            }
        }
        return true;
    }

    /** Every board one move away: 2, 3 or 4 boards depending on where the blank is. */
    public Iterable<Board> neighbors() {
        // TODO (Step B4):
        //   1. find the blank (or remember its position in the constructor)
        //   2. for each direction (up, down, left, right) that stays on the board:
        //        copy the tiles, swap the blank with that tile, and add new Board(copy) to a list
        //   3. return the list (a java.util.ArrayList<Board> is an Iterable<Board>)
        ArrayList<Board> ans = new ArrayList<Board>();
        int[] dx = {-1,1,0,0,};
        int[] dy = {0,0,-1,1};
        for (int i = 0; i < 4; i++){
            int nx = x + dx[i]; int ny = y + dy[i];
            if (nx >= 0 && nx < n && ny >= 0 && ny < n){
                int[][] copy = new int[n][n];
                for (int a = 0; a < n; a++){
                    for (int b = 0; b < n; b++){
                        copy[a][b] = tiles[a][b];
                    }
                }
                copy[x][y] = tiles[nx][ny];
                copy[nx][ny] = 0;
                ans.add(new Board(copy));

            }
        }
        return ans;
    }

    /** A board made by swapping one pair of tiles (never the blank). */
    public Board twin() {
        int[][] copy = new int[n][n];
        for (int a = 0; a < n; a++){
            for (int b = 0; b < n; b++){
                copy[a][b] = tiles[a][b];
            }
        }
        if (copy[0][0] != 0 && copy[0][1] != 0) {
            int x = copy[0][0];
            copy[0][0] = copy[0][1];
            copy[0][1] = x;
        }
        else{
            int x = copy[n-1][n-1];
            copy[n-1][n-1] = copy[n-2][n-1];
            copy[n-2][n-1] = x;
        }
        return new Board(copy);
    }

    /** Quick check: prints the example board from the assignment page. */
    public static void main(String[] args) {
        int[][] t = { {8, 1, 3}, {4, 0, 2}, {7, 6, 5} };
        Board b = new Board(t);
        System.out.println(b);
        System.out.println("dimension = " + b.dimension());   // 3
        System.out.println("hamming   = " + b.hamming());     // 5
        System.out.println("manhattan = " + b.manhattan());   // 10
        System.out.println("isGoal    = " + b.isGoal());      // false
    }
}
