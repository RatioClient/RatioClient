package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class age {
   private aio bdr;
   private Map<String, ahH> bds;
   private List<agO> ajg;
   private agC bdt;
   private String bdu;

   public age(aio var1, Map<String, ahH> var2, List<agO> var3) {
      this.bdr = var1;
      this.bds = var2;
      this.ajg = var3;
      if (this.ajg == null) {
         this.ajg = new ArrayList<>();
      }

      if (this.bds == null) {
         this.bds = new LinkedHashMap<>();
      }

      String var4 = "";
      this.gb(var4);
      ahH var5 = this.bds.get(var4);
      if (var5 == null) {
         agC var6 = agf.bdz.aAu();
         this.a(var6);
      } else {
         this.a((agC)var5);
      }
   }

   public aio azi() {
      return this.bdr;
   }

   public Map<String, ahH> azj() {
      return this.bds;
   }

   public List<agO> azk() {
      return this.ajg;
   }

   public agC azl() {
      return this.bdt;
   }

   public void a(agC var1) {
      this.bdt = var1;

      for (ahE var3 : this.bdt.getPaths()) {
         var3.aAZ();
      }

      this.bds.put(this.bdu, var1);
   }

   public String azm() {
      return this.bdu;
   }

   public void gb(String var1) {
      this.bdu = var1;
   }

   public agC gc(String var1) {
      return (agC)this.bds.get(var1);
   }
}
