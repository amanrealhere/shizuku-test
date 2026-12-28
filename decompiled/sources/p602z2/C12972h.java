package p602z2;

import p236j7.C6108b;

/* JADX INFO: renamed from: z2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12972h {

    /* JADX INFO: renamed from: a */
    public Object f47973a;

    /* JADX INFO: renamed from: b */
    public C12975k f47974b;

    /* JADX INFO: renamed from: c */
    public C12977m f47975c;

    /* JADX INFO: renamed from: d */
    public boolean f47976d;

    /* JADX INFO: renamed from: a */
    public final void m22514a(Object obj) {
        this.f47976d = true;
        C12975k c12975k = this.f47974b;
        if (c12975k != null) {
            C12974j c12974j = c12975k.f47979b;
            c12974j.getClass();
            if (obj == null) {
                obj = AbstractC12971g.f47969s;
            }
            if (AbstractC12971g.f47968f.mo22216b(c12974j, null, obj)) {
                AbstractC12971g.m22506b(c12974j);
                this.f47973a = null;
                this.f47974b = null;
                this.f47975c = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22515b(Throwable th2) {
        this.f47976d = true;
        C12975k c12975k = this.f47974b;
        if (c12975k == null || !c12975k.f47979b.m22513h(th2)) {
            return;
        }
        this.f47973a = null;
        this.f47974b = null;
        this.f47975c = null;
    }

    public final void finalize() {
        C12977m c12977m;
        C12975k c12975k = this.f47974b;
        if (c12975k != null) {
            C12974j c12974j = c12975k.f47979b;
            if (!c12974j.isDone()) {
                c12974j.m22513h(new C6108b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f47973a, 2));
            }
        }
        if (this.f47976d || (c12977m = this.f47975c) == null) {
            return;
        }
        c12977m.m22516i(null);
    }
}
