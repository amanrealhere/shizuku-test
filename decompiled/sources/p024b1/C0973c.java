package p024b1;

import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0973c {

    /* JADX INFO: renamed from: a */
    public int f4101a = 0;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRef(element = ");
        sb2.append(this.f4101a);
        sb2.append(")@");
        int iHashCode = hashCode();
        AbstractC12524md.m22040a(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC6405j.m14277e(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        return sb2.toString();
    }
}
