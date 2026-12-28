package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: w9.id */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11115id {
    /* JADX INFO: renamed from: a */
    public static final long m20409a(int i11, int i12) {
        return (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) i11) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final IndexOutOfBoundsException m20410b(int i11, int i12) {
        return new IndexOutOfBoundsException(AbstractC6317a.m14167k("0 (offset) + ", " (length) > ", " (array.length)", i11, i12));
    }

    /* JADX INFO: renamed from: c */
    public static final void m20411c(int i11) {
        throw new IllegalArgumentException("Malformed code-point " + Integer.toHexString(i11) + " found");
    }

    /* JADX INFO: renamed from: d */
    public static final void m20412d(byte b9) {
        StringBuilder sb2 = new StringBuilder("Unsupported byte code, first byte is 0x");
        AbstractC12524md.m22040a(16);
        String string = Integer.toString(b9 & 255, 16);
        AbstractC6405j.m14277e(string, "toString(this, checkRadix(radix))");
        sb2.append(AbstractC12165o.m21653H(string, 2, '0'));
        throw new IllegalStateException(sb2.toString().toString());
    }
}
