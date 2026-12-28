package p081d2;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: d2.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3767l0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: H */
    public static final C3767l0 f20077H;

    /* JADX INFO: renamed from: L */
    public static final C3767l0 f20078L;

    /* JADX INFO: renamed from: M */
    public static final C3767l0 f20079M;

    /* JADX INFO: renamed from: Q */
    public static final C3767l0 f20080Q;

    /* JADX INFO: renamed from: V1 */
    public static final C3767l0 f20081V1;

    /* JADX INFO: renamed from: X */
    public static final C3767l0 f20082X;

    /* JADX INFO: renamed from: Y */
    public static final C3767l0 f20083Y;

    /* JADX INFO: renamed from: Z */
    public static final C3767l0 f20084Z;

    /* JADX INFO: renamed from: c */
    public static final C3767l0 f20085c;

    /* JADX INFO: renamed from: d */
    public static final C3767l0 f20086d;

    /* JADX INFO: renamed from: e */
    public static final C3767l0 f20087e;

    /* JADX INFO: renamed from: f */
    public static final C3767l0 f20088f;

    /* JADX INFO: renamed from: h2 */
    public static final C3767l0 f20089h2;

    /* JADX INFO: renamed from: i2 */
    public static final C3767l0 f20090i2;

    /* JADX INFO: renamed from: j2 */
    public static final C3767l0 f20091j2;

    /* JADX INFO: renamed from: k2 */
    public static final C3767l0 f20092k2;

    /* JADX INFO: renamed from: l2 */
    public static final C3767l0 f20093l2;

    /* JADX INFO: renamed from: m2 */
    public static final C3767l0 f20094m2;

    /* JADX INFO: renamed from: n2 */
    public static final C3767l0 f20095n2;

    /* JADX INFO: renamed from: o2 */
    public static final C3767l0 f20096o2;

    /* JADX INFO: renamed from: p2 */
    public static final C3767l0 f20097p2;

    /* JADX INFO: renamed from: q2 */
    public static final C3767l0 f20098q2;

    /* JADX INFO: renamed from: r2 */
    public static final C3767l0 f20099r2;

    /* JADX INFO: renamed from: s */
    public static final C3767l0 f20100s;

    /* JADX INFO: renamed from: s2 */
    public static final C3767l0 f20101s2;

    /* JADX INFO: renamed from: t2 */
    public static final C3767l0 f20102t2;

    /* JADX INFO: renamed from: u2 */
    public static final C3767l0 f20103u2;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20104b;

    static {
        int i11 = 0;
        f20085c = new C3767l0(i11, 0);
        f20086d = new C3767l0(i11, 1);
        f20087e = new C3767l0(i11, 2);
        f20088f = new C3767l0(i11, 3);
        f20100s = new C3767l0(i11, 4);
        f20077H = new C3767l0(i11, 5);
        f20078L = new C3767l0(i11, 6);
        f20079M = new C3767l0(i11, 7);
        f20080Q = new C3767l0(i11, 8);
        f20082X = new C3767l0(i11, 9);
        f20083Y = new C3767l0(i11, 10);
        f20084Z = new C3767l0(i11, 11);
        f20081V1 = new C3767l0(i11, 12);
        f20089h2 = new C3767l0(i11, 13);
        f20090i2 = new C3767l0(i11, 14);
        f20091j2 = new C3767l0(i11, 15);
        f20092k2 = new C3767l0(i11, 16);
        f20093l2 = new C3767l0(i11, 17);
        f20094m2 = new C3767l0(i11, 18);
        f20095n2 = new C3767l0(i11, 19);
        f20096o2 = new C3767l0(i11, 20);
        f20097p2 = new C3767l0(i11, 21);
        f20098q2 = new C3767l0(i11, 22);
        f20099r2 = new C3767l0(i11, 23);
        f20101s2 = new C3767l0(i11, 24);
        f20102t2 = new C3767l0(i11, 25);
        f20103u2 = new C3767l0(i11, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3767l0(int i11, int i12) {
        super(i11);
        this.f20104b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        Continuation continuation = null;
        switch (this.f20104b) {
            case 0:
                AbstractC3787q0.m11119b("LocalConfiguration");
                throw null;
            case 1:
                AbstractC3787q0.m11119b("LocalContext");
                throw null;
            case 2:
                AbstractC3787q0.m11119b("LocalImageVectorCache");
                throw null;
            case 3:
                AbstractC3787q0.m11119b("LocalResourceIdCache");
                throw null;
            case 4:
                AbstractC3787q0.m11119b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AbstractC3787q0.m11119b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    choreographer = (Choreographer) AbstractC0878d0.m2349G(AbstractC5528m.f25392a, new C3791r0(2, continuation, 0));
                }
                C3799t0 c3799t0 = new C3799t0(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return AbstractC11960z6.m21366c(c3799t0.f20273X, c3799t0);
            case 7:
            case 8:
                return null;
            case 9:
                AbstractC3740e1.m11077b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC3740e1.m11077b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC3740e1.m11077b("LocalDensity");
                throw null;
            case 12:
                AbstractC3740e1.m11077b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC3740e1.m11077b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC3740e1.m11077b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC3740e1.m11077b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC3740e1.m11077b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC3740e1.m11077b("LocalInputManager");
                throw null;
            case 18:
                AbstractC3740e1.m11077b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC3740e1.m11077b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC3740e1.m11077b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC3740e1.m11077b("LocalViewConfiguration");
                throw null;
            default:
                AbstractC3740e1.m11077b("LocalWindowInfo");
                throw null;
        }
    }
}
