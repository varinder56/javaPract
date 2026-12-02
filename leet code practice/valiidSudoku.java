import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class valiidSudoku {

    public static void main(String[] args) {
        // char[][] board = {
        // {'8','3','.','.','7','.','.','.','.'},
        // {'6','.','.','1','9','5','.','.','.'},
        // {'.','9','8','.','.','.','.','6','.'},
        // {'8','.','.','.','6','.','.','.','3'},
        // {'4','.','.','8','.','3','.','.','1'},
        // {'7','.','.','.','2','.','.','.','6'},
        // {'.','6','.','.','.','.','2','8','.'},
        // {'.','.','.','4','1','9','.','.','5'},
        // {'.','.','.','.','8','.','.','7','9'}
        // };

        char[][] board = {
                { '.', '.', '.', '.', '5', '.', '.', '1', '.' },
                { '.', '4', '.', '3', '.', '.', '.', '.', '.' },
                { '.', '.', '.', '.', '.', '3', '.', '.', '1' },
                { '8', '.', '.', '.', '.', '.', '.', '2', '.' },
                { '.', '.', '2', '.', '7', '.', '.', '.', '.' },
                { '.', '1', '5', '.', '.', '.', '.', '.', '.' },
                { '.', '.', '.', '.', '.', '2', '.', '.', '.' },
                { '.', '2', '.', '9', '.', '.', '.', '.', '.' },
                { '.', '.', '4', '.', '.', '.', '.', '.', '.' }
        };

        boolean isValid = isValidSudoku(board);
        System.out.println("Is the Sudoku board valid: " + isValid);
    }

    static boolean isValidSudoku(char[][] board) {

        HashMap<Integer,List<Character>> row = new HashMap<>();
        HashMap<Integer,List<Character>> col = new HashMap<>();
        
        for(int box=0;box<9;box++)
        {   List<Character> boxElements = new ArrayList<>();
            int a = (box/3)*3;

            for(int i=a;i<3+a;i++)
            {   int b = (box%3)*3;
                for(int j=b;j<3+b;j++)
                {       
                        if(board[i][j]!='.') 
                        {
                            row.putIfAbsent(i,new ArrayList<>());
                            List<Character> seen = row.get(i);
                            if(seen.contains(board[i][j])) return false;
                            seen.add(board[i][j]);

                            if(boxElements.contains(board[i][j])) return false;
                            boxElements.add(board[i][j]);
                        }
                        
                        if(board[j][i]!='.') 
                        {
                            col.putIfAbsent(i,new ArrayList<>());
                            List<Character> seen2 = col.get(i);
                            if(seen2.contains(board[j][i])) return false;
                            seen2.add(board[j][i]);
                        }

                }
                
            }

        }
        
        
        return true;
    }
}
