package p233j4;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.PopupWindow;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.imagen.data.factory.GeminiFactory;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate;
import com.samsung.android.aidrawing.imagen.vertex.ImagenService006;
import com.samsung.android.aidrawing.view.rootview.SeekBarDelegate;
import com.samsung.android.aidrawing.view.toolbar.ToolbarViewModel;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.CouponAction;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.WalletAction;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationDataStore;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.sec.spac.core.infra.storage.C3405b;
import cr.C3524a;
import cr.C3526c;
import java.io.File;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import p004a3.C0080h;
import p021ay.InterfaceC0905m0;
import p195hi.C5422b;
import p224iv.InterfaceC5857u;
import p241jf.C6148a;
import p330ny.C7699d;
import p434ry.AbstractC9354z0;
import p434ry.C9348x0;
import p545x9.AbstractC11756i6;
import p546xa.AbstractC11977g0;
import p559xq.C12077q;
import p605z5.C13014q;
import py.C8349b;
import py.C8350c;
import py.C8355h;
import py.C8358k;
import py.InterfaceC8354g;
import ua.C10332d;

/* JADX INFO: renamed from: j4.q0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6078q0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27110b;

    public /* synthetic */ C6078q0(int i11, Object obj) {
        this.f27109a = i11;
        this.f27110b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        switch (this.f27109a) {
            case 0:
                ((InterfaceC0905m0) this.f27110b).dispose();
                return Unit.f28134a;
            case 1:
                C6148a c6148a = (C6148a) this.f27110b;
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
                c6148a.invoke();
                return Unit.f28134a;
            case 2:
                SeekBarDelegate seekBarDelegate = (SeekBarDelegate) this.f27110b;
                seekBarDelegate.f9777d = false;
                PopupWindow popupWindow = seekBarDelegate.f9778e;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                return Unit.f28134a;
            case 3:
                ToolbarViewModel toolbarViewModel = (ToolbarViewModel) this.f27110b;
                int i11 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5156h();
                return Unit.f28134a;
            case 4:
                ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate = (ShapePreviewTextExtractionDelegate) this.f27110b;
                int i12 = ShapePreviewTextExtractionDelegate.f16116f;
                ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                Context context = shapePreviewTextExtractionDelegate.f16117a;
                screenAiEngine.getClass();
                return ScreenAiEngine.m7818c(context);
            case 5:
                return AbstractC6405j.m14280h((Object[]) this.f27110b);
            case 6:
                return ((Iterable) this.f27110b).iterator();
            case 7:
                C7699d c7699d = (C7699d) this.f27110b;
                C8355h c8355hM21068b = AbstractC11756i6.m21068b("kotlinx.serialization.Polymorphic", C8350c.f35382b, new InterfaceC8354g[0], new C5422b(14, c7699d));
                KClass context2 = c7699d.f32177a;
                AbstractC6405j.m14278f(context2, "context");
                return new C8349b(c8355hM21068b, context2);
            case 8:
                return ((InterfaceC5857u) ((ArrayList) this.f27110b).get(0)).mo13406e();
            case 9:
                C3526c c3526c = (C3526c) this.f27110b;
                ArrayBlockingQueue arrayBlockingQueue = c3526c.f19300a;
                if (c3526c.f19301b.compareAndSet(false, true)) {
                    try {
                        try {
                            arrayBlockingQueue.put(new C3524a(null, null, 3));
                            synchronized (c3526c.f19306s) {
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            arrayBlockingQueue.clear();
                            arrayBlockingQueue.offer(new C3524a(null, null, 3));
                            synchronized (c3526c.f19306s) {
                            }
                        } catch (Exception e2) {
                            arrayBlockingQueue.clear();
                            arrayBlockingQueue.offer(new C3524a(null, null, 3));
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        synchronized (c3526c.f19306s) {
                            throw th2;
                        }
                    }
                }
                return Unit.f28134a;
            case 10:
                C8355h c8355h = (C8355h) this.f27110b;
                return Integer.valueOf(AbstractC9354z0.m18518e(c8355h, c8355h.f35403k));
            case 11:
                SmartCaptureApplication smartCaptureApplication = (SmartCaptureApplication) this.f27110b;
                ConfigurationDataStore configurationDataStore = ConfigurationDataStore.f12928a;
                return new File(smartCaptureApplication.getApplicationContext().getFilesDir(), "Configurations.pb");
            case 12:
                ViewPager2 viewPager2 = (ViewPager2) this.f27110b;
                PathInterpolator pathInterpolator = ViewPager2.f3388v2;
                return "onLayout " + viewPager2.m2128e() + " dirty=" + viewPager2.f3398e;
            case 13:
                return AbstractC11756i6.m21068b("kotlin.Unit", C8358k.f35410e, new InterfaceC8354g[0], new C5422b(29, (C9348x0) this.f27110b));
            case 14:
                return new GeminiFactory(((GeminiDelegate) this.f27110b).f9197a);
            case 15:
                Iterator it = ((C10332d) this.f27110b).f41457g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                return Unit.f28134a;
            case 16:
                return Long.valueOf(((CouponAction) this.f27110b).initExpirationDate());
            case 17:
                return ((WalletAction) this.f27110b).initTitle();
            case 18:
                return this.f27110b;
            case 19:
                return Boolean.valueOf(((AbstractC11977g0) this.f27110b).getSyncReferenceViewAppearWithBackground$material_release());
            case 20:
                return new ImagenService006(((ImagenDelegate) this.f27110b).f9341a);
            case 21:
                ((ActionLayoutManager) this.f27110b).f10724j.m5658a(0);
                return Unit.f28134a;
            case 22:
                return new C3405b(((C12077q) this.f27110b).f45975a);
            case 23:
                return ((C0080h) this.f27110b).mo276j(SQLiteDatabaseConfiguration.MEMORY_DB_PATH);
            case 24:
                C13014q c13014q = (C13014q) this.f27110b;
                return c13014q.f48115a.mo276j(c13014q.f48116b);
            default:
                RemoteAction remoteAction = (RemoteAction) this.f27110b;
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                remoteAction.getActionIntent().send(activityOptionsMakeBasic.toBundle());
                return Unit.f28134a;
        }
    }
}
