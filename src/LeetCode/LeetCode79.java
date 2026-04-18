package LeetCode;

public class LeetCode79 {
    static Boolean[][] visited;
    public static boolean isSame(int i, int j, int index, String word, char[][] board){
        if(index == word.length()){
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j] != word.charAt(index) || visited[i][j]){
            return false;
        }
        visited[i][j] = true;
        if( isSame(i+1,j,index+1,word,board) ||
            isSame(i-1,j,index+1,word,board) ||
            isSame(i,j+1,index+1,word,board) ||
            isSame(i,j-1,index+1,word,board) ){
            return true;
        }
        visited[i][j] = false;
        return false;
    }


    public static boolean exist(char[][] board, String word) {
        int rows = board.length;
        int columns = board[0].length;
        visited = new Boolean[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                visited[i][j] = false;
            }
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(board[i][j]==word.charAt(0) && isSame(i,j,0,word,board)){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] board = new char[][]{{'A','B','C','E'},
                                      {'D','F','C','S'},
                                      {'A','D','E','E'}};
        String word = "SEE";
        System.out.println(exist(board, word));
    }
}

