package p229j0;

import android.graphics.Rect;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1442k0;
import p042c2.InterfaceC1447m;
import p135f1.AbstractC4518k;
import p274l1.C6519d;
import p578y9.AbstractC12687ve;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5974e implements InterfaceC5970a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC1447m f26808a;

    public C5974e(InterfaceC1447m interfaceC1447m) {
        this.f26808a = interfaceC1447m;
    }

    @Override // p229j0.InterfaceC5970a
    /* JADX INFO: renamed from: h0 */
    public final Object mo13679h0(AbstractC1440j1 abstractC1440j1, Function0 function0, AbstractC9534h abstractC9534h) {
        InterfaceC1447m interfaceC1447m = this.f26808a;
        if (!((AbstractC4518k) interfaceC1447m).f22174a.f22173Y) {
            AbstractC12687ve.m22203b("Cannot get View because the Modifier node is not currently attached.");
            throw null;
        }
        View view = (View) AbstractC1442k0.m3248a(AbstractC1426f.m3137v(interfaceC1447m));
        long jM3219K0 = abstractC1440j1.m3219K0(0L);
        C6519d c6519d = (C6519d) function0.invoke();
        C6519d c6519dM14533e = c6519d != null ? c6519d.m14533e(jM3219K0) : null;
        if (c6519dM14533e != null) {
            view.requestRectangleOnScreen(new Rect((int) c6519dM14533e.f28598a, (int) c6519dM14533e.f28599b, (int) c6519dM14533e.f28600c, (int) c6519dM14533e.f28601d), false);
        }
        return Unit.f28134a;
    }
}
