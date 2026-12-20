import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Sudoku {
    class Tile extends JButton {
        int r;
        int c;

        Tile(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    int boardWidth = 600;
    int boardheight = 650;

    String[][] easy = {
        {
            "--74916-5",
            "2---6-3-9",
            "-----7-1-",
            "-586----4",
            "--3----9-",
            "--62--187",
            "9-4-7---2",
            "67-83----",
            "81--45---"
        },
        {
            "--3-2-6--",
            "9--3-5--1",
            "--18-64--",
            "--81-29--",
            "7-------8",
            "--67-82--",
            "--26-95--",
            "8--2-3--9",
            "--5-1-3--"
        },
        {
            "53--7----",
            "6--195---",
            "-98----6-",
            "8---6---3",
            "4--8-3--1",
            "7---2---6",
            "-6----28-",
            "---419--5",
            "----8--79"
        }
    };


    String[][] solutionEasy = {
        {
            "387491625",
            "241568379",
            "569327418",
            "758619234",
            "123784596",
            "496253187",
            "934176852",
            "675832941",
            "812945763"
        },
        {
            "483921657",
            "967345821",
            "251876493",
            "548132976",
            "729564138",
            "136798245",
            "372689514",
            "814253769",
            "695417382"
        },
        {
            "534678912",
            "672195348",
            "198342567",
            "859761423",
            "426853791",
            "713924856",
            "961537284",
            "287419635",
            "345286179"
        }
        
    };
    String[][] medium = {
        {
            "2---8-3--",
            "-6--7--84",
            "-3-5--2-9",
            "---1-54-8",
            "---------",
            "4-27-6---",
            "3-1--7-4-",
            "72--4--6-",
            "--4-1---3"
        },
        {
            "-25-4-3-9",
            "-3---7-5-",
            "7---3---6",
            "-4-1-6---",
            "2-7---6-3",
            "---8-3-4-",
            "6---8---1",
            "-5-3---6-",
            "3-4-6-58-"
        },
        {
            "4-3-2--5-",
            "-6--4-8-1",
            "--18--4--",
            "5--1--9--",
            "-2-5-4-3-",
            "--6--8--5",
            "--2--95--",
            "8-4-5--6-",
            "-9--1-3-2"
        }
    };

    String[][] solutionMedium = {
        {
            "245981376",
            "169273584",
            "837564219",
            "976125438",
            "513498627",
            "482736951",
            "391657842",
            "728349165",
            "654812793"
        },
        {
            "825641379",
            "436297158",
            "791538426",
            "543126897",
            "287954613",
            "169873245",
            "672485931",
            "958312764",
            "314769582"
        },
        {
            "483921657",
            "967345821",
            "251876493",
            "548132976",
            "729564138",
            "136798245",
            "372689514",
            "814253769",
            "695417382"
        }
    };

    String[][] hard = {
        {
            "8--------",
            "--36-----",
            "-7--9-2--",
            "-5---7---",
            "----457--",
            "---1---3-",
            "--1----68",
            "--85---1-",
            "-9----4--"
        },
        {
            "--53-----",
            "8------2-",
            "-7--1-5--",
            "4----53--",
            "-1--7---6",
            "--32---8-",
            "-6-5----9",
            "--4----3-",
            "-----97--"
        },
        {
            "4-----8-5",
            "-3-------",
            "---7-----",
            "-2-----6-",
            "----8-4--",
            "----1----",
            "---6-3-7-",
            "5--2-----",
            "1-4------"
        }
    };

    String[][] solutionHard = {
        {
            "812753649",
            "943682175",
            "675491283",
            "154237896",
            "369845721",
            "287169534",
            "521974368",
            "438526917",
            "796318452"
        },
        {
            "145327698",
            "839654127",
            "672918543",
            "496185372",
            "218473956",
            "753296481",
            "367542819",
            "984761235",
            "521839764"
        },
        {
            "417369825",
            "632158947",
            "958724316",
            "825437169",
            "791586432",
            "346912758",
            "289643571",
            "573291684",
            "164875293"
        }
    };


    JFrame frame = new JFrame("Sudoku");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JPanel buttonsPanel = new JPanel(); 
    JPanel difficultyPanel = new JPanel();
    JPanel bottomPanel = new JPanel(new GridLayout(2, 1));

    JButton numSelected = null;
    int errorCount = 0;

    String[] currentPuzzle;
    String[] currentSolution;

    JButton difficultySelected = null;
    int easyCount = 0;
    int mediumCount = 0;
    int hardCount = 0;


    Sudoku() {
        //frame.setVisible(true);
        frame.setSize(boardWidth, boardheight);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        textLabel.setFont(new Font("Arial", Font.BOLD, 30));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Sudoku: 0");

        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);
        
        selectPuzzle("easy");
        boardPanel.setLayout(new GridLayout(9, 9));
        setUpTiles();
        frame.add(boardPanel, BorderLayout.CENTER);

        buttonsPanel.setLayout(new GridLayout(1, 9));
        difficultyPanel.setLayout(new GridLayout(1, 3));

        setupButtons();

        bottomPanel.add(buttonsPanel);
        bottomPanel.add(difficultyPanel);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);

    }

    boolean checkGameCompleted() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Tile tile = (Tile) boardPanel.getComponent(r*9 +c);

                if (tile.getText().isEmpty()) {
                    return false;
                }
            }
        } 
        return true;
    }

    void setUpTiles() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Tile tile = new Tile(r, c);
                char tileChar = currentPuzzle[r].charAt(c);
                if (tileChar != '-') {
                    tile.setFont(new Font("Arial", Font.BOLD, 20));
                    tile.setText(String.valueOf(tileChar));
                    tile.setBackground(Color.LIGHT_GRAY);
                }
                else {
                    tile.setFont(new Font("Arial", Font.PLAIN, 20));
                    tile.setBackground(Color.WHITE);
                }

                if ((r==2 && c==2) || (r==2 && c==5) || (r==5 && c==2) || (r==5 && c==5)) {
                    tile.setBorder(BorderFactory.createMatteBorder(1, 1, 5, 5, Color.BLACK));
                }
                else if (r==2 || r==5) {
                    tile.setBorder(BorderFactory.createMatteBorder(1, 1, 5, 1, Color.BLACK));
                }
                else if (c==2 || c==5) {
                    tile.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 5, Color.BLACK));
                }
                else {
                    tile.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, Color.BLACK)); 
                }

                tile.setFocusable(false);
                boardPanel.add(tile);

                tile.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Tile tile = (Tile) e.getSource();
                        int r = tile.r;
                        int c = tile.c;
                        if(numSelected != null) {
                            if (!tile.getText().isEmpty()) {
                                return;
                            }                            
                            String numSelectedText = numSelected.getText();
                            String tileSolution = String.valueOf(currentSolution[r].charAt(c));
                            if (tileSolution.equals(numSelectedText)) {
                                tile.setText(numSelectedText);

                                if(checkGameCompleted()) {
                                    textLabel.setText("Sudoku Game Completed! Mistakes made: " + errorCount);
                                }
                            }
                            else {
                                errorCount +=1;
                                textLabel.setText("Sudoku: " + String.valueOf(errorCount));
                            }
                        }
                    }
                });
                
            }
        }
    }

    void selectPuzzle(String difficulty) {
        if (difficulty.equals("easy")) {
            currentPuzzle = easy[easyCount];
            currentSolution = solutionEasy[easyCount];
            easyCount++;
        }
        else if (difficulty.equals("medium")) {
            currentPuzzle = medium[mediumCount];
            currentSolution = solutionMedium[mediumCount];
            mediumCount++;
        }
        else if (difficulty.equals("hard")) {
            currentPuzzle = hard[hardCount];
            currentSolution = solutionHard[hardCount];
            hardCount++;
        }

    }

    void setupButtons() {
        for (int i = 1; i < 10; i++) {
            JButton button = new JButton();
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setText(String.valueOf(i));
            button.setFocusable(false);
            button.setBackground(Color.WHITE);
            buttonsPanel.add(button); //HERE

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    if (numSelected != null) {
                        numSelected.setBackground(Color.WHITE);
                    }
                    numSelected = button;
                    numSelected.setBackground(Color.LIGHT_GRAY);
                }
            });
        }

        //Listener for difficulties
        ActionListener difficultyListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton clickedButton = (JButton) e.getSource();

                if(difficultySelected != null) {
                    difficultySelected.setBackground(Color.WHITE);
                } 
                difficultySelected = clickedButton;
                difficultySelected.setBackground(Color.LIGHT_GRAY);

                String level = clickedButton.getText();
                if (level.equals("Easy")) {
                    selectPuzzle("easy");
                }
                else if (level.equals("Medium")) {
                    selectPuzzle("medium");
                }
                else if (level.equals("Hard")) {
                    selectPuzzle("hard");
                }

                boardPanel.removeAll();
                errorCount = 0;
                textLabel.setText("Sudoku: 0");
                setUpTiles();
                boardPanel.revalidate();
                boardPanel.repaint();
            }
        };

        String[] levels = {"Easy", "Medium", "Hard"};

        for (String level : levels) {
            JButton diffButton = new JButton(level);

            diffButton.setFont(new Font("Arial", Font.BOLD, 20));
            diffButton.setFocusable(false);
            diffButton.setBackground(Color.WHITE);

            diffButton.addActionListener(difficultyListener);

            difficultyPanel.add(diffButton);
        }

    }

    void resetPuzzle() {
        //remove tiles
        boardPanel.removeAll();

        //reset mistakes
        errorCount = 0;

        //table reset
        textLabel.setText("Sudoku: 0");

        //recreate original
        setUpTiles();

        boardPanel.revalidate();
        boardPanel.repaint();
    }

}
