package net.badlion.a;
import mc.*;

class uN implements net.badlion.clientcommon.util.cx<String> {
   uN(uM var1) {
      this.Py = var1;
   }

   public void av(String var1) {
      aID var2 = new aID();
      var2.requestType = aIC.SEARCH_RESOURCE_PACKS;
      var2.keyword = var1;
      uM.a(this.Py, var2);
   }
}
