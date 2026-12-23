package net.badlion.a;
import mc.*;

class hp implements At.a {
   hp(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      afR var1 = hm.d(this.Ap);
      if (var1.isRecording()) {
         var1.stopRecording();
      } else {
         var1.startRecording();
      }

      db.getInstance().fI().m(hm.class);
   }
}
