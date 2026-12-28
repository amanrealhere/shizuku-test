package sy;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p434ry.C9286d0;
import p434ry.C9325p1;
import p545x9.AbstractC11768j6;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C9587y implements InterfaceC8354g {

    /* JADX INFO: renamed from: b */
    public static final C9587y f39310b = new C9587y();

    /* JADX INFO: renamed from: c */
    public static final String f39311c = "kotlinx.serialization.json.JsonObject";

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9286d0 f39312a;

    public C9587y() {
        C9325p1 c9325p1 = C9325p1.f38324a;
        C9577o c9577o = C9577o.f39299a;
        C9325p1 c9325p2 = C9325p1.f38324a;
        C9577o c9577o2 = C9577o.f39299a;
        InterfaceC8354g keyDesc = c9325p2.getDescriptor();
        InterfaceC8354g valueDesc = c9577o2.getDescriptor();
        AbstractC6405j.m14278f(keyDesc, "keyDesc");
        AbstractC6405j.m14278f(valueDesc, "valueDesc");
        this.f39312a = new C9286d0("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        this.f39312a.getClass();
        return C8358k.f35409d;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return f39311c;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        this.f39312a.getClass();
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        this.f39312a.getClass();
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        return this.f39312a.mo17475i(name);
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        this.f39312a.getClass();
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        this.f39312a.getClass();
        return 2;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        this.f39312a.getClass();
        return String.valueOf(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        this.f39312a.mo17478l(i11);
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return this.f39312a.mo17479m(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        this.f39312a.mo17480n(i11);
        return false;
    }
}
