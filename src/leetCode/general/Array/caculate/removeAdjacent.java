package leetCode.general.Array.caculate;
// 移除相邻字符
public class removeAdjacent {
    public String resultingString(String s) {
        char[] st=new char[s.length()];
        int top=-1;
        for(char b:s.toCharArray()){
            if(top>=0&&isConsecutive(b,st[top])){
                top--;
            }else{
                st[++top]=b;
            }
        }
        return new String(st,0,top+1);
    }

    private boolean isConsecutive(char x,char y){
        int d=Math.abs(x-y);
        return d==1||d==25;
    }
}
