package net.badlion.a;
import mc.*;

class hB implements At.a {
   hB(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      afR var1 = hm.d(this.Ap);
      if (var1.isRecording()) {
         var1.stopRecording();
         hm.e(this.Ap).cA(LC.b("Start Recording"));
      } else {
         var1.startRecording();
         hm.e(this.Ap).cA(LC.b("Stop Recording"));
      }
   }
}
