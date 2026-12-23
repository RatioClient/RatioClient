package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;

public class apd {
   private final String title;
   private final List<String> dH = new LinkedList<>();
   private List<ape> aaB = new LinkedList<>();

   public apd(String var1) {
      this.title = var1;
   }

   public void iy(String var1) {
      this.dH.add(var1);
   }

   public void a(ape var1) {
      this.aaB.add(var1);
   }

   public int size() {
      return this.dH.size() + 1;
   }

   public String getTitle() {
      return this.title;
   }

   public List<String> aSy() {
      return this.dH;
   }

   public List<ape> aMh() {
      return this.aaB;
   }

   public void ao(List<ape> var1) {
      this.aaB = var1;
   }
}
