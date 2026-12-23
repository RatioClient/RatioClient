/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.clientcommon.util.cx
 *  net.badlion.clientcommon.util.t
 *  net.badlion.clientcommon.util.t$a
 *  net.badlion.clientcommon.util.t$b
 */
package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.t;

/*
 * Exception performing whole class analysis ignored.
 */
final class u
implements Runnable {
    final /* synthetic */ int cDk;
    final /* synthetic */ cx cDl;
    final /* synthetic */ String Lg;

    u(int n, cx cx2, String string) {
        this.cDk = n;
        this.cDl = cx2;
        this.Lg = string;
    }

    @Override
    public void run() {
        int n = 1;
        while (true) {
            if (n >= this.cDk) {
                this.cDl.update((Object)new t.a(t.b.MAX_ATTEMPTS));
                return;
            }
            try {
                String string = t.mi((String)this.Lg);
                if (string != null) {
                    this.cDl.update((Object)new t.a(string));
                    t.eR().debug("[AssetUtil] Fetched after " + n + " attempts on: " + this.Lg);
                    return;
                }
                t.eR().debug("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + n);
            }
            catch (Exception exception) {
                t.eR().error("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + n, (Throwable)exception);
            }
            finally {
                ++n;
            }
            try {
                Thread.sleep((long)t.cfr_renamed_0((int)n) * 1000L);
            }
            catch (InterruptedException interruptedException) {
                this.cDl.update((Object)new t.a(t.b.INTERRUPTED));
                return;
            }
        }
    }
}
