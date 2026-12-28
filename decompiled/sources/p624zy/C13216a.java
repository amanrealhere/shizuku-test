package p624zy;

import az.C0952g;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p513vy.C10852a0;
import p513vy.InterfaceC10883v;

/* JADX INFO: renamed from: zy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13216a implements InterfaceC10883v {

    /* JADX INFO: renamed from: a */
    public static final C13216a f48444a = new C13216a();

    @Override // p513vy.InterfaceC10883v
    /* JADX INFO: renamed from: a */
    public final Response mo2483a(C0952g c0952g) throws IOException {
        C13224i c13224i = c0952g.f4009a;
        synchronized (c13224i) {
            try {
                if (!c13224i.f48483V1) {
                    throw new IllegalStateException("released");
                }
                if (c13224i.f48486Z) {
                    throw new IllegalStateException("Check failed.");
                }
                if (c13224i.f48485Y) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C13220e c13220e = c13224i.f48480L;
        AbstractC6405j.m14275c(c13220e);
        C10852a0 c10852a0 = c13224i.f48487a;
        try {
            C13219d c13219d = new C13219d(c13224i, c13224i.f48491e, c13220e, c13220e.m22678a(c0952g.f4014f, c0952g.f4015g, c0952g.f4016h, c10852a0.f43206f, !AbstractC6405j.m14274b((String) c0952g.f4013e.f42934b, "GET")).m22699j(c10852a0, c0952g));
            c13224i.f48484X = c13219d;
            c13224i.f48494i2 = c13219d;
            synchronized (c13224i) {
                c13224i.f48485Y = true;
                c13224i.f48486Z = true;
            }
            if (c13224i.f48493h2) {
                throw new IOException("Canceled");
            }
            return C0952g.m2496a(c0952g, 0, c13219d, null, 61).m2497b(c0952g.f4013e);
        } catch (IOException e2) {
            c13220e.m22680c(e2);
            throw new C13227l(e2);
        } catch (C13227l e11) {
            c13220e.m22680c(e11.f48515b);
            throw e11;
        }
    }
}
