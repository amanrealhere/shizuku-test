package s50;

import a20.C0072c;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p193hd.C5414c;
import p227iz.C5906g;
import p227iz.C5909j;
import p513vy.AbstractC10855c;
import p513vy.C10884w;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import r50.C8871k0;
import r50.InterfaceC8870k;

/* JADX INFO: renamed from: s50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9413b implements InterfaceC8870k {

    /* JADX INFO: renamed from: c */
    public static final C10884w f38773c;

    /* JADX INFO: renamed from: a */
    public final C13107k f38774a;

    /* JADX INFO: renamed from: b */
    public final AbstractC13102g0 f38775b;

    static {
        Pattern pattern = C10884w.f43341d;
        f38773c = AbstractC10855c.m20240f("application/json; charset=UTF-8");
    }

    public C9413b(C13107k c13107k, AbstractC13102g0 abstractC13102g0) {
        this.f38774a = c13107k;
        this.f38775b = abstractC13102g0;
    }

    @Override // r50.InterfaceC8870k
    /* JADX INFO: renamed from: n */
    public final Object mo17158n(Object obj) throws IOException {
        C5906g c5906g = new C5906g();
        C5414c c5414cM22576i = this.f38774a.m22576i(new OutputStreamWriter(new C0072c(1, c5906g), StandardCharsets.UTF_8));
        this.f38775b.mo2772c(c5414cM22576i, obj);
        c5414cM22576i.close();
        C5909j content = c5906g.mo13534i(c5906g.f26512b);
        AbstractC6405j.m14278f(content, "content");
        return new C8871k0(f38773c, content);
    }
}
