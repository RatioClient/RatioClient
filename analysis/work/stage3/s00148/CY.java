package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CY extends zu<CY> {
   private final List<Da> abQ = new ArrayList<>();
   private final List<zu<?>> abR = new ArrayList<>();
   private CY.a abS;
   private CY.a abT;
   private CY.a abU;
   private CY.a abV;
   private CY.a abW;
   private boolean abX = true;
   private boolean abY = true;
   private boolean isDragging;

   public CY() {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION, Kc.CURSOR_TYPE});
   }

   @Override
   public void e(yM var1, boolean var2) {
      if (!this.isRegistered()) {
         var1.zG().a(this);
      }

      super.e(var1, var2);
   }

   @Override
   public void an(boolean var1) {
      if (this.isRegistered()) {
         this.Hv.zG().b(this);
      }

      super.an(var1);
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      CZ var5 = this.Hv.zG();
      if (var4 == Kd.a.DRAG && var5.Dl() == null && var3 == 0 && this.H(var1, var2)) {
         for (Da var7 : this.abQ) {
            if (var7.Do() && var7.H(var1, var2)) {
               if (this.abS != null) {
                  boolean var8 = this.abS.onMove(var7, null, null);
                  if (!var8) {
                     break;
                  }
               }

               var5.e(var7);
               var5.aU(var1 - (int)var7.BP().getX());
               var5.aV(var2 - (int)var7.BP().getY());
               this.isDragging = true;
               break;
            }
         }
      } else {
         this.isDragging = false;
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) && this.isDragging ? gG.a.MOVE_DROP : null;
   }

   public void c(Da var1, Da var2) {
      if (this.abX) {
         if (var2.Dp()) {
            int var3 = this.abQ.indexOf(var1);
            int var4 = this.abQ.indexOf(var2);
            if ((!var2.Dq() || var4 != 0) && (!var2.Dr() || var4 != this.abQ.size() - 1)) {
               boolean var5 = var1.Du() == var2.Du();
               int var6 = -1;
               if (var3 > var4 && var4 - 1 >= 0) {
                  var6 = var4 - 1;
               } else if (var3 < var4 && var4 + 1 < this.abQ.size()) {
                  var6 = var4 + 1;
               }

               boolean var7 = var6 == -1 || this.abQ.get(var6).Du() == var1.Du();
               if (var5 || var7) {
                  if (var4 >= 0) {
                     if (this.abT != null && !this.abT.onMove(var1, var4 == 0 ? null : var2, this)) {
                        return;
                     }

                     this.abQ.remove(var1);
                     this.abQ.add(var4, var1);
                     this.b(var1);
                  }
               }
            }
         }
      }
   }

   public void a(Da var1) {
      if (this.abX) {
         if (this.abQ.isEmpty() || !this.abQ.get(this.abQ.size() - 1).Dr()) {
            if (this.abT == null || this.abT.onMove(var1, null, this)) {
               this.abQ.remove(var1);
               this.abQ.add(var1);
               this.b(var1);
            }
         }
      }
   }

   public void refresh() {
      this.getChildren().clear();

      for (Da var2 : this.abQ) {
         super.y(var2.BP());
      }

      for (zu var4 : this.abR) {
         super.y(var4);
      }
   }

   private void b(Da var1) {
      this.refresh();
      if (var1 != null) {
         float var2 = var1.BP().x;
         float var3 = var1.BP().y;
         this.De();
         float var4 = var2 - var1.BP().nt();
         float var5 = var3 - var1.BP().nu();
         var1.BP().w(var4, var5);
      } else {
         this.De();
      }
   }

   private void De() {
      Object var1 = this;
      if (this.Bd() != null) {
         var1 = this.Bd();
      }

      if (var1 instanceof net.badlion.a.zw) {
         var1 = ((zu)var1).Bd();
      }

      ((zu)var1).bm(true);
   }

   public int c(Da var1) {
      return this.abQ.indexOf(var1);
   }

   public List<Da> Df() {
      return this.abQ;
   }

   public CY d(Da var1) {
      this.abQ.add(var1);
      var1.e(this);
      super.y(var1.BP());
      return this;
   }

   public CY a(int var1, Da var2) {
      this.abQ.add(var1, var2);
      var2.e(this);
      return this;
   }

   public CY a(Da... var1) {
      for (Da var5 : var1) {
         this.d(var5);
      }

      return this;
   }

   public CY o(Collection<Da> var1) {
      for (Da var3 : var1) {
         this.d(var3);
      }

      return this;
   }

   public CY a(CY.a var1) {
      this.abS = var1;
      return this;
   }

   public CY b(CY.a var1) {
      this.abT = var1;
      return this;
   }

   public CY.a Dg() {
      return this.abT;
   }

   public CY c(CY.a var1) {
      this.abU = var1;
      return this;
   }

   public CY.a Dh() {
      return this.abU;
   }

   public CY d(CY.a var1) {
      this.abV = var1;
      return this;
   }

   public CY.a Di() {
      return this.abV;
   }

   public CY e(CY.a var1) {
      this.abW = var1;
      return this;
   }

   public CY.a Dj() {
      return this.abW;
   }

   public CY C(zu<?> var1) {
      throw new IllegalStateException("Please use DragDropElement#addSegment to add segments to the container!");
   }

   public CY c(int var1, zu<?> var2) {
      throw new IllegalStateException("Please use DragDropElement#addSegment to add segments to the container!");
   }

   public CY D(zu<?> var1) {
      this.abR.add(var1);
      super.y(var1);
      return this;
   }

   public boolean Dk() {
      return this.abY;
   }

   public CY bR(boolean var1) {
      this.abY = var1;
      return this;
   }

   public CY bS(boolean var1) {
      this.abX = var1;
      return this;
   }

   public interface a {
      boolean onMove(Da var1, Da var2, CY var3);
   }
}
