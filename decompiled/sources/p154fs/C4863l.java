package p154fs;

import androidx.lifecycle.C0550m0;
import gt.AbstractC5163e;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0899k0;
import p021ay.C0932v0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p267ks.C6431d;
import p326nt.AbstractC7645b;
import p326nt.C7644a;
import p355os.AbstractC7974c;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7990n;
import p522w9.AbstractC11373wa;
import rs.AbstractC9153e;

/* JADX INFO: renamed from: fs.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4863l extends AbstractC9153e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23249a = 0;

    /* JADX INFO: renamed from: b */
    public final Long f23250b;

    /* JADX INFO: renamed from: c */
    public final C7978e f23251c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23252d;

    public C4863l(AbstractC5163e abstractC5163e, C7978e c7978e, Object obj) {
        this.f23252d = obj;
        C7990n c7990n = ((C6431d) abstractC5163e.f24158a).f28188c;
        List list = AbstractC7994r.f33901a;
        String strM2705O0 = c7990n.m2705O0("Content-Length");
        this.f23250b = strM2705O0 != null ? Long.valueOf(Long.parseLong(strM2705O0)) : null;
        if (c7978e == null) {
            C7978e c7978e2 = AbstractC7974c.f33859a;
            c7978e = AbstractC7974c.f33860b;
        }
        this.f23251c = c7978e;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        switch (this.f23249a) {
            case 0:
                break;
        }
        return this.f23250b;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        switch (this.f23249a) {
            case 0:
                break;
        }
        return this.f23251c;
    }

    @Override // rs.AbstractC9153e
    /* JADX INFO: renamed from: e */
    public final InterfaceC5753h0 mo2903e() {
        int i11 = this.f23249a;
        Object obj = this.f23252d;
        switch (i11) {
            case 0:
                return (InterfaceC5753h0) obj;
            default:
                InputStream inputStream = (InputStream) obj;
                C6237f c6237f = AbstractC0899k0.f3948a;
                ExecutorC6236e context = ExecutorC6236e.f27668c;
                C7644a pool = AbstractC7645b.f32057a;
                AbstractC6405j.m14278f(inputStream, "<this>");
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(pool, "pool");
                return AbstractC11373wa.m20615c(C0932v0.f3988a, context, true, new C0550m0(pool, inputStream, (Continuation) null, 13)).f26206b;
        }
    }

    public C4863l(C6431d c6431d, C7978e c7978e, Object obj) {
        this.f23252d = obj;
        C7990n c7990n = c6431d.f28188c;
        List list = AbstractC7994r.f33901a;
        String strM2705O0 = c7990n.m2705O0("Content-Length");
        this.f23250b = strM2705O0 != null ? Long.valueOf(Long.parseLong(strM2705O0)) : null;
        if (c7978e == null) {
            C7978e c7978e2 = AbstractC7974c.f33859a;
            c7978e = AbstractC7974c.f33860b;
        }
        this.f23251c = c7978e;
    }
}
