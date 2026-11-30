public class TokenPass {
    private int[] board;    
    private int currentPlayer;

    public TokenPass(int playerCount){
        board = new int[playerCount];
        for (int i = 0; i<playerCount; i++){
            board[i] = (int)(Math.random()*10)+1;
        }
        currentPlayer = (int) (Math.random()*playerCount);
    }

    public void distributeTokens(){
        int tokens = board[currentPlayer];
        board[currentPlayer] = 0;
        int player = currentPlayer;

        while (tokens>0){
            player++;
            board[player%board.length]++;
            tokens--;
        }
    }
}
