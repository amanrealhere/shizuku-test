package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p328nw.C7679r;
import p448sw.AbstractC9559j;
import p448sw.C9552c;
import p448sw.C9553d;
import p511vw.C10823g;
import p511vw.C10838o;
import p545x9.AbstractC11710e8;
import pw.C8314j0;
import rw.InterfaceC9244f;
import tw.C9896d;
import tw.C9900h;

/* JADX INFO: renamed from: w9.lg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11174lg {
    /* JADX INFO: renamed from: a */
    public static final C7679r m20475a(C8314j0 proto, InterfaceC9244f nameResolver, C0178c c0178c, boolean z9, boolean z11, boolean z12) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        C10838o propertySignature = AbstractC9559j.f39252d;
        AbstractC6405j.m14277e(propertySignature, "propertySignature");
        C9553d c9553d = (C9553d) AbstractC11710e8.m20983a(proto, propertySignature);
        if (c9553d != null) {
            if (z9) {
                C10823g c10823g = C9900h.f40568a;
                C9896d c9896dM19131b = C9900h.m19131b(proto, nameResolver, c0178c, z12);
                if (c9896dM19131b != null) {
                    return AbstractC11433zg.m20691a(c9896dM19131b);
                }
            } else if (z11 && (c9553d.f39211b & 2) == 2) {
                C9552c c9552c = c9553d.f39213d;
                AbstractC6405j.m14277e(c9552c, "getSyntheticMethod(...)");
                return new C7679r(nameResolver.getString(c9552c.f39202c).concat(nameResolver.getString(c9552c.f39203d)));
            }
        }
        return null;
    }
}
