package p154fs;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import p004a3.C0079g;
import p077ct.C3540a;
import p104dv.AbstractC4040a;
import p268kt.AbstractC6436a;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: fs.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C4878x {

    /* JADX INFO: renamed from: d */
    public static final C4841a f23290d = new C4841a(3);

    /* JADX INFO: renamed from: e */
    public static final C3540a f23291e = new C3540a("HttpPlainText");

    /* JADX INFO: renamed from: a */
    public final Charset f23292a;

    /* JADX INFO: renamed from: b */
    public final Charset f23293b;

    /* JADX INFO: renamed from: c */
    public final String f23294c;

    public C4878x(Set charsets, Map charsetQuality, Charset responseCharsetFallback) {
        AbstractC6405j.m14278f(charsets, "charsets");
        AbstractC6405j.m14278f(charsetQuality, "charsetQuality");
        AbstractC6405j.m14278f(responseCharsetFallback, "responseCharsetFallback");
        this.f23292a = responseCharsetFallback;
        List<Pair> listM15754p0 = AbstractC7332o.m15754p0(AbstractC7313b0.m15643j(charsetQuality), new C0079g(8));
        ArrayList arrayList = new ArrayList();
        for (Object obj : charsets) {
            if (!charsetQuality.containsKey((Charset) obj)) {
                arrayList.add(obj);
            }
        }
        List<Charset> listM15754p1 = AbstractC7332o.m15754p0(arrayList, new C0079g(7));
        StringBuilder sb2 = new StringBuilder();
        for (Charset charset : listM15754p1) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(AbstractC6436a.m14323d(charset));
        }
        for (Pair pair : listM15754p0) {
            Charset charset2 = (Charset) pair.f28131a;
            float fFloatValue = ((Number) pair.f28132b).floatValue();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            double d11 = fFloatValue;
            if (0.0d > d11 || d11 > 1.0d) {
                throw new IllegalStateException("Check failed.");
            }
            sb2.append(AbstractC6436a.m14323d(charset2) + ";q=" + (((double) AbstractC4040a.m11465b(100 * fFloatValue)) / 100.0d));
        }
        if (sb2.length() == 0) {
            sb2.append(AbstractC6436a.m14323d(this.f23292a));
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        this.f23294c = string;
        Charset charset3 = (Charset) AbstractC7332o.m15722J(listM15754p1);
        if (charset3 == null) {
            Pair pair2 = (Pair) AbstractC7332o.m15722J(listM15754p0);
            charset3 = pair2 != null ? (Charset) pair2.f28131a : null;
            if (charset3 == null) {
                charset3 = AbstractC12151a.f46090a;
            }
        }
        this.f23293b = charset3;
    }
}
