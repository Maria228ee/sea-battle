public class Cell {
    private Ship ship;
    private boolean isMine;
    private boolean isShot;

    public Cell() {
        this.isMine = false;
        this.isShot = false;
    }

    public Ship getShip() { return ship; }
    public void setShip(Ship ship) { this.ship = ship; }

    public boolean isMine() { return isMine; }
    public void setMine(boolean mine) { isMine = mine; }

    public boolean isShot() { return isShot; }
    public void setShot(boolean shot) { isShot = shot; }
}