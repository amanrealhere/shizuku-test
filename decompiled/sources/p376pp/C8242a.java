package p376pp;

import kotlin.jvm.internal.AbstractC6405j;
import p403qr.C8677w1;

/* JADX INFO: renamed from: pp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8242a extends AbstractC8244c {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8242a(String msg, C8677w1 c8677w1, int i11) {
        int i12 = (i11 & 2) != 0 ? 800010 : 800200;
        c8677w1 = (i11 & 4) != 0 ? null : c8677w1;
        AbstractC6405j.m14278f(msg, "msg");
        super(i12, "Authentication Error: ".concat(msg), c8677w1);
    }
}
