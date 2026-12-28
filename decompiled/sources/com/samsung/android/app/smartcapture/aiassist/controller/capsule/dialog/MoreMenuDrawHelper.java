package com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.SemBlurInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleColor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsulePriority;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.CapsuleAdaptorFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.InvalidCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.RunnableC0127e;
import p545x9.AbstractC11726g0;
import p554xk.C12033a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/MoreMenuDrawHelper;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class MoreMenuDrawHelper {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f11037m = 0;

    /* JADX INFO: renamed from: a */
    public final View f11038a;

    /* JADX INFO: renamed from: b */
    public final List f11039b;

    /* JADX INFO: renamed from: c */
    public final Runnable f11040c;

    /* JADX INFO: renamed from: d */
    public final ViewGroup f11041d;

    /* JADX INFO: renamed from: e */
    public Context f11042e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f11043f;

    /* JADX INFO: renamed from: g */
    public View f11044g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f11045h;

    /* JADX INFO: renamed from: i */
    public boolean f11046i;

    /* JADX INFO: renamed from: j */
    public View f11047j;

    /* JADX INFO: renamed from: k */
    public boolean f11048k;

    /* JADX INFO: renamed from: l */
    public int f11049l;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/MoreMenuDrawHelper$Companion;", "", "<init>", "()V", "MORE_MENU_GLOW_CORNER_RADIUS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public MoreMenuDrawHelper(View view, List moreButtonCapsuleList, Runnable onServiceCloseCallback, ViewGroup viewGroup) {
        AbstractC6405j.m14278f(moreButtonCapsuleList, "moreButtonCapsuleList");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        this.f11038a = view;
        this.f11039b = moreButtonCapsuleList;
        this.f11040c = onServiceCloseCallback;
        this.f11041d = viewGroup;
        Logger.f13199a.getClass();
        this.f11043f = Logger.Companion.m6513b("MoreMenuDrawHelper");
        this.f11045h = new ArrayList();
        this.f11048k = true;
    }

    /* JADX INFO: renamed from: a */
    public SemBlurInfo mo5761a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Context m5762b() {
        Context context = this.f11042e;
        if (context != null) {
            return context;
        }
        AbstractC6405j.m14283k("context");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final CapsuleColor m5763c() {
        return new CapsuleColor(m5762b().getColor(R.color.more_menu_capsule_background), m5762b().getColor(R.color.capsule_tint_color), m5762b().getColor(R.color.capsule_toggle_on_background), m5762b().getColor(R.color.capsule_toggle_on_tint_color), m5762b().getColor(R.color.capsule_ripple_background_color));
    }

    /* JADX INFO: renamed from: d */
    public final View m5764d() {
        View view = this.f11044g;
        if (view != null) {
            return view;
        }
        AbstractC6405j.m14283k("mainMenuView");
        throw null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public Runnable getF11090p() {
        return this.f11040c;
    }

    /* JADX INFO: renamed from: f */
    public View getF11092r() {
        View viewFindViewById = getF11088n().findViewById(R.id.capture_ai_bottom_overflow_menu);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public View getF11088n() {
        return this.f11038a;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public ViewGroup getF11091q() {
        return this.f11041d;
    }

    /* JADX INFO: renamed from: i */
    public View mo5769i(LayoutInflater layoutInflater) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.ai_select_capsule_more_menu_layout, (ViewGroup) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public void m5770j() {
        Context context = getF11088n().getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        this.f11042e = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(m5762b());
        this.f11045h.clear();
        this.f11046i = false;
        View viewFindViewById = getF11091q().findViewById(R.id.capsule_root_layout);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        View viewMo5769i = mo5769i(layoutInflaterFrom);
        if (viewMo5769i == null) {
            this.f11043f.mo6509a("Failed to inflate main menu view", new Object[0]);
            return;
        }
        this.f11044g = viewMo5769i;
        getF11091q().addView(m5764d());
        int[] iArr = new int[2];
        View viewMo5766f = getF11092r();
        AbstractC6405j.m14278f(viewMo5766f, "<set-?>");
        this.f11047j = viewMo5766f;
        viewMo5766f.getLocationOnScreen(iArr);
        getF11088n().getHeight();
        View view = this.f11047j;
        if (view == null) {
            AbstractC6405j.m14283k("parentViewLayout");
            throw null;
        }
        view.getHeight();
        CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) m5764d().findViewById(R.id.entity_scroll_view);
        mo5771k();
        m5764d().post(new RunnableC0127e(customMaxHeightScrollView, this, iArr, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public void mo5771k() {
        int i11;
        CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) m5764d().findViewById(R.id.entity_scroll_view);
        customMaxHeightScrollView.setBackgroundTintList(ColorStateList.valueOf(m5763c().f10763a));
        SemBlurInfo semBlurInfoMo5761a = mo5761a();
        if (semBlurInfoMo5761a != null) {
            customMaxHeightScrollView.semSetBlurInfo(semBlurInfoMo5761a);
        }
        LinearLayout linearLayout = (LinearLayout) m5764d().findViewById(R.id.entity_layout);
        linearLayout.setBackgroundColor(linearLayout.getContext().getResources().getColor(R.color.overflow_capsule_background, null));
        Comparator comparator = new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper$setEntities$lambda$1$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                CapsulePriority.INSTANCE.getClass();
                return AbstractC11726g0.m21021b(CapsulePriority.Companion.m5686a((Capsule) obj), CapsulePriority.Companion.m5686a((Capsule) obj2));
            }
        };
        List<Capsule> list = this.f11039b;
        AbstractC7332o.m15754p0(list, comparator);
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            Capsule capsule = (Capsule) obj;
            CapsuleAdaptorFactory capsuleAdaptorFactory = CapsuleAdaptorFactory.f10877a;
            Context context = linearLayout.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            Runnable f11040c = getF11090p();
            C12033a c12033a = new C12033a(8);
            capsuleAdaptorFactory.getClass();
            AbstractCapsuleAdaptor abstractCapsuleAdaptorM5728a = CapsuleAdaptorFactory.m5728a(context, capsule, f11040c, false, c12033a);
            if (abstractCapsuleAdaptorM5728a instanceof InvalidCapsuleAdaptor) {
                this.f11043f.mo6509a(AbstractC2834b.m8493j("This capsule ", capsule.getF12067e(), " uses invalid capsule adaptor. so ignore"), new Object[0]);
            } else {
                if (abstractCapsuleAdaptorM5728a instanceof CapsuleStatusObservable) {
                    this.f11045h.add((CapsuleStatusObservable) abstractCapsuleAdaptorM5728a);
                }
                if (capsule instanceof EntityCapsule) {
                    if (list.isEmpty()) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (Capsule capsule2 : list) {
                            if ((capsule2 instanceof EntityCapsule) && ((EntityCapsule) capsule2).f12030f == ((EntityCapsule) capsule).f12030f && (i11 = i11 + 1) < 0) {
                                AbstractC7333p.m15784n();
                                throw null;
                            }
                        }
                    }
                    EntityCapsuleMenuDrawHelper entityCapsuleMenuDrawHelper = new EntityCapsuleMenuDrawHelper(i11);
                    Context context2 = linearLayout.getContext();
                    AbstractC6405j.m14277e(context2, "getContext(...)");
                    entityCapsuleMenuDrawHelper.m5757a(context2, linearLayout, capsule, abstractCapsuleAdaptorM5728a, i12, list.size() - 1);
                } else if (capsule instanceof MultimodalEntityCapsule) {
                    MultimodalCapsuleMenuDrawHelper multimodalCapsuleMenuDrawHelper = new MultimodalCapsuleMenuDrawHelper();
                    Context context3 = linearLayout.getContext();
                    AbstractC6405j.m14277e(context3, "getContext(...)");
                    multimodalCapsuleMenuDrawHelper.m5757a(context3, linearLayout, capsule, abstractCapsuleAdaptorM5728a, i12, list.size() - 1);
                } else {
                    BasicCapsuleMenuDrawHelper basicCapsuleMenuDrawHelper = new BasicCapsuleMenuDrawHelper();
                    Context context4 = linearLayout.getContext();
                    AbstractC6405j.m14277e(context4, "getContext(...)");
                    basicCapsuleMenuDrawHelper.m5757a(context4, linearLayout, capsule, abstractCapsuleAdaptorM5728a, i12, list.size() - 1);
                }
            }
            i12 = i13;
        }
        int id2 = R.id.capture_ai_bottom_overflow_menu;
        int i14 = 0;
        while (true) {
            if (!(i14 < linearLayout.getChildCount())) {
                return;
            }
            int i15 = i14 + 1;
            View childAt = linearLayout.getChildAt(i14);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            childAt.setAccessibilityTraversalAfter(id2);
            id2 = childAt.getId();
            i14 = i15;
        }
    }
}
