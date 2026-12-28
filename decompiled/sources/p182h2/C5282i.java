package p182h2;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.function.Consumer;
import kotlin.coroutines.CoroutineContext;
import p003a2.AbstractC0015b1;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1440j1;
import p208i2.C5617n;
import p274l1.C6519d;
import p299m1.AbstractC7044d0;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p492v0.C10629d;
import p494v2.C10647h;
import p522w9.AbstractC11027e1;
import p545x9.AbstractC11726g0;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: h2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5282i {

    /* JADX INFO: renamed from: a */
    public final C9619a1 f24512a = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);

    /* JADX INFO: renamed from: a */
    public final void m12756a(View view, C5617n c5617n, CoroutineContext coroutineContext, Consumer<ScrollCaptureTarget> consumer) {
        Object obj;
        C10629d c10629d = new C10629d(new C5283j[16]);
        AbstractC11027e1.m20366a(c5617n.m13139a(), 0, new C5281h(1, 8, C10629d.class, c10629d, "add", "add(Ljava/lang/Object;)Z"));
        c10629d.m19944q(AbstractC11726g0.m21020a(C5275b.f24495d, C5275b.f24496e));
        if (c10629d.m19939l()) {
            obj = null;
        } else {
            obj = c10629d.f42455a[c10629d.f42457c - 1];
        }
        C5283j c5283j = (C5283j) obj;
        if (c5283j == null) {
            return;
        }
        C10647h c10647h = c5283j.f24515c;
        ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c = new ScrollCaptureCallbackC5276c(c5283j.f24513a, c10647h, AbstractC0878d0.m2361c(coroutineContext), this);
        AbstractC1440j1 abstractC1440j1 = c5283j.f24516d;
        C6519d c6519dMo86f = AbstractC0015b1.m62f(abstractC1440j1).mo86f(abstractC1440j1, true);
        long jM21897a = AbstractC12378ea.m21897a(c10647h.f42524a, c10647h.f42525b);
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(view, new Rect(Math.round(c6519dMo86f.f28598a), Math.round(c6519dMo86f.f28599b), Math.round(c6519dMo86f.f28600c), Math.round(c6519dMo86f.f28601d)), new Point((int) (jM21897a >> 32), (int) (jM21897a & SeslTokenColorPrimitives.basic_token_gray_white)), scrollCaptureCallbackC5276c);
        scrollCaptureTarget.setScrollBounds(AbstractC7044d0.m15279s(c10647h));
        consumer.accept(scrollCaptureTarget);
    }
}
