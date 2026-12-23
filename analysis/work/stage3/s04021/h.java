package net.badlion.a;
import mc.*;

import java.util.List;

@m
public class h extends net.badlion.a.b {
   private final List<i> boxes;
   private boolean editable = true;
   private transient boolean initialized = false;

   public h(List<i> var1, l var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      super(var2, var3, var4, var5, var6, var7, var8);
      this.boxes = var1;
      this.init();
   }

   @Override
   public f matchesIdentifier(String var1) {
      this.init();

      for (i var3 : this.boxes) {
         f var4 = var3.matchesIdentifier(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return super.matchesIdentifier(var1);
   }

   @Override
   public void handleResize(int var1, int var2) {
      this.init();
      super.handleResize(var1, var2);

      for (i var4 : this.boxes) {
         var4.handleResize(var1, var2);
      }
   }

   @Override
   public void setPosition(l var1, float var2, float var3) {
      super.setPosition(var1, var2, var3);

      for (i var5 : this.boxes) {
         var5.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
      }
   }

   @Override
   public void setSize(float var1, float var2) {
      super.setSize(var1, var2);

      for (i var4 : this.boxes) {
         var4.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
      }
   }

   @Override
   public f clone() {
      throw new UnsupportedOperationException("Grouped boxes cannot be cloned!");
   }

   public List<i> getBoxes() {
      return this.boxes;
   }

   public void setEditable(boolean var1) {
      this.editable = var1;
   }

   public boolean isEditable() {
      return this.editable;
   }

   private void init() {
      if (!this.initialized) {
         for (i var2 : this.boxes) {
            var2.setParent(this);
         }

         this.initialized = true;
      }
   }
}
