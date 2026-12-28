package p158fw;

import java.util.Collection;
import java.util.LinkedHashSet;
import p106dy.C4075x;
import p202hx.InterfaceC5504o;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9190d;
import p565xw.AbstractC12149p;
import p565xw.C12148o;

/* JADX INFO: renamed from: fw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4895a extends AbstractC12149p {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC5504o f23328c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LinkedHashSet f23329d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f23330e;

    public C4895a(InterfaceC5504o interfaceC5504o, LinkedHashSet linkedHashSet, boolean z9) {
        this.f23328c = interfaceC5504o;
        this.f23329d = linkedHashSet;
        this.f23330e = z9;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12354a(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1) {
            objArr[0] = "fromSuper";
        } else if (i11 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i11 == 3) {
            objArr[0] = "member";
        } else if (i11 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i11 == 1 || i11 == 2) {
            objArr[2] = "conflict";
        } else if (i11 == 3 || i11 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: b */
    public final void mo11803b(InterfaceC9190d interfaceC9190d) {
        if (interfaceC9190d == null) {
            m12354a(0);
            throw null;
        }
        C12148o.m21609r(interfaceC9190d, new C4075x(4, this));
        this.f23329d.add(interfaceC9190d);
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: d */
    public final void mo11804d(InterfaceC9190d interfaceC9190d, InterfaceC9190d interfaceC9190d2) {
        if (interfaceC9190d2 != null) {
            return;
        }
        m12354a(2);
        throw null;
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: p */
    public final void mo12355p(InterfaceC9190d interfaceC9190d, Collection collection) {
        if (interfaceC9190d == null) {
            m12354a(3);
            throw null;
        }
        if (!this.f23330e || interfaceC9190d.mo16238f() == EnumC9187c.FAKE_OVERRIDE) {
            interfaceC9190d.mo16219p0(collection);
        }
    }
}
