package mc;
import paulscode.sound.SoundSystemConfig;

class bpx$1 implements Runnable {
   private final bpx this$0;
   bpx$1(bpx var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      SoundSystemConfig.setLogger(new bpx$1$1(this));
      bpx.a(this.this$0, this.this$0.new a(null));
      bpx.a(this.this$0, true);
      bpx.b(this.this$0).setMasterVolume(bpx.a(this.this$0).a(bpg.a));
      bpx.g().info(bpx.h(), "Sound engine started");
   }
}
