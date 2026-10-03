package edu.uoc.ds.adt;

//Segment represents each Snake part.
public class Segment {
    private int x;
    private int y;

    public Segment(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // It will return the position of each part of the snake.
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // SnakeGameTest uses assertEquals, which need equals function to compare
    public boolean equals(Object o) {
// Check if received object is a segment
        if (!(o instanceof Segment s)) return false;

// Equal if coordinates match
        return x == s.x && y == s.y;
    }

}

