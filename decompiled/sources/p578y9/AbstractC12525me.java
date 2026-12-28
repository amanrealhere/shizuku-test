package p578y9;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p271kx.C6442b;
import p271kx.C6452l;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7013s0;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.C7011r0;
import p295lx.C7016u;
import p295lx.C7026z;
import p295lx.EnumC6981c1;
import p432rv.InterfaceC9224s0;
import p488uv.C10454p0;
import p596yw.C12893a;
import p596yw.C12895c;

/* JADX INFO: renamed from: y9.me */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12525me {
    /* JADX INFO: renamed from: a */
    public static final AbstractC7007p0 m22043a(AbstractC7007p0 abstractC7007p0, InterfaceC9224s0 interfaceC9224s0) {
        if (interfaceC9224s0 == null || abstractC7007p0.mo15189a() == EnumC6981c1.INVARIANT) {
            return abstractC7007p0;
        }
        if (interfaceC9224s0.mo18457G() != abstractC7007p0.mo15189a()) {
            C12895c c12895c = new C12895c(abstractC7007p0);
            C6993i0.f30074b.getClass();
            return new C6989g0(new C12893a(abstractC7007p0, c12895c, false, C6993i0.f30075c));
        }
        if (!abstractC7007p0.mo15191c()) {
            return new C6989g0(abstractC7007p0.mo15190b());
        }
        C6442b NO_LOCKS = C6452l.f28237e;
        AbstractC6405j.m14277e(NO_LOCKS, "NO_LOCKS");
        return new C6989g0(new C7026z(NO_LOCKS, new C10454p0(2, abstractC7007p0)));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7013s0 m22044b(AbstractC7013s0 abstractC7013s0) {
        if (!(abstractC7013s0 instanceof C7016u)) {
            return new C7011r0(abstractC7013s0, 1);
        }
        C7016u c7016u = (C7016u) abstractC7013s0;
        InterfaceC9224s0[] interfaceC9224s0Arr = c7016u.f30109b;
        ArrayList<Pair> arrayListM15684R = AbstractC7329l.m15684R(c7016u.f30110c, interfaceC9224s0Arr);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15684R, 10));
        for (Pair pair : arrayListM15684R) {
            arrayList.add(m22043a((AbstractC7007p0) pair.f28131a, (InterfaceC9224s0) pair.f28132b));
        }
        return new C7016u(interfaceC9224s0Arr, (AbstractC7007p0[]) arrayList.toArray(new AbstractC7007p0[0]), true);
    }
}
