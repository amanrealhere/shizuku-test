package ro;

import aq.C0726b0;
import java.io.Closeable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import np.C7582d;
import np.C7586e0;
import np.C7629w;
import p20.C8114d;
import p203hy.C5518c;
import p263kd.C6359a;
import p271kx.C6455o;
import p400qo.C8603c;
import p426rm.C8954b;
import p457t9.C9781v;
import p522w9.AbstractC11248pe;
import p593yq.C12832l;
import p618zq.C13170a;
import p618zq.C13171b;
import p618zq.C13173d;
import p618zq.C13174e;
import tr.C9883h;

/* JADX INFO: renamed from: ro.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8965b implements Closeable {

    /* JADX INFO: renamed from: a */
    public final C9883h f37286a;

    /* JADX INFO: renamed from: b */
    public final C6866o f37287b;

    public C8965b(C9883h c9883h) {
        this.f37286a = c9883h;
        final int i11 = 0;
        this.f37287b = AbstractC11248pe.m20529b(new Function0(this) { // from class: ro.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8965b f37285b;

            {
                this.f37285b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                C8965b c8965b = this.f37285b;
                switch (i12) {
                    case 0:
                        C9883h c9883h2 = c8965b.f37286a;
                        C13171b c13171b = (C13171b) c9883h2.f40536b;
                        C5518c c5518c = (C5518c) c9883h2.f40537c;
                        C8114d c8114d = new C8114d(2, new C6455o(c13171b.f48386c));
                        C12832l c12832l = C12832l.f47463a;
                        C7582d c7582d = C12832l.f47478p;
                        if (c7582d == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        C7629w c7629w = C12832l.f47477o;
                        if (c7629w == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C7586e0 c7586e0 = C12832l.f47479q;
                        if (c7586e0 != null) {
                            return new C13170a(new C8603c(c8114d, c7582d, c7629w, c7586e0, c5518c));
                        }
                        AbstractC6405j.m14283k("policyServiceRepository");
                        throw null;
                    case 1:
                        C13171b c13171b2 = (C13171b) c8965b.f37286a.f40536b;
                        C12832l c12832l2 = C12832l.f47463a;
                        if (C12832l.f47477o == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C0726b0 secureInvocationClient = c13171b2.f48386c;
                        AbstractC6405j.m14278f(secureInvocationClient, "secureInvocationClient");
                        return new C13173d(new C6359a(18));
                    default:
                        C0726b0 secureInvocationClient2 = ((C13171b) c8965b.f37286a.f40536b).f48386c;
                        C12832l c12832l3 = C12832l.f47463a;
                        if (C12832l.f47478p == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        if (C12832l.f47477o != null) {
                            AbstractC6405j.m14278f(secureInvocationClient2, "secureInvocationClient");
                            return new C13174e(new C9781v());
                        }
                        AbstractC6405j.m14283k("authRepository");
                        throw null;
                }
            }
        });
        AbstractC11248pe.m20529b(new C8954b(this, 4));
        final int i12 = 1;
        AbstractC11248pe.m20529b(new Function0(this) { // from class: ro.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8965b f37285b;

            {
                this.f37285b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                C8965b c8965b = this.f37285b;
                switch (i13) {
                    case 0:
                        C9883h c9883h2 = c8965b.f37286a;
                        C13171b c13171b = (C13171b) c9883h2.f40536b;
                        C5518c c5518c = (C5518c) c9883h2.f40537c;
                        C8114d c8114d = new C8114d(2, new C6455o(c13171b.f48386c));
                        C12832l c12832l = C12832l.f47463a;
                        C7582d c7582d = C12832l.f47478p;
                        if (c7582d == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        C7629w c7629w = C12832l.f47477o;
                        if (c7629w == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C7586e0 c7586e0 = C12832l.f47479q;
                        if (c7586e0 != null) {
                            return new C13170a(new C8603c(c8114d, c7582d, c7629w, c7586e0, c5518c));
                        }
                        AbstractC6405j.m14283k("policyServiceRepository");
                        throw null;
                    case 1:
                        C13171b c13171b2 = (C13171b) c8965b.f37286a.f40536b;
                        C12832l c12832l2 = C12832l.f47463a;
                        if (C12832l.f47477o == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C0726b0 secureInvocationClient = c13171b2.f48386c;
                        AbstractC6405j.m14278f(secureInvocationClient, "secureInvocationClient");
                        return new C13173d(new C6359a(18));
                    default:
                        C0726b0 secureInvocationClient2 = ((C13171b) c8965b.f37286a.f40536b).f48386c;
                        C12832l c12832l3 = C12832l.f47463a;
                        if (C12832l.f47478p == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        if (C12832l.f47477o != null) {
                            AbstractC6405j.m14278f(secureInvocationClient2, "secureInvocationClient");
                            return new C13174e(new C9781v());
                        }
                        AbstractC6405j.m14283k("authRepository");
                        throw null;
                }
            }
        });
        final int i13 = 2;
        AbstractC11248pe.m20529b(new Function0(this) { // from class: ro.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8965b f37285b;

            {
                this.f37285b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                C8965b c8965b = this.f37285b;
                switch (i14) {
                    case 0:
                        C9883h c9883h2 = c8965b.f37286a;
                        C13171b c13171b = (C13171b) c9883h2.f40536b;
                        C5518c c5518c = (C5518c) c9883h2.f40537c;
                        C8114d c8114d = new C8114d(2, new C6455o(c13171b.f48386c));
                        C12832l c12832l = C12832l.f47463a;
                        C7582d c7582d = C12832l.f47478p;
                        if (c7582d == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        C7629w c7629w = C12832l.f47477o;
                        if (c7629w == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C7586e0 c7586e0 = C12832l.f47479q;
                        if (c7586e0 != null) {
                            return new C13170a(new C8603c(c8114d, c7582d, c7629w, c7586e0, c5518c));
                        }
                        AbstractC6405j.m14283k("policyServiceRepository");
                        throw null;
                    case 1:
                        C13171b c13171b2 = (C13171b) c8965b.f37286a.f40536b;
                        C12832l c12832l2 = C12832l.f47463a;
                        if (C12832l.f47477o == null) {
                            AbstractC6405j.m14283k("authRepository");
                            throw null;
                        }
                        C0726b0 secureInvocationClient = c13171b2.f48386c;
                        AbstractC6405j.m14278f(secureInvocationClient, "secureInvocationClient");
                        return new C13173d(new C6359a(18));
                    default:
                        C0726b0 secureInvocationClient2 = ((C13171b) c8965b.f37286a.f40536b).f48386c;
                        C12832l c12832l3 = C12832l.f47463a;
                        if (C12832l.f47478p == null) {
                            AbstractC6405j.m14283k("attestationRepository");
                            throw null;
                        }
                        if (C12832l.f47477o != null) {
                            AbstractC6405j.m14278f(secureInvocationClient2, "secureInvocationClient");
                            return new C13174e(new C9781v());
                        }
                        AbstractC6405j.m14283k("authRepository");
                        throw null;
                }
            }
        });
        AbstractC11248pe.m20529b(new C8954b(this, 5));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f37286a.close();
    }
}
