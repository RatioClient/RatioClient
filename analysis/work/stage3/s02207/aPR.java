/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aln
 *  aze
 *  net.badlion.a.Wq
 *  net.badlion.a.Xl
 *  net.badlion.a.aQu
 */
package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import net.badlion.a.Wq;
import net.badlion.a.Xl;
import net.badlion.a.aQu;

public class aPR
implements Wq {
    private final aze cWa;

    public aPR(aze aze2) {
        this.cWa = aze2;
    }

    public Xl[] afH() {
        ArrayList<aQu> arrayList = new ArrayList<aQu>();
        for (int i = 0; i < this.cWa.a.a.length; ++i) {
            arrayList.add(new aQu(this.cWa.a.a[i]));
        }
        return arrayList.toArray(new Xl[0]);
    }

    public void a(Xl[] xlArray) {
        int n;
        aln aln2 = this.cWa.a;
        for (n = 0; n < xlArray.length; ++n) {
            aln2.a[n] = ((aQu)xlArray[n]).bJH();
        }
        for (n = 0; n < 4; ++n) {
            aln2.formattedText[n] = null;
            aln2.unformattedText[n] = null;
        }
    }

    public void cfr_renamed_0(int n) {
        this.cWa.a.f = n;
    }

    public int afI() {
        return this.cWa.a.f;
    }

    public void close() {
        this.cWa.m();
    }
}
