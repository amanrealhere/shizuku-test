package p526wg;

import android.content.Context;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.RecorderOverlayLayers;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import lu.C6864m;
import p039c.RunnableC1247i;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: wg.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11453e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ KeyEvent.Callback f44373b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f44374c;

    public /* synthetic */ C11453e(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f44372a = 0;
        this.f44374c = i11;
        this.f44373b = aiAssistSmartSelectActivity;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        Throwable th2;
        Object objM20541a;
        RunnableC11451c runnableC11451c;
        Object objM20541a2;
        boolean z9 = false;
        boolean z11 = true;
        switch (this.f44372a) {
            case 0:
                return Boolean.valueOf(this.f44374c != ((AiAssistSmartSelectActivity) this.f44373b).f10349P2);
            case 1:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f44373b;
                int i11 = this.f44374c;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                int i12 = 9;
                try {
                    if (!aiAssistSmartSelectActivity.isFinishing() && !aiAssistSmartSelectActivity.isDestroyed() && i11 == aiAssistSmartSelectActivity.f10349P2) {
                        C6415t c6415t = new C6415t();
                        Object obj = null;
                        try {
                            if (aiAssistSmartSelectActivity.f10359U2.length == 0) {
                                objM20541a = null;
                            } else {
                                RecorderOverlayLayers recorderOverlayLayers = RecorderOverlayLayers.f11463a;
                                Context applicationContext = aiAssistSmartSelectActivity.getApplicationContext();
                                recorderOverlayLayers.getClass();
                                SurfaceControl[] elements = RecorderOverlayLayers.m5856a(applicationContext);
                                try {
                                    ExcludingScreenCapture excludingScreenCapture = ExcludingScreenCapture.f13454a;
                                    Context applicationContext2 = aiAssistSmartSelectActivity.getApplicationContext();
                                    SurfaceControl[] surfaceControlArr = aiAssistSmartSelectActivity.f10359U2;
                                    AbstractC6405j.m14278f(surfaceControlArr, "<this>");
                                    AbstractC6405j.m14278f(elements, "elements");
                                    int length = surfaceControlArr.length;
                                    int length2 = elements.length;
                                    Object[] objArrCopyOf = Arrays.copyOf(surfaceControlArr, length + length2);
                                    System.arraycopy(elements, 0, objArrCopyOf, length, length2);
                                    AbstractC6405j.m14275c(objArrCopyOf);
                                    excludingScreenCapture.getClass();
                                    objM20541a = ExcludingScreenCapture.m6731a(applicationContext2, (SurfaceControl[]) objArrCopyOf);
                                    for (SurfaceControl surfaceControl : elements) {
                                        try {
                                            surfaceControl.release();
                                        } catch (Throwable th3) {
                                            AbstractC11267qe.m20541a(th3);
                                        }
                                    }
                                } catch (Throwable th4) {
                                    for (SurfaceControl surfaceControl2 : elements) {
                                        try {
                                            surfaceControl2.release();
                                        } catch (Throwable th5) {
                                            AbstractC11267qe.m20541a(th5);
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            objM20541a = AbstractC11267qe.m20541a(th6);
                        }
                        if (objM20541a instanceof C6864m) {
                            objM20541a = null;
                        }
                        c6415t.f28155a = objM20541a;
                        if (objM20541a == null) {
                            aiAssistSmartSelectActivity.f10412x2.mo6509a("exclude capture failed, hiding the overlay", new Object[0]);
                            try {
                                aiAssistSmartSelectActivity.runOnUiThread(new RunnableC11451c(8, aiAssistSmartSelectActivity));
                                Thread.sleep(50L);
                                if (i11 != aiAssistSmartSelectActivity.f10349P2) {
                                    runnableC11451c = new RunnableC11451c(i12, aiAssistSmartSelectActivity);
                                } else {
                                    try {
                                        objM20541a2 = CaptureUtils.m6716a(aiAssistSmartSelectActivity.getApplicationContext());
                                    } catch (Throwable th7) {
                                        objM20541a2 = AbstractC11267qe.m20541a(th7);
                                    }
                                    if (!(objM20541a2 instanceof C6864m)) {
                                        obj = objM20541a2;
                                    }
                                    c6415t.f28155a = obj;
                                    z9 = true;
                                    aiAssistSmartSelectActivity.runOnUiThread(new RunnableC1247i(aiAssistSmartSelectActivity, i11, c6415t, i12));
                                    if (z9) {
                                        runnableC11451c = new RunnableC11451c(i12, aiAssistSmartSelectActivity);
                                    }
                                }
                                aiAssistSmartSelectActivity.runOnUiThread(runnableC11451c);
                            } catch (Throwable th8) {
                                th2 = th8;
                                if (z11) {
                                    aiAssistSmartSelectActivity.runOnUiThread(new RunnableC11451c(i12, aiAssistSmartSelectActivity));
                                }
                                aiAssistSmartSelectActivity.m5588E(i11);
                                throw th2;
                            }
                        } else {
                            aiAssistSmartSelectActivity.runOnUiThread(new RunnableC1247i(aiAssistSmartSelectActivity, i11, c6415t, i12));
                            if (z9) {
                                runnableC11451c = new RunnableC11451c(i12, aiAssistSmartSelectActivity);
                                aiAssistSmartSelectActivity.runOnUiThread(runnableC11451c);
                            }
                        }
                        break;
                    }
                    aiAssistSmartSelectActivity.m5588E(i11);
                    return Unit.f28134a;
                } catch (Throwable th9) {
                    z11 = false;
                    th2 = th9;
                    if (z11) {
                        aiAssistSmartSelectActivity.runOnUiThread(new RunnableC11451c(i12, aiAssistSmartSelectActivity));
                    }
                    aiAssistSmartSelectActivity.m5588E(i11);
                    throw th2;
                }
            default:
                ViewPager2 viewPager2 = (ViewPager2) this.f44373b;
                int i13 = this.f44374c;
                PathInterpolator pathInterpolator = ViewPager2.f3388v2;
                viewPager2.getClass();
                return "updateCurrentItem snapPos=" + i13 + " " + viewPager2.m2128e();
        }
    }

    public /* synthetic */ C11453e(KeyEvent.Callback callback, int i11, int i12) {
        this.f44372a = i12;
        this.f44373b = callback;
        this.f44374c = i11;
    }
}
