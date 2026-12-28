package p421rb;

import java.io.IOException;
import p088d9.C3977g;
import p475ub.C10358s;
import p609zb.AbstractC13087n;

/* JADX INFO: renamed from: rb.a */
/* JADX INFO: loaded from: classes.dex */
public class C8940a extends C10358s {

    /* JADX INFO: renamed from: c */
    public C3977g f37232c;

    @Override // p475ub.C10358s, java.util.AbstractMap
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C8940a clone() {
        return (C8940a) super.clone();
    }

    @Override // p475ub.C10358s
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C8940a mo18237c(Object obj, String str) {
        super.mo18237c(str, obj);
        return this;
    }

    @Override // p475ub.C10358s, java.util.AbstractMap
    public final String toString() {
        if (this.f37232c == null) {
            return super.toString();
        }
        try {
            return C3977g.m11417k(this).toString("UTF-8");
        } catch (IOException e2) {
            AbstractC13087n.m22561a(e2);
            throw new RuntimeException(e2);
        }
    }
}
