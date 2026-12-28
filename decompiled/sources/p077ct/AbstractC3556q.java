package p077ct;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0868a0;
import p021ay.C0903l1;
import p021ay.C0915p1;
import p021ay.C0932v0;
import p106dy.C4061j;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p474u9.AbstractC10326z6;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: ct.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3556q {

    /* JADX INFO: renamed from: a */
    public static final List f19386a = AbstractC7333p.m15780j("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");

    /* JADX INFO: renamed from: b */
    public static final C4061j f19387b = AbstractC10326z6.m19579a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 6, null);

    /* JADX INFO: renamed from: c */
    public static final C0915p1 f19388c;

    static {
        C0868a0 c0868a0 = new C0868a0("nonce-generator");
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C0903l1 c0903l1 = C0903l1.f3953b;
        executorC6236e.getClass();
        f19388c = AbstractC0878d0.m2344B(C0932v0.f3988a, AbstractC11960z6.m21366c(c0903l1, executorC6236e).mo2091j(c0868a0), CoroutineStart.LAZY, new C3555p(2, null));
    }
}
