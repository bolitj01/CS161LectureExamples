package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

import javafx.scene.layout.VBox;

/**
 * A VBox that contains a Queue and only allows FIFO operations
 */
public class QueueBox extends VBox{
	
	//The queue contains color names of the color options
	private Queue<ColorSquare> queue;

	public QueueBox(int initialSize) {
		//Can't instantiate an interface, so use an implementing class ArrayDeque
		this.queue = new LinkedList<>();
		//Add size random ColorSquare's to the queue and to this VBox
		for (int i = 0; i < initialSize; i++) {
			ColorSquare square = new ColorSquare();
			this.queue.add(square);
			this.getChildren().add(0, square);
		}
		this.getStyleClass().add("queueBox");
	}

	//Take out the next ColorSquare
	public ColorSquare dequeue() {
		ColorSquare square = this.queue.poll();
		this.getChildren().remove(square);
		return square;
	}
	
	//Add a new ColorSquare to the end of the queue
	public void enqueue() {
		ColorSquare square = new ColorSquare();
		this.queue.add(square);
		this.getChildren().add(square);
	}

	public boolean isEmpty() {
		return this.queue.isEmpty();
	}
}
