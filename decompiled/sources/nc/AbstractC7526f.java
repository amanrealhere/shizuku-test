package nc;

import p373pc.InterfaceC8220e;
import p392qc.InterfaceC8568i;

/* JADX INFO: renamed from: nc.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7526f implements InterfaceC8568i {

    /* JADX INFO: renamed from: a */
    public final C7534n f31427a;

    /* JADX INFO: renamed from: b */
    public final C7536p f31428b;

    /* JADX INFO: renamed from: c */
    public final C7531k f31429c;

    /* JADX INFO: renamed from: d */
    public final C7532l f31430d;

    public AbstractC7526f(C7534n c7534n, C7536p c7536p, C7531k c7531k, C7532l c7532l) {
        if (c7534n == null) {
            throw new NullPointerException("opcode == null");
        }
        if (c7536p == null) {
            throw new NullPointerException("position == null");
        }
        if (c7532l == null) {
            throw new NullPointerException("sources == null");
        }
        this.f31427a = c7534n;
        this.f31428b = c7536p;
        this.f31429c = c7531k;
        this.f31430d = c7532l;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        String strMo16052e = mo16052e();
        StringBuffer stringBuffer = new StringBuffer(80);
        stringBuffer.append(this.f31428b);
        stringBuffer.append(": ");
        C7534n c7534n = this.f31427a;
        String string = c7534n.f31446g;
        if (string == null) {
            string = c7534n.toString();
        }
        stringBuffer.append(string);
        if (strMo16052e != null) {
            stringBuffer.append("(");
            stringBuffer.append(strMo16052e);
            stringBuffer.append(")");
        }
        C7531k c7531k = this.f31429c;
        if (c7531k == null) {
            stringBuffer.append(" .");
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(c7531k.m16060f(true));
        }
        stringBuffer.append(" <-");
        C7532l c7532l = this.f31430d;
        int length = c7532l.f36185b.length;
        if (length == 0) {
            stringBuffer.append(" .");
        } else {
            for (int i11 = 0; i11 < length; i11++) {
                stringBuffer.append(" ");
                stringBuffer.append(((C7531k) c7532l.m17672d(i11)).m16060f(true));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo16053c(InterfaceC7525e interfaceC7525e);

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC8220e mo16054d();

    /* JADX INFO: renamed from: e */
    public String mo16052e() {
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        String strMo16052e = mo16052e();
        StringBuffer stringBuffer = new StringBuffer(80);
        stringBuffer.append("Insn{");
        stringBuffer.append(this.f31428b);
        stringBuffer.append(' ');
        stringBuffer.append(this.f31427a);
        if (strMo16052e != null) {
            stringBuffer.append(' ');
            stringBuffer.append(strMo16052e);
        }
        stringBuffer.append(" :: ");
        C7531k c7531k = this.f31429c;
        if (c7531k != null) {
            stringBuffer.append(c7531k);
            stringBuffer.append(" <- ");
        }
        stringBuffer.append(this.f31430d);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
