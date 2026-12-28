package p376pp;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: pp.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8247f extends AbstractC8244c {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8247f(String msg, int i11) {
        int i12 = (i11 & 2) != 0 ? 800001 : 800200;
        AbstractC6405j.m14278f(msg, "msg");
        super(i12, "Policy Error: ".concat(msg), null);
    }
}
