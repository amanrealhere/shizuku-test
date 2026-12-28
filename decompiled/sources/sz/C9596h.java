package sz;

import java.io.IOException;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: sz.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9596h extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final AbstractC8774n f39649a;

    /* JADX INFO: renamed from: b */
    public final C9598j f39650b;

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public C9596h(AbstractC8801w abstractC8801w) {
        AbstractC8774n abstractC8774nM18724q;
        InterfaceC8753g interfaceC8753gMo18042F;
        C9598j c9598j;
        C9598j c9598j2;
        if (abstractC8801w.size() != 2) {
            throw new IllegalArgumentException("malformed sequence");
        }
        InterfaceC8753g interfaceC8753gMo18042F2 = abstractC8801w.mo18042F(0);
        if (!(interfaceC8753gMo18042F2 instanceof C9590b) && !(interfaceC8753gMo18042F2 instanceof C9597i)) {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gMo18042F2);
            if (abstractC8801wM18046D.size() == 2) {
                this.f39649a = new C9590b(AbstractC8801w.m18046D(abstractC8801wM18046D));
            } else {
                abstractC8774nM18724q = C9597i.m18724q(abstractC8801wM18046D);
            }
            interfaceC8753gMo18042F = abstractC8801w.mo18042F(1);
            if (interfaceC8753gMo18042F instanceof C9598j) {
                c9598j2 = (C9598j) interfaceC8753gMo18042F;
            } else {
                if (interfaceC8753gMo18042F instanceof byte[]) {
                    try {
                        c9598j = new C9598j(AbstractC8792t.m18030y((byte[]) interfaceC8753gMo18042F));
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("Unable to parse integrity check details.");
                    }
                } else if (interfaceC8753gMo18042F != 0) {
                    c9598j = new C9598j(interfaceC8753gMo18042F);
                } else {
                    c9598j2 = null;
                }
                c9598j2 = c9598j;
            }
            this.f39650b = c9598j2;
        }
        abstractC8774nM18724q = (AbstractC8774n) interfaceC8753gMo18042F2;
        this.f39649a = abstractC8774nM18724q;
        interfaceC8753gMo18042F = abstractC8801w.mo18042F(1);
        if (interfaceC8753gMo18042F instanceof C9598j) {
            c9598j2 = (C9598j) interfaceC8753gMo18042F;
        } else {
            if (interfaceC8753gMo18042F instanceof byte[]) {
                c9598j = new C9598j(AbstractC8792t.m18030y((byte[]) interfaceC8753gMo18042F));
            } else if (interfaceC8753gMo18042F != 0) {
                c9598j = new C9598j(interfaceC8753gMo18042F);
            } else {
                c9598j2 = null;
            }
            c9598j2 = c9598j;
        }
        this.f39650b = c9598j2;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f39649a, this.f39650b);
    }
}
