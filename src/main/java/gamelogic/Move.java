package gamelogic;

import java.util.Date;

public abstract class Move {
    protected Date timestamp;

    public Move() {
        this.timestamp = new Date(); // default timestamp
    }

    public Move(Date timestamp) {
        this.timestamp = timestamp;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public abstract String toString();
}
