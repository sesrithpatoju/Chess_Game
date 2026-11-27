import java.util.Scanner;
public class Chess
{
    static Scanner sc = new Scanner(System.in);
    static String chess_board[][] = new String[8][8];
    public static void setboard(String chess_board[][])
    {
        for(int i = 0; i < 8; i++)
        {
            for(int j = 0; j < 8; j++)
            {
                chess_board[i][j] = "NULL";
            }
        }
        int x;
        for(x=0; x<8; x++)
        {
            chess_board[1][x] = "bpawn";
            chess_board[6][x] = "wpawn";
        }
        chess_board[7][0] = chess_board[7][7] = "wrook";
        chess_board[0][0] = chess_board[0][7] = "brook";
        chess_board[7][1] = chess_board[7][6] = "wknight";
        chess_board[0][1] = chess_board[0][6] = "bknight";
        chess_board[7][2] = chess_board[7][5] = "wbishop";
        chess_board[0][2] = chess_board[0][5] = "bbishop";
        chess_board[7][3] = "wqueen";
        chess_board[7][4] = "wking";
        chess_board[0][4] = "bking";
        chess_board[0][3] = "bqueen";
    }
    static boolean end_move(int mrk_x, int mrk_y, int dst_x, int dst_y, String p , String enmy)
    {
        if(chess_board[dst_x][dst_y].contains("king"))
        {                
            String w = enmy.equals("w") ? "BLACK WINS" : "WHITE WINS";
            javax.swing.JOptionPane.showMessageDialog(null, "GAME OVER: { " + w + " }");
            System.exit(0);
        }
        chess_board[dst_x][dst_y] = p;
        chess_board[mrk_x][mrk_y] = "NULL";
        return true;
    }
    static boolean king_move(int st_x, int st_y, String p, String e, int end_x, int end_y)
    {
        if( Math.abs(st_x-end_x)<=1 && Math.abs(st_y-end_y)<=1 )
        {    
            return end_move(st_x, st_y, end_x, end_y, p, e);
        }
        return false;
    }
    static boolean knight_move(int st_x, int st_y, int end_x, int end_y, String p,  String e)
    {
        int mlt1 = Math.abs(st_x - end_x);
        int mlt2 = Math.abs(st_y - end_y);
        if( mlt1 * mlt2 != 2 )
        {
            return false;
        }
        return end_move(st_x, st_y, end_x, end_y, p, e);
    }
    static boolean common_move(int st_x, int st_y, String p, String e, int end_x, int end_y)
    {
        int difx = Integer.signum(end_x - st_x);
        int dify = Integer.signum(end_y - st_y);
        int temp1 = st_x, temp2 = st_y;
        temp1 += difx;
        temp2 += dify;
        while( (temp1 != end_x || temp2 != end_y) && (temp1 >= 0 && temp1 < 8 && temp2 >= 0 && temp2 < 8) )
        {
            if(!"NULL".equals(chess_board[temp1][temp2]))
            {
                return false;
            }
            temp1 += difx;
            temp2 += dify;
        }
        return end_move(st_x, st_y, end_x, end_y, p, e);
    }
    static boolean pawn_move(int st_x, int st_y, String p, String e, int end_x, int end_y)
    {
        int dif_x = end_x - st_x;
        int x_at = (e.equals("b")) ? 6 : 1;
        int move_xy = (e.equals("b")) ? -1 : 1;
        if( dif_x == move_xy )
        {
            if( st_y == end_y && "NULL".equals(chess_board[end_x][end_y]) )
            {
                return end_move(st_x, st_y, end_x, end_y, p, e);
            }
            else if( Math.abs(end_y - st_y) == 1 && !"NULL".equals(chess_board[end_x][end_y]) )    
            {
                return end_move(st_x, st_y, end_x, end_y, p, e);
            }
        }
        else if( end_y == st_y && dif_x == 2*move_xy && x_at == st_x )
        {
            if( "NULL".equals(chess_board[st_x + move_xy][st_y]) && "NULL".equals(chess_board[end_x][end_y]) )
            {
                return end_move(st_x, st_y, end_x, end_y, p, e);
            }    
        }
        return false;
    }
    static boolean move_piece(int x1, int y1, int x2, int y2, int p)
    {
        String piece = chess_board[x1][y1];
        if("NULL".equals(piece))
        {
            return false;
        }
        if(p == 1 && !piece.startsWith("w"))
        {
            return false;
        }
        if(p == 2 && !piece.startsWith("b"))
        {
            return false;
        }
        if(x1 == x2 && y1 == y2)
        {
            return false;
        }
        String enemy_piece = (p == 1) ? "b" : "w";
        String ally_piece = (p == 1) ? "w" : "b";
        if(chess_board[x2][y2].startsWith(ally_piece))
        {
            return false;
        }
        if(piece.contains("king"))
        {
            return king_move(x1, y1, piece, enemy_piece, x2, y2);
        }
        else if(piece.contains("rook"))
        {
            if(x1 != x2 && y1 != y2)
            {
                return false;
            }
            return common_move(x1, y1, piece, enemy_piece, x2, y2);
        }
        else if(piece.contains("bishop"))
        {
            if(Math.abs(x1 - x2) != Math.abs(y1 - y2))
            {
                return false;
            }
            return common_move(x1, y1, piece, enemy_piece, x2, y2);
        }   
        else if(piece.contains("knight"))
        {
            return knight_move(x1, y1, x2, y2, piece, enemy_piece);
        }
        else if(piece.contains("queen"))
        {
            if(x1 == x2 || y1 == y2 || Math.abs(x1 - x2) == Math.abs(y1 - y2))
            {
                return common_move(x1, y1, piece, enemy_piece, x2, y2);
            }
            return false;
        }
        else if(piece.contains("pawn"))
        {
            return pawn_move(x1, y1, piece, enemy_piece, x2, y2);
        }

        return false;
    }
    public static void main(String[] args) 
    {
        J.main(args);
    }
}
