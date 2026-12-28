package p434ry;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.DeepSkyBarcodeSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p238j9.C6120d;
import p414r3.InterfaceC8834a;
import p546xa.C11990n;
import p546xa.C11994p;
import p546xa.C12000s;
import p546xa.C12006v;
import p578y9.AbstractC12308ac;
import p593yq.C12846z;
import py.C8348a;
import ua.C10332d;

/* JADX INFO: renamed from: ry.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9275a1 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38239a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f38240b;

    public /* synthetic */ C9275a1(int i11, Object obj) {
        this.f38239a = i11;
        this.f38240b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Iterable, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f38239a;
        boolean zContains = false;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f38240b;
        switch (i11) {
            case 0:
                C9283c1 c9283c1 = (C9283c1) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return c9283c1.f38253e[iIntValue] + ": " + c9283c1.mo17479m(iIntValue).mo17473g();
            case 1:
                C9328q1 c9328q1 = (C9328q1) obj2;
                C8348a buildClassSerialDescriptor = (C8348a) obj;
                AbstractC6405j.m14278f(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                C8348a.m17471a(buildClassSerialDescriptor, "first", c9328q1.f38328a.getDescriptor());
                C8348a.m17471a(buildClassSerialDescriptor, "second", c9328q1.f38329b.getDescriptor());
                C8348a.m17471a(buildClassSerialDescriptor, "third", c9328q1.f38330c.getDescriptor());
                return unit;
            case 2:
                AiSelectStateHandler aiSelectStateHandler = (AiSelectStateHandler) obj2;
                AbstractC6405j.m14278f((View) obj, "it");
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiSelectStateHandler.f11760b;
                LottieAnimationView aiSelectGuideIcon = aiSelectMainLayoutBinding.f11943j2;
                AbstractC6405j.m14277e(aiSelectGuideIcon, "aiSelectGuideIcon");
                LinearLayout aiSelectGuideContainer = aiSelectMainLayoutBinding.f11942i2;
                AbstractC6405j.m14277e(aiSelectGuideContainer, "aiSelectGuideContainer");
                aiSelectGuideContainer.setTranslationY((aiSelectGuideContainer.getHeight() / 2.0f) + (aiSelectGuideIcon.getHeight() / 2.0f) + aiSelectStateHandler.f11759a.getResources().getDimension(R.dimen.ai_select_guide_icon_text_gap_desktop));
                return unit;
            case 3:
                C10332d c10332d = (C10332d) obj2;
                RectF it = (RectF) obj;
                AbstractC6405j.m14278f(it, "it");
                if (!c10332d.f41453c.isEmpty()) {
                    c10332d.m19590b(it);
                }
                return unit;
            case 4:
                Context context = (Context) obj;
                DeepSkyBarcodeSolutionAdapter deepSkyBarcodeSolutionAdapter = DeepSkyBarcodeSolutionAdapter.f16972a;
                AbstractC6405j.m14278f(context, "context");
                return Boolean.valueOf(((Action) obj2).execute(context));
            case 5:
                Integer num = (Integer) obj;
                num.intValue();
                return (TufSignedMetadata) ((Map) obj2).get(num);
            case 6:
                MotionEvent event = (MotionEvent) obj;
                AbstractC6405j.m14278f(event, "event");
                ((TextButtonToggleController) obj2).m5652d(event);
                return unit;
            case 7:
                C12006v c12006v = (C12006v) obj2;
                String id2 = (String) obj;
                AbstractC6405j.m14278f(id2, "id");
                if (c12006v.f45736a) {
                    zContains = c12006v.f45710F2.contains(id2);
                } else {
                    C12000s c12000s = (C12000s) c12006v.f45752o2.get(id2);
                    if (c12000s != null && c12000s.f45685s && c12000s.f45667a.getAlpha() > 0.0f && !c12006v.f45727S2.contains(id2)) {
                        zContains = true;
                    }
                }
                return Boolean.valueOf(zContains);
            case 8:
                C11994p c11994p = (C11994p) obj2;
                RectF rectF = (RectF) obj;
                AbstractC6405j.m14278f(rectF, "rectF");
                Function1 function1 = c11994p.f45626e;
                Rect rect = new Rect();
                rectF.roundOut(rect);
                function1.invoke(rect);
                Rect rect2 = new Rect();
                rectF.roundOut(rect2);
                AbstractC12308ac.m21838b(rect2, c11994p);
                return unit;
            case 9:
                C12000s c12000s2 = (C12000s) obj2;
                RectF rectF2 = (RectF) obj;
                AbstractC6405j.m14278f(rectF2, "rectF");
                AbstractC12308ac.m21838b(new Rect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom), c12000s2.f45667a);
                int iWidth = (int) rectF2.width();
                c12000s2.f45662B = iWidth;
                C11990n c11990n = c12000s2.f45674h;
                if (c11990n != null) {
                    ?? r1 = c11990n.f45607c;
                    ?? r5 = c11990n.f45606b;
                    c11990n.f45608d = iWidth;
                    Iterator it2 = r5.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC8834a) it2.next()).mo654e(c11990n.f45609e, c11990n.f45608d);
                    }
                    Iterator it3 = r1.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC8834a) it3.next()).mo654e(c11990n.f45610f, c11990n.f45608d);
                    }
                }
                return unit;
            case 10:
                C12846z.f47547i.compareAndSet((C0915p1) obj2, null);
                return unit;
            case 11:
                return Boolean.valueOf(ViewTableResultViewDialog.dispatchTouchEvent$lambda$17((ViewTableResultViewDialog) obj2, (MotionEvent) obj));
            default:
                MlkitModelDownloadRequester mlkitModelDownloadRequester = (MlkitModelDownloadRequester) obj2;
                if (((C6120d) obj).f27228a == 0) {
                    mlkitModelDownloadRequester.f17064a.mo6509a("model already exists", new Object[0]);
                }
                return unit;
        }
    }
}
