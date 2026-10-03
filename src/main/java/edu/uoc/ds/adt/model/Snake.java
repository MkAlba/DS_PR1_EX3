package edu.uoc.ds.adt.model;

//Start importing LinkedList

import edu.uoc.ds.adt.Segment;
import edu.uoc.ds.adt.sequential.LinkedList;

public class Snake implements ISnake {

    private LinkedList<Segment> segments;

    // Here we will keep all positions of each snake part
    public Snake() {
        segments = new LinkedList<>();
    }

    // Use peekFirst() just to check LinkedList head
    public Segment head() {
        return segments.peekFirst();
    }

    // Use peekLast() just to check LinkedList tail
    public Segment tail() {

        return segments.peekLast();
    }

    // Use addSegment() to insert a segment after the tail
    public void addSegment(int x, int y) {
        segments.insertEnd(new Segment(x, y));
    }

    // Use addHead() to insert a segment as a new head
    public void addHead(Segment newHead) {
        segments.insertBeginning(newHead);
    }

    // Use deleteTail() to delete the last segment
    public Segment deleteTail() {
        return segments.deleteLast();
    }

    // Use size() to return snake segments number.
    public int size() {
        return segments.size();
    }

}
