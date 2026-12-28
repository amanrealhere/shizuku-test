package sv;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p086d7.C3950h;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: sv.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9544j implements InterfaceC9536b {

    /* JADX INFO: renamed from: a */
    public final AbstractC8039i f39179a;

    /* JADX INFO: renamed from: b */
    public final C10470c f39180b;

    /* JADX INFO: renamed from: c */
    public final Map f39181c;

    /* JADX INFO: renamed from: d */
    public final Object f39182d;

    public C9544j(AbstractC8039i builtIns, C10470c fqName, Map map) {
        AbstractC6405j.m14278f(builtIns, "builtIns");
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f39179a = builtIns;
        this.f39180b = fqName;
        this.f39181c = map;
        this.f39182d = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(26, this));
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: a */
    public final C10470c mo12356a() {
        return this.f39180b;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        return this.f39181c;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // sv.InterfaceC9536b
    public final AbstractC7022x getType() {
        Object value = this.f39182d.getValue();
        AbstractC6405j.m14277e(value, "getValue(...)");
        return (AbstractC7022x) value;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo12358o() {
        return InterfaceC9216o0.f38079L0;
    }
}
