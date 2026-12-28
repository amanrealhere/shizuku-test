package q50;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.tensorflow.lite.EnumC7962a;
import p522w9.AbstractC11135jf;

/* JADX INFO: renamed from: q50.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8519b {

    /* JADX INFO: renamed from: a */
    public ByteBuffer f36095a;

    /* JADX INFO: renamed from: b */
    public int[] f36096b;

    /* JADX INFO: renamed from: c */
    public int f36097c = -1;

    /* JADX INFO: renamed from: d */
    public final boolean f36098d = true;

    public AbstractC8519b(int[] iArr) {
        m17621a(iArr);
    }

    /* JADX INFO: renamed from: c */
    public static int m17617c(int[] iArr) {
        AbstractC11135jf.m20433b(iArr, "Shape cannot be null.");
        int i11 = 1;
        for (int i12 : iArr) {
            i11 *= i12;
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC8519b m17618e(EnumC7962a enumC7962a) {
        int i11 = AbstractC8518a.f36094a[enumC7962a.ordinal()];
        if (i11 == 1) {
            return new C8520c();
        }
        if (i11 == 2) {
            return new C8521d();
        }
        throw new AssertionError("TensorBuffer does not support data type: " + enumC7962a);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC8519b m17619f(int[] iArr, EnumC7962a enumC7962a) {
        int i11 = AbstractC8518a.f36094a[enumC7962a.ordinal()];
        if (i11 == 1) {
            return new C8520c(iArr);
        }
        if (i11 == 2) {
            return new C8521d(iArr);
        }
        throw new AssertionError("TensorBuffer does not support data type: " + enumC7962a);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC8519b m17620g(AbstractC8519b abstractC8519b, EnumC7962a enumC7962a) {
        AbstractC11135jf.m20433b(abstractC8519b, "Cannot create a buffer from null");
        AbstractC8519b abstractC8519bM17618e = abstractC8519b.f36098d ? m17618e(enumC7962a) : m17619f(abstractC8519b.f36096b, enumC7962a);
        EnumC7962a enumC7962aMo17624h = abstractC8519b.mo17624h();
        EnumC7962a enumC7962a2 = EnumC7962a.FLOAT32;
        if (enumC7962aMo17624h == enumC7962a2 && enumC7962a == enumC7962a2) {
            abstractC8519bM17618e.mo17628l(abstractC8519b.f36096b, abstractC8519b.mo17625i());
            return abstractC8519bM17618e;
        }
        abstractC8519bM17618e.mo17629m(abstractC8519b.mo17626j(), abstractC8519b.f36096b);
        return abstractC8519bM17618e;
    }

    /* JADX INFO: renamed from: a */
    public final void m17621a(int[] iArr) {
        AbstractC11135jf.m20433b(iArr, "TensorBuffer shape cannot be null.");
        boolean z9 = true;
        if (iArr.length != 0) {
            for (int i11 : iArr) {
                if (i11 < 0) {
                    z9 = false;
                    break;
                }
            }
        }
        AbstractC11135jf.m20432a("Values in TensorBuffer shape should be non-negative.", z9);
        int iM17617c = m17617c(iArr);
        this.f36096b = (int[]) iArr.clone();
        if (this.f36097c == iM17617c) {
            return;
        }
        this.f36097c = iM17617c;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mo17627k() * iM17617c);
        this.f36095a = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
    }

    /* JADX INFO: renamed from: b */
    public final void m17622b() {
        boolean z9 = this.f36095a.limit() == mo17627k() * m17617c(this.f36096b);
        String str = String.format("The size of underlying ByteBuffer (%d) and the shape (%s) do not match. The ByteBuffer may have been changed.", Integer.valueOf(this.f36095a.limit()), Arrays.toString(this.f36096b));
        if (!z9) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m17623d() {
        if (this.f36095a.isReadOnly()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f36095a.capacity());
            byteBufferAllocateDirect.order(this.f36095a.order());
            byteBufferAllocateDirect.put(this.f36095a);
            byteBufferAllocateDirect.rewind();
            this.f36095a = byteBufferAllocateDirect;
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract EnumC7962a mo17624h();

    /* JADX INFO: renamed from: i */
    public abstract float[] mo17625i();

    /* JADX INFO: renamed from: j */
    public abstract int[] mo17626j();

    /* JADX INFO: renamed from: k */
    public abstract int mo17627k();

    /* JADX INFO: renamed from: l */
    public abstract void mo17628l(int[] iArr, float[] fArr);

    /* JADX INFO: renamed from: m */
    public abstract void mo17629m(int[] iArr, int[] iArr2);

    /* JADX INFO: renamed from: n */
    public final void m17630n(int[] iArr) {
        if (this.f36098d) {
            m17621a(iArr);
        } else {
            if (!Arrays.equals(iArr, this.f36096b)) {
                throw new IllegalArgumentException();
            }
            this.f36096b = (int[]) iArr.clone();
        }
    }

    public AbstractC8519b() {
        m17621a(new int[]{0});
    }
}
