package p328nw;

import kotlin.jvm.internal.AbstractC6405j;
import p251jx.C6231x;
import p251jx.EnumC6217j;
import p251jx.InterfaceC6218k;
import p532wv.C11524b;
import p564xv.AbstractC12109d;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nw.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C7678q implements InterfaceC6218k {

    /* JADX INFO: renamed from: a */
    public final C11524b f32140a;

    public C7678q(C11524b c11524b, C6231x c6231x, EnumC6217j abiStability) {
        AbstractC6405j.m14278f(abiStability, "abiStability");
        this.f32140a = c11524b;
    }

    @Override // p251jx.InterfaceC6218k
    /* JADX INFO: renamed from: e */
    public final String mo14043e() {
        return AbstractC8471a.m17550k(new StringBuilder("Class '"), AbstractC12109d.m21542a(this.f32140a.f44556a).m19754a().f41884a.f41887a, '\'');
    }

    public final String toString() {
        return C7678q.class.getSimpleName() + ": " + this.f32140a;
    }
}
