package mc;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

class bpx$2$1 extends URLConnection {
   private final bpx$2 this$0;
   bpx$2$1(bpx$2 var1, URL var2) {
      super(var2);
      this.this$0 = var1;
   }

   @Override
   public void connect() {
   }

   @Override
   public InputStream getInputStream() throws IOException {
      return ave.A().Q().a(this.this$0.val$localvar_getURLForSoundResource_0).b();
   }
}
