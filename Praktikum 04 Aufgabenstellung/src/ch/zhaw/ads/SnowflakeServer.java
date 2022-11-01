package ch.zhaw.ads;

public class SnowflakeServer implements CommandExecutor {

    Turtle turtle = new Turtle();

    @Override
    public String execute(String command)  {
        int steps = Integer.parseInt(command);
        turtle.reset(0.1, 0.7);
        for (int i = 0; i < 3; i++) {
            snowflake(steps, 0.9);
            turtle.turn(-120);
        }
        return turtle.getTrace();
    }

    private void snowflake(int stufe, double dist) {
        if (stufe == 0) {
            turtle.move(dist);
        } else {
            stufe --;
            dist = dist / 3;
            snowflake(stufe, dist);
            turtle.turn(60);
            snowflake(stufe, dist);
            turtle.turn(-120);
            snowflake(stufe, dist);
            turtle.turn(60);
            snowflake(stufe, dist);
        }
    }
}
