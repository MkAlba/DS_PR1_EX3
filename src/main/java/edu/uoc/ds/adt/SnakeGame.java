package edu.uoc.ds.adt;

import edu.uoc.ds.adt.exceptions.SnakeOutOfBoundsException;
import edu.uoc.ds.traversal.Iterator;

// We need Snake class to manage movements and changes
import edu.uoc.ds.adt.model.Snake;

//Following exercise instructions we will import Queue and QueueArray
import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;

class SnakeGame implements ISnakeGame {

    // We need a snake
    private Snake snake;

    //We need a board, and must be an array. We must remember, in array [y][x]
    private char[][] board;

    //We need a log to register all actions
    private Queue<LogEntry> log;

    //We need for the game, both elements we just have created, a snake and a board
    public SnakeGame() {
        //We create the board
        board = new char[BOARD_SIZE][BOARD_SIZE];

        // We must fill the array empty at the beginning
        for (int y = 0; y < BOARD_SIZE; y++) {
            for (int x = 0; x < BOARD_SIZE; x++) {
                this.board[y][x] = '.';
            }
        }

        //We create the snake
        snake = new Snake();

        //We create a log
        log = new QueueArrayImpl<>(MAX_LOG_SIZE);
    }

    public void addSegment(int x, int y) {

        // we add a segment to the snake that plays the game
        this.snake.addSegment(x, y);

        //we add segment position to the board using S
        this.board[y][x] = 'S';

    }

    //if we need to aad several segments at same time
    public void addSegments(int[][] segments) {
        for (int i = 0; i < segments.length; i++) {
            addSegment(segments[i][0], segments[i][1]);
        }
    }

    //to check snake size
    public int size() {
        return this.snake.size();
    }

    //how to add food
    public void addFood(int x, int y) {
        this.board[y][x] = '@';
    }

    //To check if there is food at a position
    public boolean hasFoodAt(int x, int y) {
        return board[y][x] == '@';
    }

    public char getSegment(int x, int y) {
        return this.board[y][x];
    }

    // Use snake function to get head
    public Segment head() {
        return this.snake.head();
    }

    // Use snake function to get tail
    public Segment tail() {
        return this.snake.tail();
    }

    public void move(Direction direction) throws SnakeOutOfBoundsException {
        //We need a head as a beginning
        Segment head = head();

        //We will register new position
        int moveX = head.getX() + direction.getDx();
        int moveY = head.getY() + direction.getDy();

        //We detect collisions with array dimensions
        if (moveX < 0 || moveX >= BOARD_SIZE || moveY < 0 || moveY >= BOARD_SIZE) {
            // We register in log this error
            log.add(new LogEntry(head, direction, "COLLISION"));

            // We throw the exception
            throw new SnakeOutOfBoundsException("Snake out of board");
        }


        //We must check that in new position there is no food
        boolean food = hasFoodAt(moveX, moveY);

        //if there is food in new position
        if (food) {
            // We register in log there is food
            log.add(new LogEntry(head, direction, "EAT"));
        }
        //We must register movement
        log.add(new LogEntry(head, direction, "MOVE"));
        //And as move it we add new head
        snake.addHead(new Segment(moveX, moveY));
        //And we register on board
        board[moveY][moveX] = 'S';

        //If we do not eat, we remove tail
        if (!food) {
            // We take position of tail
            Segment tail = snake.tail();
            //We fill at board as empty
            board[tail.getY()][tail.getX()] = '.';
            //we delete tail
            snake.deleteTail();
        }


    }

    //We need that an iterator returns over the log entries.
    public Iterator<LogEntry> logEntries() {
        return log.values();
    }


}
