package p513vy;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.InterfaceC5907h;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: vy.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C10877p extends AbstractC10860e0 {

    /* JADX INFO: renamed from: c */
    public static final C10884w f43311c;

    /* JADX INFO: renamed from: a */
    public final List f43312a;

    /* JADX INFO: renamed from: b */
    public final List f43313b;

    static {
        Pattern pattern = C10884w.f43341d;
        f43311c = AbstractC10855c.m20240f("application/x-www-form-urlencoded");
    }

    public C10877p(ArrayList encodedNames, ArrayList encodedValues) {
        AbstractC6405j.m14278f(encodedNames, "encodedNames");
        AbstractC6405j.m14278f(encodedValues, "encodedValues");
        this.f43312a = AbstractC11571b.m20844x(encodedNames);
        this.f43313b = AbstractC11571b.m20844x(encodedValues);
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: a */
    public final long mo18140a() {
        return m20258h(null, true);
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: d */
    public final C10884w mo13987d() {
        return f43311c;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: e */
    public final void mo13988e(InterfaceC5907h interfaceC5907h) throws EOFException {
        m20258h(interfaceC5907h, false);
    }

    /* JADX INFO: renamed from: h */
    public final long m20258h(InterfaceC5907h interfaceC5907h, boolean z9) throws EOFException {
        C5906g c5906gMo13525b;
        if (z9) {
            c5906gMo13525b = new C5906g();
        } else {
            AbstractC6405j.m14275c(interfaceC5907h);
            c5906gMo13525b = interfaceC5907h.mo13525b();
        }
        List list = this.f43312a;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c5906gMo13525b.m13524a0(38);
            }
            c5906gMo13525b.m13537k0((String) list.get(i11));
            c5906gMo13525b.m13524a0(61);
            c5906gMo13525b.m13537k0((String) this.f43313b.get(i11));
        }
        if (!z9) {
            return 0L;
        }
        long j11 = c5906gMo13525b.f26512b;
        c5906gMo13525b.m13523a();
        return j11;
    }
}
