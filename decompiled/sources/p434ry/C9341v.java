package p434ry;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p578y9.AbstractC12543ne;
import p597yx.AbstractC12897b;
import p597yx.C12896a;
import p597yx.EnumC12898c;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9341v implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9341v f38351a = new C9341v();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38352b = new C9298g1("kotlin.time.Duration", C8352e.f35392j);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        int i11 = C12896a.f47662d;
        String value = interfaceC8733c.mo17914o();
        AbstractC6405j.m14278f(value, "value");
        try {
            return new C12896a(AbstractC12543ne.m22066a(value));
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("Invalid ISO duration string format: '", value, "'."), e2);
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38352b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        long j11;
        long j12 = ((C12896a) obj).f47663a;
        int i11 = C12896a.f47662d;
        StringBuilder sb2 = new StringBuilder();
        if (j12 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        boolean z9 = true;
        if (j12 < 0) {
            j11 = ((-(j12 >> 1)) << 1) + ((long) (((int) j12) & 1));
            int i12 = AbstractC12897b.f47664a;
        } else {
            j11 = j12;
        }
        long jM22382f = C12896a.m22382f(j11, EnumC12898c.HOURS);
        int iM22382f = C12896a.m22380d(j11) ? 0 : (int) (C12896a.m22382f(j11, EnumC12898c.MINUTES) % ((long) 60));
        int iM22382f2 = C12896a.m22380d(j11) ? 0 : (int) (C12896a.m22382f(j11, EnumC12898c.SECONDS) % ((long) 60));
        int iM22379c = C12896a.m22379c(j11);
        if (C12896a.m22380d(j12)) {
            jM22382f = 9999999999999L;
        }
        boolean z11 = jM22382f != 0;
        boolean z12 = (iM22382f2 == 0 && iM22379c == 0) ? false : true;
        if (iM22382f == 0 && (!z12 || !z11)) {
            z9 = false;
        }
        if (z11) {
            sb2.append(jM22382f);
            sb2.append('H');
        }
        if (z9) {
            sb2.append(iM22382f);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z9)) {
            C12896a.m22378b(sb2, iM22382f2, iM22379c, 9, "S", true);
        }
        interfaceC8734d.mo17922C(sb2.toString());
    }
}
