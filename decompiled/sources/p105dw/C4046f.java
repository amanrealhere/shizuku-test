package p105dw;

import cw.C3567d;
import cw.InterfaceC3570g;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;

/* JADX INFO: renamed from: dw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4046f implements InterfaceC3570g {

    /* JADX INFO: renamed from: c */
    public static final C3567d f20904c = new C3567d(AbstractC6416u.f28156a.mo14287b(C4046f.class));

    /* JADX INFO: renamed from: a */
    public boolean f20905a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f20906b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C4046f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.metadata.jvm.internal.JvmTypeExtension");
        C4046f c4046f = (C4046f) obj;
        return this.f20905a == c4046f.f20905a && AbstractC6405j.m14274b(this.f20906b, c4046f.f20906b);
    }

    @Override // cw.InterfaceC3566c
    public final C3567d getType() {
        return f20904c;
    }

    public final int hashCode() {
        return this.f20906b.hashCode() + (Boolean.hashCode(this.f20905a) * 31);
    }
}
