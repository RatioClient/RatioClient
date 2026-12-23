package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Nd {
   private int id;
   private int width;
   private int height;
   private final List<Nc> attachments = new ArrayList<>();

   Nd(int var1, int var2, int var3) {
      this.id = var1;
      this.width = var2;
      this.height = var3;
   }

   public int getId() {
      return this.id;
   }

   public Nc cd(int var1) {
      return this.attachments.get(var1);
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   void a(Nc var1) {
      this.attachments.add(var1);
   }

   public void as(int var1, int var2) {
      if (this.width != var1 || this.height != var2) {
         db.jm.c(this);
         ArrayList var3 = new ArrayList<>(this.attachments);
         this.Qd();
         this.id = db.jm.Qh();
         this.width = var1;
         this.height = var2;

         for (Nc var5 : var3) {
            db.jm.a(this, var5.PZ(), var5.Qa(), var5.Qc(), var5.Qb());
         }

         db.jm.dl(false);
      }
   }

   public void Qd() {
      for (Nc var2 : this.attachments) {
         switch (var2.PZ()) {
            case TEXTURE:
               db.iW.df(var2.getId());
               break;
            case BUFFER:
            case BUFFER_MULTI_SAMPLE:
               Nf.cg(var2.getId());
         }
      }

      this.attachments.clear();
   }
}
