package p242jj;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.RunnableC2492d;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import com.samsung.android.app.smartcapture.solution.scheduling.OnDemandScreenshotWorker;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p546xa.C11964a;
import p546xa.C11984k;
import p546xa.C12000s;
import p546xa.C12006v;
import p546xa.C12009w0;
import ua.C10334f;

/* JADX INFO: renamed from: jj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6151c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f27451b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27452c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f27453d;

    public /* synthetic */ RunnableC6151c(int i11, Object obj, Object obj2, boolean z9) {
        this.f27450a = i11;
        this.f27452c = obj;
        this.f27453d = obj2;
        this.f27451b = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11;
        int i12;
        int i13 = this.f27450a;
        boolean z9 = this.f27451b;
        Object obj = this.f27453d;
        Object obj2 = this.f27452c;
        switch (i13) {
            case 0:
                PinScreenUtils.m6995a(((PinUiAnimator) obj2).f13833a, (ThumbnailView) obj, z9);
                break;
            case 1:
                GifPreviewActivity gifPreviewActivity = (GifPreviewActivity) obj2;
                Rect rect = (Rect) obj;
                int i14 = GifPreviewActivity.f15862C3;
                int i15 = gifPreviewActivity.f15929X2;
                int i16 = 0;
                if (i15 == 0) {
                    i12 = 0;
                    i16 = gifPreviewActivity.f15938d.left;
                    i11 = 0;
                } else if (i15 == 2) {
                    Rect rect2 = gifPreviewActivity.f15938d;
                    i12 = rect2.right;
                    i11 = rect2.left;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                int iWidth = ((((rect.width() - gifPreviewActivity.f15867g3.getWidth()) + i16) - i12) / 2) + i11;
                int iHeight = (rect.height() - gifPreviewActivity.f15867g3.getHeight()) / 2;
                gifPreviewActivity.f15867g3.setX(iWidth);
                gifPreviewActivity.f15867g3.setY(iHeight);
                if (z9 && gifPreviewActivity.f15913L2 == 0) {
                    gifPreviewActivity.m7667D((i11 * 2) + ((rect.width() + i16) - i12));
                    break;
                }
                break;
            case 2:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj2;
                RunnableC2492d runnableC2492d = (RunnableC2492d) obj;
                int i17 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.m7302E();
                mainUiViewForStandAlone.m7304G();
                OnDemandScreenshotWorker.Companion companion = OnDemandScreenshotWorker.f16944g;
                Context context = mainUiViewForStandAlone.f14789c;
                companion.getClass();
                OnDemandScreenshotWorker.Companion.m8033a(context);
                if (!z9) {
                    Log.m6504d("MainUiViewForStandAlone", "onCloseUi : Saving finished. Stopping service..");
                    mainUiViewForStandAlone.f14787a.m7368f();
                } else {
                    runnableC2492d.run();
                }
                break;
            default:
                C12006v c12006v = (C12006v) obj2;
                C12000s c12000s = (C12000s) obj;
                C12009w0 c12009w0 = c12000s.f45667a;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "firstReveal run id=");
                    sbM19446l.append(c12000s.f45670d);
                    sbM19446l.append(" immediate=");
                    sbM19446l.append(z9);
                    sbM19446l.append(" alpha=");
                    sbM19446l.append(c12009w0.getAlpha());
                    sbM19446l.append(" joinedContainerScaleSpring=");
                    sbM19446l.append(c12000s.f45687u);
                    sb2.append(sbM19446l.toString());
                    AbstractC10659a.m20000a(c12006v, sb2.toString());
                }
                c12000s.f45686t = null;
                C10334f c10334f = c12000s.f45664D;
                int i18 = 1;
                c12000s.f45685s = true;
                if (!z9) {
                    if (!c12000s.f45687u) {
                        c10334f.m19597d(Float.valueOf(0.65f), Float.valueOf(650.0f));
                        c10334f.m19594a(1.0f, 1.0f);
                    }
                    if (c12009w0.getAlpha() != 1.0f) {
                        C12006v.m21431q(c12000s, true);
                        if (!c12000s.f45687u) {
                            c12006v.f45746i2.getClass();
                            C11964a c11964a = c12006v.f45746i2;
                            c12009w0.m21460a(1.0f, 0L, c11964a.f45509c, c11964a.f45510d, new C11984k(c12006v, c12000s, i18));
                            c12006v.m21441I(c12000s);
                        } else {
                            c12009w0.m21463d();
                            c12009w0.setAlpha(1.0f);
                            c12006v.m21454u(c12000s);
                            C12006v.m21430p(c12000s, true);
                        }
                    } else {
                        c12006v.m21454u(c12000s);
                    }
                } else {
                    c12009w0.setAlpha(1.0f);
                    c12006v.m21454u(c12000s);
                    if (!c12000s.f45687u) {
                        c12009w0.setScaleX(1.0f);
                        c12009w0.setScaleY(1.0f);
                    }
                    C12006v.m21431q(c12000s, true);
                    C12006v.m21430p(c12000s, true);
                }
                break;
        }
    }

    public /* synthetic */ RunnableC6151c(MainUiViewForStandAlone mainUiViewForStandAlone, boolean z9, RunnableC2492d runnableC2492d) {
        this.f27450a = 2;
        this.f27452c = mainUiViewForStandAlone;
        this.f27451b = z9;
        this.f27453d = runnableC2492d;
    }
}
