package p329nx;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p358ov.C8035e;
import p432rv.InterfaceC9203i;

/* JADX INFO: renamed from: nx.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7692j implements InterfaceC7001m0 {

    /* JADX INFO: renamed from: a */
    public final EnumC7693k f32167a;

    /* JADX INFO: renamed from: b */
    public final String[] f32168b;

    /* JADX INFO: renamed from: c */
    public final String f32169c;

    public C7692j(EnumC7693k kind, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        this.f32167a = kind;
        this.f32168b = formatParams;
        String strM16216a = EnumC7684b.ERROR_TYPE.m16216a();
        String strM16247a = kind.m16247a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f32169c = String.format(strM16216a, Arrays.copyOf(new Object[]{String.format(strM16247a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        return (C8035e) C8035e.f34008f.getValue();
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        C7694l.f32170a.getClass();
        return C7694l.f32172c;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        return C7339v.f30921a;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        return C7339v.f30921a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return false;
    }

    public final String toString() {
        return this.f32169c;
    }
}
