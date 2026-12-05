class WordSearch {

    static int rows = 4, cols = 4;

    static char[][] grid = {
        {'C', 'A', 'T', 'S'},
        {'O', 'R', 'E', 'A'},
        {'D', 'E', 'A', 'M'},
        {'E', 'L', 'L', 'S'}
    };

    static boolean[][] visited = new boolean[4][4];

    static boolean search(int r, int c, String word, int index) {

        // Base case: Word found
        if (index == word.length()) {
            return true;
        }

        // Check boundaries and conditions
        if (r < 0 || c < 0 || r >= rows || c >= cols ||
            visited[r][c] || grid[r][c] != word.charAt(index)) {
            return false;
        }

        // Mark cell as visited
        visited[r][c] = true;

        // Explore 8 directions
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                if (search(r + i, c + j, word, index + 1)) {
                    return true;
                }
            }
        }

        // Backtracking: Restore state
        visited[r][c] = false;

        return false;
    }

    public static void main(String[] args) {

        String word = "DREAM";
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (search(i, j, word, 0)) {
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (found)
            System.out.println("Word Found!");
        else
            System.out.println("Word Not Found!");
    }
}
