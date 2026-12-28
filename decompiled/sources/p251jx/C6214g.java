package p251jx;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.C9219q;
import p432rv.InterfaceC9190d;
import p488uv.AbstractC10461t;
import p565xw.AbstractC12149p;
import p565xw.C12148o;

/* JADX INFO: renamed from: jx.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6214g extends AbstractC12149p {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f27572c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractCollection f27573d;

    public /* synthetic */ C6214g(AbstractCollection abstractCollection, int i11) {
        this.f27572c = i11;
        this.f27573d = abstractCollection;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14029a(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1) {
            objArr[0] = "fromSuper";
        } else if (i11 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i11 == 1 || i11 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: b */
    public final void mo11803b(InterfaceC9190d fakeOverride) {
        switch (this.f27572c) {
            case 0:
                AbstractC6405j.m14278f(fakeOverride, "fakeOverride");
                C12148o.m21609r(fakeOverride, null);
                ((ArrayList) this.f27573d).add(fakeOverride);
                return;
            default:
                if (fakeOverride == null) {
                    m14029a(0);
                    throw null;
                }
                C12148o.m21609r(fakeOverride, null);
                ((LinkedHashSet) this.f27573d).add(fakeOverride);
                return;
        }
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: d */
    public final void mo11804d(InterfaceC9190d interfaceC9190d, InterfaceC9190d fromCurrent) {
        switch (this.f27572c) {
            case 0:
                AbstractC6405j.m14278f(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC10461t) {
                    ((AbstractC10461t) fromCurrent).m19743g1(C9219q.f38098a, interfaceC9190d);
                    return;
                }
                return;
            default:
                if (fromCurrent != null) {
                    return;
                }
                m14029a(2);
                throw null;
        }
    }
}
