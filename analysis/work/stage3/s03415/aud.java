package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class aud {
   @aBP
   private List<auc> boxes = new ArrayList<>();

   public aud kP(String var1) {
      this.boxes.add(new auc(var1));
      return this;
   }

   public aud d(String var1, aCN var2) {
      this.boxes.add(new auc(var1, var2));
      return this;
   }

   public aud a(auf var1) {
      this.boxes.add(new auc(var1));
      return this;
   }

   public aud a(auf var1, aCN var2) {
      this.boxes.add(new auc(var1, var2));
      return this;
   }

   public List<auc> getBoxes() {
      return this.boxes;
   }

   public auc bhL() {
      return this.boxes.get(this.boxes.size() - 1);
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.boxes);
   }
}
