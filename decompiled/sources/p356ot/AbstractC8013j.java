package p356ot;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: ot.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8013j {

    /* JADX INFO: renamed from: a */
    public final boolean f33937a;

    /* JADX INFO: renamed from: b */
    public final EnumC8019p f33938b;

    /* JADX INFO: renamed from: c */
    public final byte[] f33939c;

    /* JADX INFO: renamed from: d */
    public final boolean f33940d;

    /* JADX INFO: renamed from: e */
    public final boolean f33941e;

    /* JADX INFO: renamed from: f */
    public final boolean f33942f;

    /* JADX INFO: renamed from: g */
    public final ByteBuffer f33943g;

    public AbstractC8013j(boolean z9, EnumC8019p enumC8019p, byte[] bArr, boolean z11, boolean z12, boolean z13) {
        this.f33937a = z9;
        this.f33938b = enumC8019p;
        this.f33939c = bArr;
        this.f33940d = z11;
        this.f33941e = z12;
        this.f33942f = z13;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        AbstractC6405j.m14277e(byteBufferWrap, "wrap(data)");
        this.f33943g = byteBufferWrap;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame ");
        sb2.append(this.f33938b);
        sb2.append(" (fin=");
        sb2.append(this.f33937a);
        sb2.append(", buffer len = ");
        return AbstractC0073a.m166r(sb2, this.f33939c.length, ')');
    }
}
