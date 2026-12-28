package nc;

import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;

/* JADX INFO: renamed from: nc.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7538r extends AbstractC7526f {

    /* JADX INFO: renamed from: e */
    public final InterfaceC8220e f31618e;

    public C7538r(C7534n c7534n, C7536p c7536p, C7532l c7532l, InterfaceC8220e interfaceC8220e) {
        super(c7534n, c7536p, null, c7532l);
        if (c7534n.f31444e != 6) {
            throw new IllegalArgumentException("bogus branchingness");
        }
        if (interfaceC8220e == null) {
            throw new NullPointerException("catches == null");
        }
        this.f31618e = interfaceC8220e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static String m16070f(InterfaceC8220e interfaceC8220e) {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append("catch");
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(" ");
            stringBuffer.append(interfaceC8220e.getType(i11).mo13896a());
        }
        return stringBuffer.toString();
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: c */
    public final void mo16053c(InterfaceC7525e interfaceC7525e) {
        interfaceC7525e.mo2262l(this);
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: d */
    public final InterfaceC8220e mo16054d() {
        return this.f31618e;
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: e */
    public final String mo16052e() {
        return m16070f(this.f31618e);
    }
}
