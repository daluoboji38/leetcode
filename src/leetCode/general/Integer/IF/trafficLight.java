package leetCode.general.Integer.IF;
// 交通信号灯的颜色
public class trafficLight {
    public String trafficSignal(int timer) {

        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
