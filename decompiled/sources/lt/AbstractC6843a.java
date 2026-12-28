package lt;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC10983be;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lt.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6843a {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f29794a;

    /* JADX INFO: renamed from: b */
    public int f29795b;

    /* JADX INFO: renamed from: c */
    public int f29796c;

    /* JADX INFO: renamed from: d */
    public int f29797d;

    /* JADX INFO: renamed from: e */
    public int f29798e;

    /* JADX INFO: renamed from: f */
    public final int f29799f;

    public AbstractC6843a(ByteBuffer memory) {
        AbstractC6405j.m14278f(memory, "memory");
        this.f29794a = memory;
        this.f29798e = memory.limit();
        this.f29799f = memory.limit();
    }

    /* JADX INFO: renamed from: a */
    public final void m15020a(int i11) {
        int i12 = this.f29796c;
        int i13 = i12 + i11;
        if (i11 < 0 || i13 > this.f29798e) {
            AbstractC10983be.m20343a(i11, this.f29798e - i12);
            throw null;
        }
        this.f29796c = i13;
    }

    /* JADX INFO: renamed from: b */
    public final void m15021b(int i11) {
        int i12 = this.f29798e;
        int i13 = this.f29796c;
        if (i11 < i13) {
            AbstractC10983be.m20343a(i11 - i13, i12 - i13);
            throw null;
        }
        if (i11 < i12) {
            this.f29796c = i11;
        } else if (i11 == i12) {
            this.f29796c = i11;
        } else {
            AbstractC10983be.m20343a(i11 - i13, i12 - i13);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m15022c(int i11) {
        if (i11 == 0) {
            return;
        }
        int i12 = this.f29795b;
        int i13 = i12 + i11;
        if (i11 < 0 || i13 > this.f29796c) {
            AbstractC10983be.m20344b(i11, this.f29796c - i12);
            throw null;
        }
        this.f29795b = i13;
    }

    /* JADX INFO: renamed from: d */
    public final byte m15023d() {
        int i11 = this.f29795b;
        if (i11 == this.f29796c) {
            throw new EOFException("No readable bytes available.");
        }
        this.f29795b = i11 + 1;
        return this.f29794a.get(i11);
    }

    /* JADX INFO: renamed from: e */
    public final void m15024e(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "newReadPosition shouldn't be negative: ").toString());
        }
        if (i11 > this.f29795b) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "newReadPosition shouldn't be ahead of the read position: ", " > ");
            sbM19444j.append(this.f29795b);
            throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
        this.f29795b = i11;
        if (this.f29797d > i11) {
            this.f29797d = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m15025f() {
        int i11 = this.f29799f;
        int i12 = i11 - 8;
        int i13 = this.f29796c;
        if (i12 >= i13) {
            this.f29798e = i12;
            return;
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "End gap 8 is too big: capacity is "));
        }
        if (i12 < this.f29797d) {
            throw new IllegalArgumentException(AbstractC6317a.m14169m(new StringBuilder("End gap 8 is too big: there are already "), this.f29797d, " bytes reserved in the beginning"));
        }
        if (this.f29795b == i13) {
            this.f29798e = i12;
            this.f29795b = i12;
            this.f29796c = i12;
        } else {
            throw new IllegalArgumentException("Unable to reserve end gap 8: there are already " + (this.f29796c - this.f29795b) + " content bytes at offset " + this.f29795b);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Buffer[0x");
        int iHashCode = hashCode();
        AbstractC12524md.m22040a(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC6405j.m14277e(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        sb2.append("](");
        sb2.append(this.f29796c - this.f29795b);
        sb2.append(" used, ");
        sb2.append(this.f29798e - this.f29796c);
        sb2.append(" free, ");
        int i11 = this.f29797d;
        int i12 = this.f29798e;
        int i13 = this.f29799f;
        sb2.append((i13 - i12) + i11);
        sb2.append(" reserved of ");
        return AbstractC0073a.m166r(sb2, i13, ')');
    }
}
