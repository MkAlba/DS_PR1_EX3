package edu.uoc.ds.adt;

public class LogEntry {
    /*I create the variables that test need following one test:
        Assert.assertEquals(7, entry.getX());   A point
        Assert.assertEquals(5, entry.getY());   A point
        Assert.assertEquals(RIGHT, entry.getDirection());   A direction
        Assert.assertEquals("EAT", entry.getMsg()); A message
     */
    private Segment position;
    private ISnakeGame.Direction direction;
    private String msg;

    // Initialize the LogEntry
    public LogEntry(Segment position, ISnakeGame.Direction direction, String msg) {
        this.position = position;
        this.direction = direction;
        this.msg = msg;
    }

    //First I need to get point x
    public int getX() {
        return position.getX();
    }

    //Now we need to get pont y
    public int getY() {
        return position.getY();
    }
    // Now direction

    public ISnakeGame.Direction getDirection() {
        return direction;
    }

    //Finally message
    public String getMsg() {
        return msg;
    }
}
