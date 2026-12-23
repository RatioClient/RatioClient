package net.badlion.a;
import mc.*;

class uO implements net.badlion.clientcommon.util.cx<String> {
   uO(uM var1) {
      this.Py = var1;
   }

   public void av(String var1) {
      aID var2 = new aID();
      var2.requestType = aIC.GET_RESOURCE_PACKS_BY_CATEGORY;
      var2.category = var1;
      uM.a(this.Py, var1);
      uM.a(this.Py, var2);
   }
}
