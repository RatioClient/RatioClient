/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bde
 *  net.badlion.a.XP
 *  net.badlion.a.XP$a
 *  net.badlion.client.Wrapper
 */
package net.badlion.a;
import mc.*;

import java.util.List;
import net.badlion.a.XP;
import net.badlion.client.Wrapper;

/*
 * Exception performing whole class analysis ignored.
 */
final class I
implements Runnable {
    final /* synthetic */ XP.a dn;
    final /* synthetic */ bde cfr_renamed_0;

    I(XP.a a2, bde bde2) {
        this.dn = a2;
        this.cfr_renamed_0 = bde2;
    }

    @Override
    public void run() {
        int n = XP.b((String)this.dn.getServerName(), (List)Wrapper.getInstance().getBacServers());
        if (n != -1) {
            this.cfr_renamed_0.bacCount = n;
        }
    }
}
