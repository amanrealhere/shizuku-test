package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.constant.CapsuleConstants;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveQrCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.QrCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.RunnableC0129f;
import p099dq.C4010a;
import p219ii.C5676a;
import p219ii.RunnableC5677b;
import p474u9.AbstractC10177l0;
import p526wg.C11449a;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/BarcodeEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BarcodeEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: a */
    public final DataCollector f11523a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiFeature f11524b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11525c;

    /* JADX INFO: renamed from: d */
    public AiSelectMainLayoutBinding f11526d;

    /* JADX INFO: renamed from: e */
    public TextExtractionViewModel f11527e;

    /* JADX INFO: renamed from: f */
    public C11449a f11528f;

    public BarcodeEntityHandler(DataCollector dataCollector) {
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11523a = dataCollector;
        this.f11524b = ScreenAiFeature.BARCODE_DETECTION;
        Logger.f13199a.getClass();
        this.f11525c = Logger.Companion.m6513b("BarcodeEntityHandler");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11575b() {
        return this.f11524b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        AbstractC6405j.m14278f(list, "list");
        final ?? r5 = 0;
        if (this.f11526d == null || this.f11527e == null || this.f11528f == null) {
            this.f11525c.mo6510b("BarcodeEntityHandler is not initialized", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof BarcodeEntity) {
                arrayList.add(obj);
            }
        }
        C11449a c11449a = this.f11528f;
        if (c11449a == null) {
            AbstractC6405j.m14283k("screenBoundaryInfoProvider");
            throw null;
        }
        ScreenBoundaryInfo screenBoundaryInfo = (ScreenBoundaryInfo) c11449a.invoke();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            BarcodeEntity barcodeEntity = (BarcodeEntity) obj2;
            CapsuleConstants.f10220a.getClass();
            if (CapsuleConstants.f10221b.contains(barcodeEntity.f16651e) && !barcodeEntity.f16654h.f16655a.isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        Rect rectM19436b = AbstractC10177l0.m19436b(new RectF(screenBoundaryInfo.m5975e(), screenBoundaryInfo.m5980j(), screenBoundaryInfo.m5976f(), screenBoundaryInfo.m5971a()));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((BarcodeEntity) it.next()).f16647a.intersect(rectM19436b);
        }
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13034V0.getValue()).booleanValue()) {
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f11526d;
            if (aiSelectMainLayoutBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            PreInteractionView preInteractionView = aiSelectMainLayoutBinding.f11951r2;
            TextExtractionViewModel textExtractionViewModel = this.f11527e;
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            preInteractionView.setTextExtractionViewModel(textExtractionViewModel);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f11526d;
            if (aiSelectMainLayoutBinding2 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            PreInteractionView preInteractionView2 = aiSelectMainLayoutBinding2.f11951r2;
            ArrayList arrayList3 = preInteractionView2.f12756Q;
            if (preInteractionView2.textExtractionViewModel != null) {
                TextExtractionViewModel textExtractionViewModel2 = preInteractionView2.getTextExtractionViewModel();
                textExtractionViewModel2.getClass();
                TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel2.f11878Q;
                if (textExtractionViewHelper == null) {
                    AbstractC6405j.m14283k("textExtractionViewHelper");
                    throw null;
                }
                textExtractionViewHelper.m5931d(arrayList2);
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    ((ProactiveCapsuleInterface) it2.next()).mo5735c(preInteractionView2);
                }
                arrayList3.clear();
                ArrayList arrayListM15782l = AbstractC7333p.m15782l(preInteractionView2.getContextualCapsulesPlacementRect());
                for (BarcodeEntity barcodeEntity2 : AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(arrayList2, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView$displayBarcodeCapsule$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        BarcodeEntity barcodeEntity3 = (BarcodeEntity) obj4;
                        BarcodeEntity barcodeEntity4 = (BarcodeEntity) obj3;
                        return AbstractC11726g0.m21021b(Integer.valueOf(barcodeEntity3.f16647a.height() * barcodeEntity3.f16647a.width()), Integer.valueOf(barcodeEntity4.f16647a.height() * barcodeEntity4.f16647a.width()));
                    }
                }), 5)) {
                    String strConcat = barcodeEntity2.f16654h.f16659e;
                    if (strConcat.length() > 30) {
                        strConcat = AbstractC12165o.m21668W(27, strConcat).concat("...");
                    }
                    QrCapsule qrCapsule = new QrCapsule(strConcat, ActionType.OTHER, CapsuleAction.QR_CODE, new C5676a(barcodeEntity2, preInteractionView2));
                    Context context = preInteractionView2.getContext();
                    AbstractC6405j.m14277e(context, "getContext(...)");
                    CommonUtil.f12429a.getClass();
                    final ProactiveQrCapsuleAdaptor proactiveQrCapsuleAdaptor = new ProactiveQrCapsuleAdaptor(context, new BasicCapsule(qrCapsule.f12063e, qrCapsule.f12024a, qrCapsule.f12025b, CommonUtil.m6081b(R.drawable.ai_select_qr_capsule_icon), qrCapsule.f12066h), new RunnableC5677b(preInteractionView2, r5), new C4010a(25), new RunnableC0129f(27, preInteractionView2, barcodeEntity2));
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.ai_select_capsule_proactive_qr_capsule_view, preInteractionView2, (boolean) r5);
                    AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView");
                    BasicCapsuleView basicCapsuleView = (BasicCapsuleView) viewInflate;
                    View viewFindViewById = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action);
                    AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                    proactiveQrCapsuleAdaptor.f10873m = (LinearLayout) viewFindViewById;
                    View viewFindViewById2 = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action_icon);
                    BasicCapsule basicCapsule = proactiveQrCapsuleAdaptor.f10900q;
                    Uri uri = basicCapsule.f12022h;
                    String str = basicCapsule.f12019e;
                    ((ImageView) viewFindViewById2).setImageURI(uri);
                    AbstractC6405j.m14277e(viewFindViewById2, "apply(...)");
                    proactiveQrCapsuleAdaptor.f10875o = (ImageView) viewFindViewById2;
                    FocusStrokeUtil.f12431a.getClass();
                    FocusStrokeUtil.m6087a(basicCapsuleView, r5);
                    basicCapsuleView.setOnClickListener(new View.OnClickListener() { // from class: yg.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i11 = r5;
                            ProactiveQrCapsuleAdaptor proactiveQrCapsuleAdaptor2 = proactiveQrCapsuleAdaptor;
                            switch (i11) {
                                case 0:
                                    int i12 = ProactiveQrCapsuleAdaptor.f10899v;
                                    if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                        proactiveQrCapsuleAdaptor2.mo5718u();
                                        break;
                                    }
                                    break;
                                case 1:
                                    int i13 = ProactiveQrCapsuleAdaptor.f10899v;
                                    if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                        proactiveQrCapsuleAdaptor2.f10901r.run();
                                        break;
                                    }
                                    break;
                                default:
                                    int i14 = ProactiveQrCapsuleAdaptor.f10899v;
                                    if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                        proactiveQrCapsuleAdaptor2.f10901r.run();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    FrameLayout frameLayout = (FrameLayout) basicCapsuleView.findViewById(R.id.capture_ai_qr_expand_button);
                    final int i11 = 1;
                    if (frameLayout != null) {
                        FocusStrokeUtil.m6087a(frameLayout, true);
                        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: yg.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i12 = i11;
                                ProactiveQrCapsuleAdaptor proactiveQrCapsuleAdaptor2 = proactiveQrCapsuleAdaptor;
                                switch (i12) {
                                    case 0:
                                        int i13 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.mo5718u();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i14 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.f10901r.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        int i15 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.f10901r.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        frameLayout.setTooltipText(frameLayout.getContext().getString(R.string.ai_select_qr_option_button));
                        frameLayout.setContentDescription(frameLayout.getContext().getString(R.string.ai_select_qr_option_button));
                        ViewHelper.m6754a(frameLayout);
                    }
                    FrameLayout frameLayout2 = (FrameLayout) basicCapsuleView.findViewById(R.id.capture_ai_padding_end);
                    if (frameLayout2 != 0) {
                        frameLayout2.setFocusable((boolean) r5);
                        final int i12 = 2;
                        frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: yg.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i13 = i12;
                                ProactiveQrCapsuleAdaptor proactiveQrCapsuleAdaptor2 = proactiveQrCapsuleAdaptor;
                                switch (i13) {
                                    case 0:
                                        int i14 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.mo5718u();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i15 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.f10901r.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        int i16 = ProactiveQrCapsuleAdaptor.f10899v;
                                        if (!proactiveQrCapsuleAdaptor2.m5736E()) {
                                            proactiveQrCapsuleAdaptor2.f10901r.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    basicCapsuleView.setTooltipText(str);
                    basicCapsuleView.setContentDescription(str);
                    ViewHelper.m6754a(basicCapsuleView);
                    AIPresenceView aIPresenceView = (AIPresenceView) basicCapsuleView.findViewById(R.id.nudgeView);
                    if (aIPresenceView != null) {
                        AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
                        if (preset != null) {
                            aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
                        }
                        aIPresenceView.setClipToOutline(true);
                        TypedValue typedValue = new TypedValue();
                        aIPresenceView.getContext().getTheme().resolveAttribute(R.attr.seslSmallTouchAnimator, typedValue, true);
                        aIPresenceView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(aIPresenceView.getContext(), typedValue.resourceId));
                    }
                    proactiveQrCapsuleAdaptor.mo5724D();
                    basicCapsuleView.invalidate();
                    proactiveQrCapsuleAdaptor.f10868i = basicCapsuleView;
                    Point point = new Point((int) proactiveQrCapsuleAdaptor.m5717r(basicCapsuleView), preInteractionView2.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_outline_height_width));
                    Rect rect = new Rect(barcodeEntity2.f16647a.centerX(), barcodeEntity2.f16647a.centerY(), barcodeEntity2.f16647a.centerX() + point.x, barcodeEntity2.f16647a.centerY() + point.y);
                    if (!preInteractionView2.m6169q(rect, arrayListM15782l)) {
                        rect = preInteractionView2.m6165l(new Point(barcodeEntity2.f16647a.centerX(), barcodeEntity2.f16647a.centerY()), point, arrayListM15782l);
                    }
                    if (rect != null) {
                        proactiveQrCapsuleAdaptor.mo5711f(preInteractionView2, basicCapsuleView, rect);
                        proactiveQrCapsuleAdaptor.f10903t = AbstractCapsuleAdaptor.m5709i(basicCapsuleView, rect);
                        proactiveQrCapsuleAdaptor.f10902s = true;
                        arrayList3.add(proactiveQrCapsuleAdaptor);
                        Rect rect2 = proactiveQrCapsuleAdaptor.f10903t;
                        if (rect2 != null) {
                            rect = rect2;
                        }
                        arrayListM15782l.add(rect);
                    }
                    r5 = 0;
                }
                DelayedSALoggingHelper.Companion companion = DelayedSALoggingHelper.f11966i;
                Context context2 = preInteractionView2.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                companion.getClass();
                DelayedSALoggingHelper.Companion.m5960a(context2).f11973f += arrayList3.size();
            }
        }
        KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(BarcodeEntity.class);
        DataCollector dataCollector = this.f11523a;
        dataCollector.m5993e(kClassMo14287b);
        dataCollector.m5989a(arrayList2);
        dataCollector.m5994f();
    }
}
