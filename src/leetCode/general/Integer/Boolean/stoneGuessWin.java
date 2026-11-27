package leetCode.general.Integer.Boolean;

// 移除石头游戏
public class stoneGuessWin {
    public boolean canAliceWin(int n) {
        int d=10;
        while(n>=0){
            n-=d--;
        }
        return d%2==0;
    }
}
