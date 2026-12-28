package p406qv;

import androidx.fragment.app.C0436e0;
import cz.C3604m;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import p271kx.C6449i;
import p271kx.C6452l;
import p358ov.AbstractC8039i;
import p358ov.C8043m;
import p488uv.C10467z;
import p522w9.AbstractC11190md;
import tv.InterfaceC9889b;
import tv.InterfaceC9891d;

/* JADX INFO: renamed from: qv.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C8715k extends AbstractC8039i {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty[] f36565h = {AbstractC6416u.f28156a.mo14292g(new C6410o(C8715k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: f */
    public C8043m f36566f;

    /* JADX INFO: renamed from: g */
    public final C6449i f36567g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8715k(C6452l c6452l, EnumC8712h kind) {
        super(c6452l);
        AbstractC6405j.m14278f(kind, "kind");
        this.f36567g = new C6449i(c6452l, new C3604m(15, this, c6452l, false));
        int i11 = AbstractC8714j.f36564a[kind.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                m17082c();
            } else {
                if (i11 != 3) {
                    throw new C0436e0(7);
                }
                m17082c();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final C8720p m17868J() {
        return (C8720p) AbstractC11190md.m20489a(this.f36567g, f36565h[0]);
    }

    @Override // p358ov.AbstractC8039i
    /* JADX INFO: renamed from: d */
    public final InterfaceC9889b mo17083d() {
        return m17868J();
    }

    @Override // p358ov.AbstractC8039i
    /* JADX INFO: renamed from: m */
    public final Iterable mo17092m() {
        Iterable iterableMo17092m = super.mo17092m();
        C10467z c10467zM17091l = m17091l();
        AbstractC6405j.m14277e(c10467zM17091l, "getBuiltInsModule(...)");
        return AbstractC7332o.m15743e0(iterableMo17092m, new C8711g(this.f34019d, c10467zM17091l));
    }

    @Override // p358ov.AbstractC8039i
    /* JADX INFO: renamed from: p */
    public final InterfaceC9891d mo17095p() {
        return m17868J();
    }
}
