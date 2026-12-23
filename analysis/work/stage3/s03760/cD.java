/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ave
 *  b
 *  bml
 *  c
 *  e
 *  net.badlion.a.WJ
 *  net.badlion.a.cC
 *  net.badlion.a.cE
 *  net.badlion.a.cv
 */
package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.concurrent.Callable;
import net.badlion.a.WJ;
import net.badlion.a.cC;
import net.badlion.a.cE;
import net.badlion.a.cv;

/*
 * Exception performing whole class analysis ignored.
 */
class cD
implements Runnable {
    final /* synthetic */ cv cfr_renamed_0;
    final /* synthetic */ WJ ig;
    final /* synthetic */ cC ih;

    cD(cC cC2, cv cv2, WJ wJ) {
        this.ih = cC2;
        this.cfr_renamed_0 = cv2;
        this.ig = wJ;
    }

    @Override
    public void run() {
        try {
            this.cfr_renamed_0.c(ave.A().Q());
        }
        catch (IOException iOException) {
            cC.access$000().warn("Failed to load texture: " + this.ig, (Throwable)iOException);
            this.cfr_renamed_0.M(bml.a.b());
            cC.a((cC)this.ih).put(this.ig, this.cfr_renamed_0);
        }
        catch (Throwable throwable) {
            b b2 = b.a((Throwable)throwable, (String)"Registering texture");
            c c2 = b2.a("Resource location being registered");
            c2.a("Resource location", (Object)this.ig);
            cv cv2 = this.cfr_renamed_0;
            c2.a("Texture object class", (Callable)new cE(this, cv2));
            throw new e(b2);
        }
    }
}
