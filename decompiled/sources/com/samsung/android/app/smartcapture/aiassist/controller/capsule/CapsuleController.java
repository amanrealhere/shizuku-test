package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.button.TranslateButtonClickListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.CapsuleAdaptorFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ToolbarLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.positionselector.CapsulePosition;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.feedback.FeedbackController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p015ak.C0270e;
import p021ay.C0901l;
import p083d4.C3903p0;
import p491v.RunnableC10523f1;
import p534wx.AbstractC11564l;
import p546xa.C11991n0;
import p552xg.C12026c;
import p552xg.C12028e;
import th.RunnableC9794b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleController {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f10768B = 0;

    /* JADX INFO: renamed from: A */
    public RectF f10769A;

    /* JADX INFO: renamed from: a */
    public final TextExtractionViewModel f10770a;

    /* JADX INFO: renamed from: b */
    public final OverlayViewController f10771b;

    /* JADX INFO: renamed from: c */
    public final RunnableC9794b f10772c;

    /* JADX INFO: renamed from: d */
    public final View f10773d;

    /* JADX INFO: renamed from: e */
    public final TextButtonToggleController f10774e;

    /* JADX INFO: renamed from: f */
    public final TranslateButtonClickListener f10775f;

    /* JADX INFO: renamed from: g */
    public final TextButtonManager f10776g;

    /* JADX INFO: renamed from: h */
    public final ScreenAiViewModel f10777h;

    /* JADX INFO: renamed from: i */
    public final Function0 f10778i;

    /* JADX INFO: renamed from: j */
    public final WeakReference f10779j;

    /* JADX INFO: renamed from: k */
    public final ActionLayoutManager f10780k;

    /* JADX INFO: renamed from: l */
    public ToolbarContainer f10781l;

    /* JADX INFO: renamed from: m */
    public long f10782m;

    /* JADX INFO: renamed from: n */
    public final int f10783n;

    /* JADX INFO: renamed from: o */
    public final MoreCapsuleController f10784o;

    /* JADX INFO: renamed from: p */
    public final LoggerBase f10785p;

    /* JADX INFO: renamed from: q */
    public EntityCapsuleConverter f10786q;

    /* JADX INFO: renamed from: r */
    public SelectedDataType f10787r;

    /* JADX INFO: renamed from: s */
    public final LinkedList f10788s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f10789t;

    /* JADX INFO: renamed from: u */
    public final ArrayList f10790u;

    /* JADX INFO: renamed from: v */
    public final HashMap f10791v;

    /* JADX INFO: renamed from: w */
    public final AiCraftLoggingManager f10792w;

    /* JADX INFO: renamed from: x */
    public final FeedbackController f10793x;

    /* JADX INFO: renamed from: y */
    public Runnable f10794y;

    /* JADX INFO: renamed from: z */
    public final C12026c f10795z;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleController$Companion;", "", "<init>", "()V", "CAPSULE_CONTAINER_INTO_MORE_BUTTON", "", "CAPSULE_SEPARATOR", "", "INVALID_TOUCH_EVENT_TIME", "", "AI_DRAWING_CAPSULE_THRESHOLD", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public CapsuleController(Context context, TextExtractionViewModel textExtractionViewModel, OverlayViewController overlayViewController, RunnableC9794b runnableC9794b, View rootView, TextButtonToggleController textButtonToggleController, TranslateButtonClickListener translateButtonClickListener, TextButtonManager textButtonManager, ScreenAiViewModel screenAiViewModel, Function0 function0) {
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        this.f10770a = textExtractionViewModel;
        this.f10771b = overlayViewController;
        this.f10772c = runnableC9794b;
        this.f10773d = rootView;
        this.f10774e = textButtonToggleController;
        this.f10775f = translateButtonClickListener;
        this.f10776g = textButtonManager;
        this.f10777h = screenAiViewModel;
        this.f10778i = function0;
        WeakReference weakReference = new WeakReference(context);
        this.f10779j = weakReference;
        ActionLayoutManager actionLayoutManager = new ActionLayoutManager(context, rootView, textExtractionViewModel, new C0901l(7, this));
        this.f10780k = actionLayoutManager;
        actionLayoutManager.f10724j.f10712c = new C12028e(this, 0);
        this.f10783n = context.getResources().getInteger(R.integer.ai_select_display_capsule_max_count);
        this.f10784o = new MoreCapsuleController(weakReference, actionLayoutManager);
        Logger.f13199a.getClass();
        this.f10785p = Logger.Companion.m6513b("CapsuleController");
        ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
        this.f10787r = SelectedDataType.UNDEFINED;
        this.f10788s = new LinkedList();
        this.f10789t = new ArrayList();
        this.f10790u = new ArrayList();
        this.f10791v = new HashMap();
        LinearLayout feedbackContainer = (LinearLayout) rootView.findViewById(R.id.feedback_container);
        AiCraftLoggingManager.f11962c.getClass();
        this.f10792w = AiCraftLoggingManager.Companion.m5959a(context);
        AbstractC6405j.m14277e(feedbackContainer, "feedbackContainer");
        this.f10793x = new FeedbackController(context, feedbackContainer, new C12028e(this, 1));
        this.f10794y = new RunnableC2794a(15);
        this.f10795z = new C12026c(this, 2);
        this.f10769A = new RectF();
    }

    /* JADX INFO: renamed from: d */
    public static void m5671d(CapsuleController capsuleController) {
        MoreButtonLayout moreButtonLayout = capsuleController.f10780k.f10727m.f11073i;
        MoreMenuDrawHelper moreMenuDrawHelper = moreButtonLayout.f12816e;
        if (moreMenuDrawHelper != null) {
            ArrayList arrayList = moreMenuDrawHelper.f11045h;
            if (moreMenuDrawHelper.f11044g != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((CapsuleStatusObservable) it.next()).mo5730b();
                }
                arrayList.clear();
                CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) moreMenuDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
                AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                AbstractC6405j.m14275c(customMaxHeightScrollView);
                boolean z9 = moreMenuDrawHelper.f11048k;
                C0270e c0270e = new C0270e(1, customMaxHeightScrollView, moreMenuDrawHelper);
                aiSelectAnimator.getClass();
                AiSelectAnimator.m6111d(customMaxHeightScrollView, z9, c0270e);
            }
        }
        moreButtonLayout.f12816e = null;
        capsuleController.m5675e(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m5672a(Capsule sourceCapsule) {
        List list;
        Object next;
        BasicCapsuleView basicCapsuleView;
        TextView textView;
        ArrayList arrayList;
        AbstractC6405j.m14278f(sourceCapsule, "sourceCapsule");
        boolean z9 = Rune.f12992A0;
        LoggerBase loggerBase = this.f10785p;
        ArrayList arrayList2 = this.f10789t;
        AbstractCapsuleAdaptor abstractCapsuleAdaptorM5728a = null;
        if (!z9) {
            if (arrayList2 != null && arrayList2.isEmpty()) {
                arrayList = null;
                break;
            }
            Iterator it = arrayList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (AbstractC6405j.m14274b(((Capsule) it.next()).getF12014e(), sourceCapsule.getF12014e())) {
                        arrayList = arrayList2;
                        break;
                    }
                } else {
                    arrayList = null;
                    break;
                }
            }
            if (arrayList != null) {
                loggerBase.mo6511c(AbstractC2834b.m8493j("This capsule [", sourceCapsule.getF12014e(), "] is duplicated."), new Object[0]);
                return;
            }
        }
        boolean z11 = sourceCapsule instanceof EntityCapsule;
        ArrayList arrayList3 = this.f10790u;
        if (z11) {
            EntityCapsule entityCapsule = (EntityCapsule) sourceCapsule;
            ActionType actionType = entityCapsule.f12030f;
            HashMap map = this.f10791v;
            if (!map.containsKey(actionType) || map.get(actionType) == null || (list = (List) map.get(actionType)) == null || !(!list.isEmpty())) {
                map.put(actionType, AbstractC7333p.m15782l(sourceCapsule));
            } else {
                List list2 = (List) map.get(actionType);
                if (list2 != null) {
                    list2.add(sourceCapsule);
                }
                if (!Rune.f12992A0) {
                    return;
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) next;
                    if ((abstractCapsuleAdaptor instanceof EntityCapsuleAdaptor) && ((EntityCapsuleAdaptor) abstractCapsuleAdaptor).getF10880l().f12030f == actionType) {
                        break;
                    }
                }
                AbstractCapsuleAdaptor abstractCapsuleAdaptor2 = (AbstractCapsuleAdaptor) next;
                if (abstractCapsuleAdaptor2 != null) {
                    EntityCapsuleAdaptor entityCapsuleAdaptor = (EntityCapsuleAdaptor) abstractCapsuleAdaptor2;
                    ArrayList<EntityCapsule> arrayList4 = entityCapsuleAdaptor.f10885q;
                    if (arrayList4 == null || !arrayList4.isEmpty()) {
                        for (EntityCapsule entityCapsule2 : arrayList4) {
                            if (AbstractC6405j.m14274b(entityCapsule2.f12032h, entityCapsule.f12032h) && AbstractC6405j.m14274b(entityCapsule2.f12033i, entityCapsule.f12033i)) {
                                return;
                            }
                        }
                    }
                    arrayList4.add(entityCapsule);
                    if (arrayList4.size() < 2 || (basicCapsuleView = entityCapsuleAdaptor.f10868i) == null || (textView = (TextView) basicCapsuleView.findViewById(R.id.capture_ai_bottom_action_text)) == null) {
                        return;
                    }
                    textView.setText(entityCapsule.f12029e);
                    entityCapsuleAdaptor.m5732y();
                    float fM5715p = entityCapsuleAdaptor.m5715p(basicCapsuleView);
                    if (fM5715p > entityCapsuleAdaptor.f10869j) {
                        entityCapsuleAdaptor.m5710d(basicCapsuleView, textView);
                        fM5715p = entityCapsuleAdaptor.f10869j;
                    }
                    entityCapsuleAdaptor.f10869j = fM5715p;
                    View viewFindViewById = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action);
                    AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                    entityCapsuleAdaptor.m5720w((LinearLayout) viewFindViewById);
                    return;
                }
            }
        }
        Context context = (Context) this.f10779j.get();
        if (context != null) {
            CapsuleAdaptorFactory.f10877a.getClass();
            abstractCapsuleAdaptorM5728a = CapsuleAdaptorFactory.m5728a(context, sourceCapsule, this.f10772c, true, this.f10795z);
        }
        CapsulePriority.INSTANCE.getClass();
        CapsulePriority capsulePriorityM5686a = CapsulePriority.Companion.m5686a(sourceCapsule);
        int position = CapsulePosition.FIRST.getPosition();
        loggerBase.m6514d("[Start] capsule(" + sourceCapsule.getF12014e() + " priority is " + capsulePriorityM5686a.ordinal(), new Object[0]);
        Iterator it3 = arrayList2.iterator();
        AbstractC6405j.m14277e(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next2 = it3.next();
            AbstractC6405j.m14277e(next2, "next(...)");
            Capsule capsule = (Capsule) next2;
            CapsulePriority.INSTANCE.getClass();
            CapsulePriority capsulePriorityM5686a2 = CapsulePriority.Companion.m5686a(capsule);
            if (capsulePriorityM5686a2.compareTo(capsulePriorityM5686a) > 0) {
                break;
            }
            position++;
            String f12019e = sourceCapsule.getF12014e();
            int iOrdinal = capsulePriorityM5686a.ordinal();
            String f12019e2 = capsule.getF12014e();
            int iOrdinal2 = capsulePriorityM5686a2.ordinal();
            StringBuilder sbM171w = AbstractC0073a.m171w("[Check] capsule(", iOrdinal, f12019e, " , ", ") priority is lower than (");
            sbM171w.append(f12019e2);
            sbM171w.append(" , ");
            sbM171w.append(iOrdinal2);
            sbM171w.append("), modified order = ");
            sbM171w.append(position);
            loggerBase.m6514d(sbM171w.toString(), new Object[0]);
        }
        loggerBase.m6514d("[Result] capsule(" + sourceCapsule.getF12014e() + " order is " + position, new Object[0]);
        int i11 = this.f10783n;
        if (position >= i11) {
            loggerBase.m6514d(AbstractC2834b.m8493j("[Result] capsule(", sourceCapsule.getF12014e(), " order is over than MAX capsule size"), new Object[0]);
            position = -1;
        }
        ActionLayoutManager actionLayoutManager = this.f10780k;
        MoreCapsuleController moreCapsuleController = this.f10784o;
        if (position == -1) {
            if (abstractCapsuleAdaptorM5728a != null) {
                abstractCapsuleAdaptorM5728a.f10866g = false;
            }
            moreCapsuleController.m5704a(sourceCapsule, abstractCapsuleAdaptorM5728a, true);
            m5673b();
            actionLayoutManager.m5662c(arrayList3, this.f10769A);
            return;
        }
        int i12 = 1;
        if (arrayList2.size() > position) {
            while (arrayList2.size() >= i11) {
                m5677g(arrayList2.size() - i12);
                i12 = 1;
            }
        }
        if (abstractCapsuleAdaptorM5728a != null) {
            if (position >= i11) {
                int i13 = MoreCapsuleController.f10849e;
                moreCapsuleController.m5704a(sourceCapsule, abstractCapsuleAdaptorM5728a, false);
                return;
            }
            String strMo5551s = abstractCapsuleAdaptorM5728a.mo5551s();
            long j11 = sourceCapsule.f12027d;
            StringBuilder sbM171w2 = AbstractC0073a.m171w("View created, capsule = ", position, strMo5551s, ", order = ", ", time = ");
            sbM171w2.append(j11);
            loggerBase.m6514d(sbM171w2.toString(), new Object[0]);
            actionLayoutManager.getClass();
            CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
            capsuleLayoutManager.getClass();
            LinearLayout linearLayout = capsuleLayoutManager.f11071g;
            BasicCapsuleView basicCapsuleViewMo5546h = abstractCapsuleAdaptorM5728a.mo5546h(linearLayout, position);
            if (basicCapsuleViewMo5546h != null) {
                basicCapsuleViewMo5546h.setCreatedEventTime(sourceCapsule.f12027d);
            }
            if (basicCapsuleViewMo5546h != null) {
                arrayList3.add(position, abstractCapsuleAdaptorM5728a);
                arrayList2.add(position, sourceCapsule);
                this.f10788s.add(position, basicCapsuleViewMo5546h);
                boolean zM5661b = actionLayoutManager.m5661b(arrayList3, this.f10787r, abstractCapsuleAdaptorM5728a, new C12026c(this, 1));
                m5684n();
                if (zM5661b) {
                    loggerBase.mo6511c(AbstractC2834b.m8493j("this capsule ", abstractCapsuleAdaptorM5728a.mo5551s(), " is moved into more button"), new Object[0]);
                } else {
                    abstractCapsuleAdaptorM5728a.mo5712g(linearLayout, basicCapsuleViewMo5546h, position);
                    actionLayoutManager.m5662c(arrayList3, this.f10769A);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5673b() {
        this.f10780k.m5661b(this.f10790u, this.f10787r, null, new C12026c(this, 0));
        m5684n();
    }

    /* JADX INFO: renamed from: c */
    public final void m5674c(boolean z9) {
        ActionLayoutManager actionLayoutManager = this.f10780k;
        if (z9) {
            CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
            FrameLayout frameLayout = capsuleLayoutManager.f11067c;
            frameLayout.setVisibility(4);
            frameLayout.removeOnLayoutChangeListener(capsuleLayoutManager.f11076l);
            capsuleLayoutManager.f11073i.setVisibility(4);
            capsuleLayoutManager.f11068d = false;
            capsuleLayoutManager.f11071g.removeAllViews();
            ToolbarLayoutManager toolbarLayoutManager = actionLayoutManager.f10726l;
            FrameLayout frameLayout2 = toolbarLayoutManager.f11083c;
            if (frameLayout2 != null) {
                AddToMyCollectionFtuTooltip.f11233a.getClass();
                AddToMyCollectionFtuTooltip.m5796b(frameLayout2);
            }
            toolbarLayoutManager.m5780c().removeAllViews();
            OutGlowCapsuleHelper.f11277a.m5811c();
        }
        this.f10793x.f11319a.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f10790u;
        for (Object obj : arrayList2) {
            if (obj instanceof CapsuleStatusObservable) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((CapsuleStatusObservable) it.next()).mo5730b();
        }
        MoreButtonLayout moreButtonLayout = actionLayoutManager.f10727m.f11073i;
        MoreMenuDrawHelper moreMenuDrawHelper = moreButtonLayout.f12816e;
        if (moreMenuDrawHelper != null) {
            ArrayList arrayList3 = moreMenuDrawHelper.f11045h;
            if (moreMenuDrawHelper.f11044g != null) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    ((CapsuleStatusObservable) it2.next()).mo5730b();
                }
                arrayList3.clear();
                CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) moreMenuDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
                AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                AbstractC6405j.m14275c(customMaxHeightScrollView);
                boolean z11 = moreMenuDrawHelper.f11048k;
                C0270e c0270e = new C0270e(1, customMaxHeightScrollView, moreMenuDrawHelper);
                aiSelectAnimator.getClass();
                AiSelectAnimator.m6111d(customMaxHeightScrollView, z11, c0270e);
            }
        }
        moreButtonLayout.f12816e = null;
        this.f10789t.clear();
        this.f10788s.clear();
        arrayList2.clear();
        this.f10791v.clear();
        this.f10787r = SelectedDataType.UNDEFINED;
        MoreCapsuleController moreCapsuleController = this.f10784o;
        moreCapsuleController.f10852c.clear();
        moreCapsuleController.f10853d.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m5675e(AbstractCapsuleAdaptor abstractCapsuleAdaptor) {
        ArrayList<CapsuleStatusObservable> arrayList = new ArrayList();
        for (Object obj : this.f10790u) {
            if (obj instanceof CapsuleStatusObservable) {
                arrayList.add(obj);
            }
        }
        for (CapsuleStatusObservable capsuleStatusObservable : arrayList) {
            if (abstractCapsuleAdaptor != capsuleStatusObservable) {
                capsuleStatusObservable.mo5730b();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5676f(ArrayList arrayList, boolean z9) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Capsule) obj).f12027d == this.f10782m) {
                arrayList2.add(obj);
            }
        }
        if (arrayList.isEmpty() || !arrayList2.isEmpty()) {
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new CapsuleController$displayCapsules$1(this, arrayList2, null)).m6492d(new CapsuleController$displayCapsules$2(this, z9, null)), null, null, 15);
        } else {
            this.f10785p.mo6511c("Skip capsules created by a previous touch event", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5677g(int i11) {
        ArrayList arrayList = this.f10789t;
        Object obj = arrayList.get(i11);
        AbstractC6405j.m14277e(obj, "get(...)");
        Capsule capsule = (Capsule) obj;
        LinkedList linkedList = this.f10788s;
        Object obj2 = linkedList.get(i11);
        AbstractC6405j.m14277e(obj2, "get(...)");
        BasicCapsuleView basicCapsuleView = (BasicCapsuleView) obj2;
        ArrayList arrayList2 = this.f10790u;
        AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) arrayList2.get(i11);
        this.f10785p.mo6509a(AbstractC2834b.m8493j("capsule ", capsule.getF12014e(), " is removed on view and move into More layout"), new Object[0]);
        arrayList.remove(i11);
        this.f10784o.m5704a(capsule, abstractCapsuleAdaptor, true);
        CapsuleLayoutManager capsuleLayoutManager = this.f10780k.f10727m;
        capsuleLayoutManager.getClass();
        capsuleLayoutManager.f11071g.removeView(basicCapsuleView);
        linkedList.remove(basicCapsuleView);
        abstractCapsuleAdaptor.f10866g = false;
        CapsuleAnimationHandler capsuleAnimationHandler = abstractCapsuleAdaptor.f10864e;
        if (capsuleAnimationHandler != null) {
            if (capsuleAnimationHandler == null) {
                AbstractC6405j.m14283k("capsuleAnimationHandler");
                throw null;
            }
            AnimatorSet animatorSet = capsuleAnimationHandler.f10733d;
            if (animatorSet == null) {
                AbstractC6405j.m14283k("animationSet");
                throw null;
            }
            animatorSet.cancel();
            AnimatorSet animatorSet2 = capsuleAnimationHandler.f10733d;
            if (animatorSet2 == null) {
                AbstractC6405j.m14283k("animationSet");
                throw null;
            }
            animatorSet2.removeAllListeners();
        }
        arrayList2.remove(abstractCapsuleAdaptor);
        m5673b();
    }

    /* JADX INFO: renamed from: h */
    public final void m5678h(RectF drawingBoundaryRect) {
        AbstractC6405j.m14278f(drawingBoundaryRect, "drawingBoundaryRect");
        this.f10769A = drawingBoundaryRect;
        C11991n0 c11991n0 = new C11991n0(1, this);
        RunnableC10523f1 runnableC10523f1 = new RunnableC10523f1(8, this);
        ActionLayoutManager actionLayoutManager = this.f10780k;
        actionLayoutManager.getClass();
        CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
        capsuleLayoutManager.getClass();
        MoreButtonLayout moreButtonLayout = capsuleLayoutManager.f11073i;
        moreButtonLayout.setVisibility(4);
        moreButtonLayout.setOnServiceCloseCallback(this.f10772c);
        moreButtonLayout.setCapsuleListSupplier(c11991n0);
        moreButtonLayout.setDismissCapsuleDialogCallback(runnableC10523f1);
        TextButtonManager textButtonManager = this.f10776g;
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        capsuleLayoutManager.getClass();
        capsuleLayoutManager.f11069e = textButtonManager;
        Rune.f13043a.getClass();
        final int i11 = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: xg.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CapsuleController f45822b;

            {
                this.f45822b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                switch (i11) {
                    case 0:
                        CapsuleController capsuleController = this.f45822b;
                        capsuleController.f10785p.mo6511c("text Button On", new Object[0]);
                        if (view instanceof TextButtonLayout) {
                            capsuleController.f10774e.m5651c();
                        }
                        break;
                    default:
                        CapsuleController capsuleController2 = this.f45822b;
                        capsuleController2.f10785p.mo6511c("text Button Off", new Object[0]);
                        if (view instanceof TextButtonLayout) {
                            capsuleController2.f10776g.f10854a = 2;
                            capsuleController2.f10774e.m5650b(false);
                        }
                        break;
                }
            }
        };
        final int i12 = 1;
        View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: xg.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CapsuleController f45822b;

            {
                this.f45822b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                switch (i12) {
                    case 0:
                        CapsuleController capsuleController = this.f45822b;
                        capsuleController.f10785p.mo6511c("text Button On", new Object[0]);
                        if (view instanceof TextButtonLayout) {
                            capsuleController.f10774e.m5651c();
                        }
                        break;
                    default:
                        CapsuleController capsuleController2 = this.f45822b;
                        capsuleController2.f10785p.mo6511c("text Button Off", new Object[0]);
                        if (view instanceof TextButtonLayout) {
                            capsuleController2.f10776g.f10854a = 2;
                            capsuleController2.f10774e.m5650b(false);
                        }
                        break;
                }
            }
        };
        capsuleLayoutManager.getClass();
        capsuleLayoutManager.f11074j.setOnListener(onClickListener);
        capsuleLayoutManager.getClass();
        capsuleLayoutManager.f11074j.setOffListener(onClickListener2);
    }

    /* JADX INFO: renamed from: i */
    public final void m5679i(RectF boundaryRect, SelectedDataType selectedDataType) {
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        if (SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE == null) {
            m5674c(false);
        } else {
            m5674c(true);
        }
        m5678h(boundaryRect);
        this.f10787r = selectedDataType;
        Rune.f13043a.getClass();
        if (!Rune.f13047b0 || selectedDataType == SelectedDataType.TEXT_ONLY) {
            return;
        }
        WeakReference weakReference = this.f10779j;
        Context context = (Context) weakReference.get();
        InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
        if (!DeviceUtils.m6300Y((Context) weakReference.get()) || inputMethodManager == null) {
            return;
        }
        inputMethodManager.semForceHideSoftInput();
    }

    /* JADX INFO: renamed from: j */
    public final void m5680j(boolean z9) {
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new CapsuleController$setTranslateLoadingVisible$1(this, z9, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: k */
    public final void m5681k(boolean z9, boolean z11) {
        ActionLayoutManager actionLayoutManager = this.f10780k;
        int visibility = actionLayoutManager.f10727m.f11067c.getVisibility();
        LoggerBase loggerBase = this.f10785p;
        if (visibility == 0 && !z9) {
            loggerBase.mo6510b("capsule layout is already visible", new Object[0]);
            return;
        }
        if (actionLayoutManager.f10727m.f11070f && DeviceUtils.m6300Y((Context) this.f10779j.get()) && !z9) {
            loggerBase.mo6511c("skip showCapsuleLayout for writing assist", new Object[0]);
        } else {
            m5683m();
            m5682l(z11);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5682l(boolean z9) {
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new CapsuleController$showCapsuleLayoutInternal$1(this, z9, null)).m6490b(new CapsuleController$showCapsuleLayoutInternal$2(this, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: m */
    public final void m5683m() {
        Object obj;
        CapsuleLayoutManager capsuleLayoutManager = this.f10780k.f10727m;
        LinearLayout linearLayout = capsuleLayoutManager.f11071g;
        List listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20811d(new C3903p0(0, linearLayout), new Function1() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager$trimCapsuleViewByTime$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(obj2 instanceof BasicCapsuleView);
            }
        }));
        Iterator it = listM20819l.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long createdEventTime = ((BasicCapsuleView) next).getCreatedEventTime();
                do {
                    Object next2 = it.next();
                    long createdEventTime2 = ((BasicCapsuleView) next2).getCreatedEventTime();
                    if (createdEventTime < createdEventTime2) {
                        next = next2;
                        createdEventTime = createdEventTime2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        BasicCapsuleView basicCapsuleView = (BasicCapsuleView) obj;
        if (basicCapsuleView != null) {
            long createdEventTime3 = basicCapsuleView.getCreatedEventTime();
            ArrayList<BasicCapsuleView> arrayList = new ArrayList();
            for (Object obj2 : listM20819l) {
                if (((BasicCapsuleView) obj2).getCreatedEventTime() != createdEventTime3) {
                    arrayList.add(obj2);
                }
            }
            for (BasicCapsuleView basicCapsuleView2 : arrayList) {
                LoggerBase loggerBase = capsuleLayoutManager.f11066b;
                StringBuilder sbM169u = AbstractC0073a.m169u(basicCapsuleView2.getCreatedEventTime(), "remove capsule, timestamp ", " < ");
                sbM169u.append(createdEventTime3);
                loggerBase.m6514d(sbM169u.toString(), new Object[0]);
                linearLayout.removeView(basicCapsuleView2);
            }
        }
        int size = this.f10789t.size() - 1;
        int i11 = this.f10783n;
        if (i11 > size) {
            return;
        }
        while (true) {
            m5677g(size);
            if (size == i11) {
                return;
            } else {
                size--;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5684n() {
        BasicCapsuleView basicCapsuleView;
        for (AbstractCapsuleAdaptor abstractCapsuleAdaptor : this.f10790u) {
            if (abstractCapsuleAdaptor.f10866g && (basicCapsuleView = abstractCapsuleAdaptor.f10868i) != null) {
                View viewFindViewById = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action);
                AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                abstractCapsuleAdaptor.m5720w((LinearLayout) viewFindViewById);
            }
        }
    }
}
