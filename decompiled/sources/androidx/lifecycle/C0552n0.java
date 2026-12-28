package androidx.lifecycle;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.lifecycle.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0552n0 implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC0553o f2176a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6415t f2177b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CoroutineScope f2178c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ EnumC0553o f2179d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0904m f2180e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7414b f2181f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC9534h f2182s;

    /* JADX WARN: Multi-variable type inference failed */
    public C0552n0(EnumC0553o enumC0553o, C6415t c6415t, CoroutineScope coroutineScope, EnumC0553o enumC0553o2, C0904m c0904m, C7414b c7414b, Function2 function2) {
        this.f2176a = enumC0553o;
        this.f2177b = c6415t;
        this.f2178c = coroutineScope;
        this.f2179d = enumC0553o2;
        this.f2180e = c0904m;
        this.f2181f = c7414b;
        this.f2182s = (AbstractC9534h) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        EnumC0553o enumC0553o2 = this.f2176a;
        C6415t c6415t = this.f2177b;
        if (enumC0553o == enumC0553o2) {
            c6415t.f28155a = AbstractC0878d0.m2345C(this.f2178c, null, null, new C0550m0(this.f2181f, (Function2) this.f2182s, (Continuation) null), 3);
            return;
        }
        if (enumC0553o == this.f2179d) {
            Job job = (Job) c6415t.f28155a;
            if (job != null) {
                job.mo2419e(null);
            }
            c6415t.f28155a = null;
        }
        if (enumC0553o == EnumC0553o.ON_DESTROY) {
            this.f2180e.resumeWith(Unit.f28134a);
        }
    }
}
