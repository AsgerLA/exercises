class Backtrack
{
    static char[][] maze = {
        {'.','#','.','.','.','#'},
        {'.','.','.','#','.','#'},
        {'#','#','.','#','.','.'},
        {'#','.','.','.','#','.'},
        {'#','.','#','#','#','.'},
        {'#','.','.','.','.','$'}
    };

    static boolean[][] path = new boolean[maze.length][maze[0].length];

    static boolean solveMaze(int row, int col)
    {
        if (row < 0 || row >= maze.length
            || col < 0 || col >= maze[0].length)
            return false;
        if (maze[row][col] == '$') {
            return true;
        }
        if (!path[row][col]
            && maze[row][col] == '.') {
            path[row][col] = true;
            if (solveMaze(row+1, col)
                || solveMaze(row-1, col)
                || solveMaze(row, col+1)
                || solveMaze(row, col-1))
                return true;
            path[row][col] = false;
        }
        return false;
    }

    static void printPath()
    {
        for (int i = 0; i < maze.length; ++i) {
            for (int j = 0; j < maze[0].length; ++j) {
                if (path[i][j])
                    System.out.print("*");
                else
                    System.out.print(maze[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        if (solveMaze(0, 0)) {
            printPath();
        } else {
            System.out.println("Ingen løsning fundet.");
        }
    }
}
