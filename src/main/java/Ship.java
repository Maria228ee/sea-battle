public abstract class Ship {
    protected int size;
    protected int hits;
    protected boolean Horizontal;

    public Ship(int size) {
        this.size = size;
        this.hits = 0;
    }

    public void hit() { hits++; }
    public boolean isSunk() { return hits >= size; }
    public int getSize() { return size; }
    public int getHits() { return hits; }

    public abstract String getTypeName();
}