import javax.swing.*;
import java.awt.*;
public class J 
{
    static int clickedrow = -1;
    static int clickedcol = -1;

    static int player = 1;

    static JButton c[][] = new JButton[8][8];

    static Color black = new Color(75, 54, 33);
    static Color white = new Color(247, 247, 247);

    static JLabel head_display = new JLabel("TURN: { PLAYER - WHITE }", SwingConstants.CENTER);

    static String piece_uniCode(String piece)
    {
        switch(piece)
        {
            case "wking"    : return "\u2654";
            case "wqueen"   : return "\u2655";
            case "wrook"    : return "\u2656";
            case "wbishop"  : return "\u2657";
            case "wknight"  : return "\u2658";
            case "wpawn"    : return "\u2659";
            case "bking"    : return "\u265A";
            case "bqueen"   : return "\u265B";
            case "brook"    : return "\u265C";
            case "bbishop"  : return "\u265D";
            case "bknight"  : return "\u265E";
            case "bpawn"    : return "\u265F";
            default         : return "";
        }
    }

    static void refresh_Background()
    {
        for(int i=0; i<8; i++)
        {
            for(int j=0; j<8; j++)
            {
                c[i][j].setText(piece_uniCode(Chess.chess_board[i][j]));
                c[i][j].setBackground( (i + j)%2 == 0 ? white : black );
            }
        }
    }

    public static void main(String[] args) 
    {
        Chess.setboard(Chess.chess_board);
        JFrame frame = new JFrame("{ CHESS_BOARD WINDOW }");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//      frame.setLayout(new GridLayout(8, 8));
        frame.setLayout(new BorderLayout());

        head_display.setFont( new Font( "SansSerif", Font.BOLD, 18 ) );
        head_display.setPreferredSize( new Dimension(500, 40) );
        frame.add( head_display, BorderLayout.NORTH );

        JPanel grid_display = new JPanel(new GridLayout(8, 8));        
        Font font_style = new Font("SansSerif", Font.PLAIN, 42);

        for(int i=0; i<8; i++)
        {
            for(int j=0; j<8; j++)
            {
                JButton box = new JButton();

                box.setFont(font_style);
                box.setOpaque(true);
                box.setBorderPainted(false);
                box.setFocusPainted(true);
                
                final int row = i;
                final int col = j;

                box.addActionListener
                (
                    e -> 
                    {
                        if(clickedrow == -1 && clickedcol == -1)
                        {
                            String box_piece = Chess.chess_board[row][col];
                            String allied_piece = (player == 1) ? "w" : "b";

                            if( "NULL".equals(box_piece) || !box_piece.startsWith( allied_piece ))
                            {
                                return;
                            }

                            clickedrow = row;
                            clickedcol = col;
                            box.setBackground(Color.GREEN);
                        }
                        else if(clickedrow == row && clickedcol == col)
                        {
                            clickedrow = -1;
                            clickedcol = -1;
                            refresh_Background();
                        }
                        else
                        {
                            boolean turn_end = Chess.move_piece(clickedrow, clickedcol, row, col,  player);
                            if(turn_end)
                            {  
                                player = (player == 1) ? 2 : 1;
                                head_display.setText("TURN: { PLAYER - " + ( (player == 1) ? "WHITE" : "BLACK" ) + " }");
                            }

                            clickedrow = -1;
                            clickedcol = -1;
                            refresh_Background();
                        }
                    }
                );
                c[i][j] = box;
                grid_display.add(box);
            }
        }
        
        frame.add(grid_display, BorderLayout.CENTER);
        refresh_Background();

        frame.setVisible(true);
    }
}
