package p376pp;

import kotlin.jvm.internal.AbstractC6405j;
import p403qr.C8677w1;

/* JADX INFO: renamed from: pp.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8249h extends AbstractC8244c {
    public /* synthetic */ C8249h(String str, int i11, C8677w1 c8677w1, int i12) {
        this((i12 & 2) != 0 ? 800007 : i11, str, (i12 & 4) != 0 ? null : c8677w1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8249h(int i11, String msg, Throwable th2) {
        super(i11, "Token Error: ".concat(msg), th2);
        AbstractC6405j.m14278f(msg, "msg");
    }
}
