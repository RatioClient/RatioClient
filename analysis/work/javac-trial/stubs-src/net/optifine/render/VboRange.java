package net.optifine.render;

public class VboRange {
   private int position;
   private int size;
   public VboRange() {}
   public VboRange(int position, int size) { this.position = position; this.size = size; }
   public int getPosition() { return this.position; }
   public int getSize() { return this.size; }
   public int getPositionNext() { return this.position + this.size; }
   public void setPosition(int position) { this.position = position; }
   public void setSize(int size) { this.size = size; }
   public void setNext(VboRange next) {}
   public VboRange getNext() { return null; }
   public void setNode(Object node) {}
   public Object getNode() { return null; }
   public void updateVboSize(int vboSize) {}
}
