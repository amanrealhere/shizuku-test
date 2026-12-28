package sy;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p434ry.C9281c;
import p545x9.AbstractC11768j6;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9568f implements InterfaceC8354g {

    /* JADX INFO: renamed from: b */
    public static final C9568f f39270b = new C9568f();

    /* JADX INFO: renamed from: c */
    public static final String f39271c = "kotlinx.serialization.json.JsonArray";

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9281c f39272a;

    public C9568f() {
        InterfaceC8354g elementDesc = C9577o.f39299a.getDescriptor();
        AbstractC6405j.m14278f(elementDesc, "elementDesc");
        this.f39272a = new C9281c(elementDesc, 1);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        this.f39272a.getClass();
        return C8358k.f35408c;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return f39271c;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        this.f39272a.getClass();
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        this.f39272a.getClass();
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        return this.f39272a.mo17475i(name);
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        this.f39272a.getClass();
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        this.f39272a.getClass();
        return 1;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        this.f39272a.getClass();
        return String.valueOf(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        this.f39272a.mo17478l(i11);
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return this.f39272a.mo17479m(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        this.f39272a.mo17480n(i11);
        return false;
    }
}
