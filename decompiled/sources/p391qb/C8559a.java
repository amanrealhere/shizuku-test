package p391qb;

import ac.C0236v;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p088d9.C3977g;
import p193hd.C5414c;
import p341ob.AbstractC7837a;
import p341ob.C7843g;
import sb.C9431b;

/* JADX INFO: renamed from: qb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8559a extends AbstractC7837a {

    /* JADX INFO: renamed from: c */
    public final C0236v f36175c;

    /* JADX INFO: renamed from: d */
    public final C3977g f36176d;

    public C8559a(C3977g c3977g, C0236v c0236v) {
        super("application/json; charset=UTF-8");
        c3977g.getClass();
        this.f36176d = c3977g;
        this.f36175c = c0236v;
    }

    @Override // p475ub.InterfaceC10364y
    /* JADX INFO: renamed from: c */
    public final void mo532c(OutputStream outputStream) {
        C7843g c7843g = this.f32658a;
        Charset charsetM16589b = (c7843g == null || c7843g.m16589b() == null) ? StandardCharsets.ISO_8859_1 : c7843g.m16589b();
        this.f36176d.getClass();
        C9431b c9431b = new C9431b(new C5414c(new OutputStreamWriter(outputStream, charsetM16589b)));
        c9431b.m18592a(this.f36175c, false);
        c9431b.flush();
    }
}
