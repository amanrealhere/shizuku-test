package p429rq;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: rq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8971c extends C8969a {

    /* JADX INFO: renamed from: a */
    public final byte[] f37292a;

    /* JADX INFO: renamed from: b */
    public final byte[] f37293b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8971c(byte[] bArr, byte[] calculatedRoot) {
        super("calculated root does not match expected root");
        AbstractC6405j.m14278f(calculatedRoot, "calculatedRoot");
        this.f37292a = bArr;
        this.f37293b = calculatedRoot;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String string = Arrays.toString(this.f37292a);
        AbstractC6405j.m14277e(string, "toString(...)");
        String string2 = Arrays.toString(this.f37293b);
        AbstractC6405j.m14277e(string2, "toString(...)");
        StringBuilder sb2 = new StringBuilder("RootMismatchException(expected=");
        sb2.append(string);
        sb2.append(", calculated=");
        return AbstractC0073a.m167s(sb2, string2, ")");
    }
}
