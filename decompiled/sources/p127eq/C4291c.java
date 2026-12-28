package p127eq;

import af.C0244b;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.view.InputDevice;
import com.samsung.android.app.sdk.deepsky.barcode.Rune;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.MocrTableSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.MocrTableDetector;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmap;
import com.samsung.android.vexfwk.sdk.bokeheffect.VexFwkPortraitBokehEffect;
import com.samsung.android.vexfwk.sdk.depthmap.VexFwkDepthMapProcessor;
import com.samsung.android.vexfwk.sdk.focallength.VexFwkFocalLengthProcessor;
import com.samsung.android.vexfwk.sdk.frcrunner.VexFwkFrcRunner;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p169g6.C5080c;
import p513vy.C10852a0;
import p513vy.C10887z;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: eq.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4291c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21547a;

    public /* synthetic */ C4291c(int i11) {
        this.f21547a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        int i11 = this.f21547a;
        Integer numValueOf = null;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                C10887z c10887zM20226a = ((C10852a0) AbstractC4292d.f21550c.getValue()).m20226a();
                TimeUnit unit2 = TimeUnit.SECONDS;
                c10887zM20226a.m20280a(10L, unit2);
                c10887zM20226a.m20281b(10L, unit2);
                c10887zM20226a.m20282c(10L, unit2);
                AbstractC6405j.m14278f(unit2, "unit");
                c10887zM20226a.f43379v = AbstractC11571b.m20822b(10L, unit2);
                return new C10852a0(c10887zM20226a);
            case 1:
                C10887z c10887zM20226a2 = ((C10852a0) AbstractC4292d.f21550c.getValue()).m20226a();
                TimeUnit unit3 = TimeUnit.SECONDS;
                c10887zM20226a2.m20280a(10L, unit3);
                c10887zM20226a2.m20281b(10L, unit3);
                c10887zM20226a2.m20282c(10L, unit3);
                AbstractC6405j.m14278f(unit3, "unit");
                c10887zM20226a2.f43379v = AbstractC11571b.m20822b(10L, unit3);
                return new C10852a0(c10887zM20226a2);
            case 2:
                ToolbarContainer.Companion companion = ToolbarContainer.f11253g;
                return Boolean.FALSE;
            case 3:
                CapsuleIconResolver capsuleIconResolver = CapsuleIconResolver.f12425a;
                List listM15780j = AbstractC7333p.m15780j(Integer.valueOf(R.drawable.ic_cir_swallet), Integer.valueOf(R.drawable.ic_cir_add_event_chooser), Integer.valueOf(R.drawable.ic_cir_scalendar), Integer.valueOf(R.drawable.ic_cir_reminder), Integer.valueOf(R.drawable.ic_cir_creative_studio), Integer.valueOf(R.drawable.ic_cir_spotify));
                CommonUtil commonUtil = CommonUtil.f12429a;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
                Iterator it = listM15780j.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    commonUtil.getClass();
                    arrayList.add(CommonUtil.m6081b(iIntValue));
                }
                return arrayList;
            case 4:
                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                return unit;
            case 5:
                PinScreenController.f13591i2 = true;
                return unit;
            case 6:
                return VexFwkBitmap.maxGpuBitmapSize_delegate$lambda$1();
            case 7:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 8:
                try {
                    Method method = (Method) C5080c.f23902d.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 9:
                return Unit.f28134a;
            case 10:
                return VexFwkPortraitBokehEffect.bokehEffectVersion_delegate$lambda$18();
            case 11:
                return Boolean.valueOf(VexFwkPortraitBokehEffect.isAvailable_delegate$lambda$19());
            case 12:
                return Boolean.valueOf(VexFwkPortraitBokehEffect.isSegmentationMapSupported_delegate$lambda$21());
            case 13:
                int i12 = OverlayView.f12705s2;
                return unit;
            case 14:
                return Boolean.valueOf(VexFwkDepthMapProcessor.isAvailable_delegate$lambda$8());
            case 15:
                return unit;
            case 16:
                return Boolean.valueOf(VexFwkFocalLengthProcessor.isAvailable_delegate$lambda$8());
            case 17:
                return Boolean.valueOf(VexFwkFrcRunner.isAvailable_delegate$lambda$8());
            case 18:
                return VexFwkFrcRunner.availableUpsampleFactors_delegate$lambda$10();
            case 19:
                int i13 = LongPressGestureHandler.f11342p;
                return unit;
            case 20:
                int i14 = MocrTableSolutionAdapter.f17523e;
                return new MocrTableDetector();
            case 21:
                int i15 = MocrTableSolutionAdapter.f17523e;
                return new DocumentDewarper();
            case 22:
                int i16 = ScrollInjector.f11497m;
                int[] deviceIds = InputDevice.getDeviceIds();
                AbstractC6405j.m14277e(deviceIds, "getDeviceIds(...)");
                for (int i17 : deviceIds) {
                    InputDevice device = InputDevice.getDevice(i17);
                    if (device != null && device.supportsSource(4098)) {
                        numValueOf = Integer.valueOf(i17);
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
                    }
                }
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
            case 23:
                return VexImageTranslatorPool.Companion.getV1Instance$lambda$6$lambda$4();
            case 24:
                return Integer.valueOf(Rune.semPlatformInt_delegate$lambda$1());
            case 25:
                return Boolean.valueOf(Rune.SUPPORT_AFTER_ONE_UI_9_5_delegate$lambda$2());
            case 26:
                return Boolean.valueOf(Rune.SUPPORT_VEX_delegate$lambda$3());
            case 27:
                return Unit.f28134a;
            case 28:
                return Unit.f28134a;
            default:
                return Integer.valueOf(com.samsung.android.app.sdk.deepsky.textextraction.util.Rune.m5447x4793c19());
        }
    }

    public /* synthetic */ C4291c(C0244b c0244b) {
        this.f21547a = 15;
    }
}
