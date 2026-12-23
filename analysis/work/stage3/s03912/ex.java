package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

@aBN
public class ex {
   public String name = "";
   public String primaryMesh = "";
   public float scale = 1.0F;
   public float scaleGui = 1.0F;
   public float scaleItems = 1.0F;
   public boolean renderHeldItems = true;
   public Map<String, net.badlion.a.ey> leftHands = new HashMap<>();
   public Map<String, net.badlion.a.ey> rightHands = new HashMap<>();
   public String head = "head";
   public Map<String, net.badlion.a.eq> meshes = new HashMap<>();

   public void a(net.badlion.a.ex var1) {
      this.name = var1.name;
      this.primaryMesh = var1.primaryMesh;
      this.scale = var1.scale;
      this.scaleGui = var1.scaleGui;
      this.scaleItems = var1.scaleItems;
      this.renderHeldItems = var1.renderHeldItems;
      this.head = var1.head;
      this.leftHands.clear();
      this.rightHands.clear();
      this.meshes.clear();

      for (Entry var3 : var1.leftHands.entrySet()) {
         this.leftHands.put((String)var3.getKey(), ((net.badlion.a.ey)var3.getValue()).kd());
      }

      for (Entry var6 : var1.rightHands.entrySet()) {
         this.rightHands.put((String)var6.getKey(), ((net.badlion.a.ey)var6.getValue()).kd());
      }

      for (Entry var7 : var1.meshes.entrySet()) {
         this.meshes.put((String)var7.getKey(), ((net.badlion.a.eq)var7.getValue()).kc());
      }
   }
}
