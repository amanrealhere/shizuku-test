package p240jc;

import nc.C7532l;
import nc.C7536p;
import p392qc.C8561b;
import p522w9.AbstractC11374wb;

/* JADX INFO: renamed from: jc.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6134k extends AbstractC6130g {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27423e = 0;

    public /* synthetic */ AbstractC6134k(C6132i c6132i, C7536p c7536p, C7532l c7532l) {
        super(c6132i, c7536p, c7532l);
    }

    /* JADX INFO: renamed from: k */
    private final void m13917k(C8561b c8561b) {
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: b */
    public final int mo13908b() {
        switch (this.f27423e) {
            case 0:
                return this.f27250b.f27257d.mo14215d();
            default:
                return 0;
        }
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: e */
    public String mo13901e() {
        C6132i c6132i = this.f27250b;
        AbstractC11374wb abstractC11374wb = c6132i.f27257d;
        abstractC11374wb.getClass();
        String strM13915a = c6132i.m13915a();
        String strMo14217i = abstractC11374wb.mo14217i(this);
        String strMo14218j = abstractC11374wb.mo14218j(this);
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(strM13915a);
        if (strMo14217i.length() != 0) {
            sb2.append(' ');
            sb2.append(strMo14217i);
        }
        if (strMo14218j.length() != 0) {
            sb2.append(" // ");
            sb2.append(strMo14218j);
        }
        return sb2.toString();
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: g */
    public AbstractC6130g mo13903g(C6132i c6132i) {
        throw new RuntimeException("unsupported");
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: h */
    public AbstractC6130g mo13911h(int i11) {
        switch (this.f27423e) {
            case 0:
                break;
        }
        return mo13902i(this.f27252d.m16065k(i11));
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: j */
    public final void mo13912j(C8561b c8561b) {
        switch (this.f27423e) {
            case 0:
                this.f27250b.f27257d.mo14220v(c8561b, this);
                break;
        }
    }

    public AbstractC6134k(C7536p c7536p) {
        super(AbstractC6133j.f27341b, c7536p, C7532l.f31437c);
    }
}
