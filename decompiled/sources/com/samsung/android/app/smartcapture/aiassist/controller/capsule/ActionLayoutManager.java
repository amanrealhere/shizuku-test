package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.AbstractLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ActionLayoutInfo;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.LayoutStatusProvider;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ToolbarLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutInfo;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextExtractionWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.C0153r;
import p021ay.C0901l;
import p233j4.C6078q0;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/ActionLayoutManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ActionLayoutManager {

    /* JADX INFO: renamed from: a */
    public final Context f10715a;

    /* JADX INFO: renamed from: b */
    public final View f10716b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f10717c;

    /* JADX INFO: renamed from: d */
    public final WeakReference f10718d;

    /* JADX INFO: renamed from: e */
    public final int f10719e;

    /* JADX INFO: renamed from: f */
    public final int f10720f;

    /* JADX INFO: renamed from: g */
    public final int f10721g;

    /* JADX INFO: renamed from: h */
    public final ScreenBoundaryInfo f10722h;

    /* JADX INFO: renamed from: i */
    public final Point f10723i;

    /* JADX INFO: renamed from: j */
    public final ActionLayoutLayerController f10724j;

    /* JADX INFO: renamed from: k */
    public AnimatorSet f10725k;

    /* JADX INFO: renamed from: l */
    public final ToolbarLayoutManager f10726l;

    /* JADX INFO: renamed from: m */
    public final CapsuleLayoutManager f10727m;

    /* JADX INFO: renamed from: n */
    public final TranslateLayoutManager f10728n;

    /* JADX WARN: Code duplicated, block: B:11:0x00b3  */
    public ActionLayoutManager(Context context, View rootView, TextExtractionViewModel textExtractionViewModel, C0901l c0901l) {
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        this.f10715a = context;
        this.f10716b = rootView;
        Logger.f13199a.getClass();
        this.f10717c = Logger.Companion.m6513b("CapsuleLayoutManager");
        this.f10718d = new WeakReference(context);
        this.f10719e = context.getResources().getInteger(R.integer.ai_select_display_capsule_max_count);
        this.f10720f = context.getResources().getInteger(R.integer.ai_select_max_screen_zoom_limit);
        this.f10721g = (int) context.getResources().getDimension(R.dimen.ai_select_capsule_layout_on_selection_padding_top_bottom);
        ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
        this.f10722h = screenBoundaryInfoM5981a;
        this.f10723i = screenBoundaryInfoM5981a.m5977g();
        ToolbarLayoutManager toolbarLayoutManager = new ToolbarLayoutManager();
        this.f10726l = toolbarLayoutManager;
        View viewFindViewById = rootView.findViewById(R.id.toolbar_layout);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        toolbarLayoutManager.f11082b = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.capsule_root_layout);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        toolbarLayoutManager.f11083c = (FrameLayout) viewFindViewById2;
        this.f10727m = new CapsuleLayoutManager(rootView, c0901l);
        Rune.f13043a.getClass();
        if (Rune.f13008I0) {
            TextExtractionWrapper textExtractionWrapper = textExtractionViewModel.f11881Y;
            if (textExtractionWrapper == null) {
                AbstractC6405j.m14283k("textExtraction");
                throw null;
            }
            if (textExtractionWrapper.f17618a.isEmpty()) {
                textExtractionViewModel.f11893m2 = null;
                this.f10728n = null;
            } else {
                TranslateLayoutManager translateLayoutManager = new TranslateLayoutManager(context, rootView, textExtractionViewModel, new C6078q0(21, this));
                this.f10728n = translateLayoutManager;
                textExtractionViewModel.f11893m2 = translateLayoutManager;
            }
        } else {
            textExtractionViewModel.f11893m2 = null;
            this.f10728n = null;
        }
        this.f10724j = new ActionLayoutLayerController(rootView, textExtractionViewModel);
    }

    /* JADX INFO: renamed from: a */
    public final void m5660a(ToolbarContainer toolbarContainer) {
        int i11;
        Resources resources;
        Resources resources2;
        final View view;
        AbstractC6405j.m14278f(toolbarContainer, "toolbarContainer");
        ToolbarLayoutManager toolbarLayoutManager = this.f10726l;
        toolbarLayoutManager.getClass();
        WeakReference weakContext = this.f10718d;
        AbstractC6405j.m14278f(weakContext, "weakContext");
        Context context = (Context) weakContext.get();
        if (context != null) {
            int i12 = toolbarContainer.f11260e;
            ToolbarContainer.f11253g.getClass();
            boolean z9 = i12 == 0;
            C0153r c0153r = new C0153r(8, toolbarLayoutManager);
            FrameLayout frameLayout = toolbarLayoutManager.f11083c;
            Integer numValueOf = null;
            if (frameLayout == null) {
                AbstractC6405j.m14283k("tooltipContainer");
                throw null;
            }
            final ToolbarLayout toolbarLayout = new ToolbarLayout(context, toolbarContainer, z9, c0153r, frameLayout);
            Collection collectionValues = toolbarContainer.f11259d.values();
            AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            if (collection.isEmpty()) {
                i11 = 0;
            } else {
                Iterator it = collection.iterator();
                i11 = 0;
                while (it.hasNext()) {
                    if (((BasicButton) it.next()).f11102a && (i11 = i11 + 1) < 0) {
                        AbstractC7333p.m15784n();
                        throw null;
                    }
                }
            }
            toolbarLayoutManager.f11086f = i11;
            toolbarLayoutManager.m5780c().setClipChildren(false);
            LinearLayout linearLayoutM5780c = toolbarLayoutManager.m5780c();
            Context context2 = toolbarLayout.f11266a;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
            View viewInflate = layoutInflaterFrom.inflate(Rune.f13068j0 ? R.layout.ai_select_toolbar_container_nudge : R.layout.ai_select_toolbar_container_basic, (ViewGroup) linearLayoutM5780c, false);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.capture_ai_bottom_action);
            toolbarLayout.f11272g = viewInflate;
            Set setEntrySet = toolbarLayout.f11267b.f11259d.entrySet();
            AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((BasicButton) ((Map.Entry) obj).getValue()).f11102a) {
                    arrayList.add(obj);
                }
            }
            for (Map.Entry entry : AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarLayout$drawToolbar$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return AbstractC11726g0.m21021b((Integer) ((Map.Entry) obj2).getKey(), (Integer) ((Map.Entry) obj3).getKey());
                }
            })) {
                AbstractC6405j.m14275c(entry);
                Object key = entry.getKey();
                AbstractC6405j.m14277e(key, "component1(...)");
                Object value = entry.getValue();
                AbstractC6405j.m14277e(value, "component2(...)");
                final BasicButton basicButton = (BasicButton) value;
                AbstractC6405j.m14275c(linearLayout);
                final int iIntValue = ((Integer) key).intValue();
                final View viewInflate2 = layoutInflaterFrom.inflate(R.layout.ai_select_toolbar_button, (ViewGroup) linearLayout, false);
                ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.toolbar_button_icon);
                imageView.setImageResource(basicButton.getF11170c());
                boolean z11 = toolbarLayout.f11268c;
                viewInflate2.setBackgroundResource(basicButton.mo5784b(z11));
                FocusStrokeUtil.f12431a.getClass();
                FocusStrokeUtil.m6087a(viewInflate2, false);
                viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: fh.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws Exception {
                        ToolbarLayout toolbarLayout2 = toolbarLayout;
                        FrameLayout frameLayout2 = toolbarLayout2.f11270e;
                        AddToMyCollectionFtuTooltip.f11233a.getClass();
                        AddToMyCollectionFtuTooltip.m5796b(frameLayout2);
                        BasicButton basicButton2 = basicButton;
                        CapsuleAction f11172e = basicButton2.getF11172e();
                        if (f11172e != null) {
                            toolbarLayout2.f11273h.invoke(AbstractC7333p.m15779i(f11172e));
                        }
                        ToolbarContainer toolbarContainer2 = toolbarLayout2.f11267b;
                        BasicButton basicButton3 = (BasicButton) toolbarContainer2.f11259d.get(Integer.valueOf(iIntValue));
                        if (basicButton3 != null) {
                            basicButton3.mo5790h();
                        } else {
                            toolbarContainer2.f11258c.mo6510b("There is no button", new Object[0]);
                        }
                        Integer numMo5785c = basicButton2.mo5785c();
                        if (numMo5785c != null) {
                            viewInflate2.announceForAccessibility(toolbarLayout2.f11266a.getResources().getString(numMo5785c.intValue()));
                        }
                        if (basicButton2.getF11137f()) {
                            toolbarLayout2.f11274i.getClass();
                        }
                    }
                });
                viewInflate2.setTooltipText(viewInflate2.getResources().getString(basicButton.getF11171d()));
                viewInflate2.setContentDescription(viewInflate2.getResources().getString(basicButton.getF11171d()));
                ViewHelper.m6754a(viewInflate2);
                Integer numMo5783a = basicButton.mo5783a(z11);
                if (numMo5783a != null) {
                    int color = context2.getResources().getColor(numMo5783a.intValue(), null);
                    Drawable background = viewInflate2.getBackground();
                    background.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_OVER));
                    viewInflate2.setBackground(background);
                }
                imageView.setImageTintList(ColorStateList.valueOf(toolbarLayout.f11271f.f10764b));
                Rune.f13043a.getClass();
                if (Rune.m6385d() && (basicButton instanceof ToolbarAddToMyCollectionButton) && (view = toolbarLayout.f11272g) != null) {
                    AddToMyCollectionFtuTooltip addToMyCollectionFtuTooltip = AddToMyCollectionFtuTooltip.f11233a;
                    final RectF rectF = ((ToolbarLayoutManager) toolbarLayout.f11269d.f424b).f11087g;
                    addToMyCollectionFtuTooltip.getClass();
                    final FrameLayout frameLayout2 = toolbarLayout.f11270e;
                    final ViewTreeObserver viewTreeObserver = frameLayout2.getViewTreeObserver();
                    viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip$showWhenAnchorPositioned$1
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            Insets insets;
                            ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                            if (viewTreeObserver2.isAlive()) {
                                final View view2 = viewInflate2;
                                if (view2.isAttachedToWindow()) {
                                    PreferenceUtil preferenceUtil = PreferenceUtil.f12448a;
                                    Context context3 = view2.getContext();
                                    AbstractC6405j.m14277e(context3, "getContext(...)");
                                    preferenceUtil.getClass();
                                    if (!PreferenceUtil.m6100a(context3).getBoolean("add_to_my_collection_ftu_displayed", false)) {
                                        int[] iArr = new int[2];
                                        final View view3 = view;
                                        view3.getLocationOnScreen(iArr);
                                        final FrameLayout frameLayout3 = frameLayout2;
                                        WindowInsets rootWindowInsets = frameLayout3.getRootWindowInsets();
                                        if (iArr[1] >= ((rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars())) == null) ? 0 : insets.top)) {
                                            viewTreeObserver2.removeOnPreDrawListener(this);
                                            AddToMyCollectionFtuTooltip.f11233a.getClass();
                                            Context context4 = view2.getContext();
                                            if (view2.isAttachedToWindow()) {
                                                AbstractC6405j.m14275c(context4);
                                                if (!PreferenceUtil.m6100a(context4).getBoolean("add_to_my_collection_ftu_displayed", false) && frameLayout3.findViewById(R.id.add_to_my_collection_ftu_tooltip) == null) {
                                                    final View viewInflate3 = LayoutInflater.from(context4).inflate(R.layout.ai_select_add_to_my_collection_ftu_tooltip, (ViewGroup) frameLayout3, false);
                                                    viewInflate3.setVisibility(0);
                                                    TextView textView = (TextView) viewInflate3.findViewById(R.id.add_to_my_collection_ftu_tooltip_message);
                                                    if (FeatureUtils.m6379c()) {
                                                        textView.setText(R.string.add_to_my_collection_ftu_message_chn);
                                                    }
                                                    viewInflate3.measure(View.MeasureSpec.makeMeasureSpec(context4.getResources().getDimensionPixelSize(R.dimen.ai_select_add_to_my_collection_ftu_width), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                                    int measuredWidth = viewInflate3.getMeasuredWidth();
                                                    int measuredHeight = viewInflate3.getMeasuredHeight();
                                                    final RectF rectF2 = rectF;
                                                    if (AddToMyCollectionFtuTooltip.m5795a(frameLayout3, view2, view3, rectF2, measuredWidth, measuredHeight).f11236c) {
                                                        viewInflate3.setScaleY(-1.0f);
                                                        textView.setScaleY(-1.0f);
                                                    }
                                                    frameLayout3.addView(viewInflate3, new FrameLayout.LayoutParams(viewInflate3.getMeasuredWidth(), viewInflate3.getMeasuredHeight()));
                                                    AddToMyCollectionFtuTooltip.m5799e(viewInflate3, frameLayout3, view2, view3, rectF2);
                                                    final ViewTreeObserver viewTreeObserver3 = frameLayout3.getViewTreeObserver();
                                                    ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip$trackToolbarPosition$listener$1
                                                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                                        public final boolean onPreDraw() {
                                                            boolean zIsAlive = viewTreeObserver3.isAlive();
                                                            FrameLayout frameLayout4 = frameLayout3;
                                                            View view4 = viewInflate3;
                                                            if (zIsAlive) {
                                                                View view5 = view2;
                                                                if (view5.isAttachedToWindow()) {
                                                                    View view6 = view3;
                                                                    if (view6.isAttachedToWindow()) {
                                                                        AddToMyCollectionFtuTooltip.f11233a.getClass();
                                                                        AddToMyCollectionFtuTooltip.m5799e(view4, frameLayout4, view5, view6, rectF2);
                                                                        return true;
                                                                    }
                                                                }
                                                            }
                                                            AddToMyCollectionFtuTooltip.f11233a.getClass();
                                                            AddToMyCollectionFtuTooltip.m5797c(view4, frameLayout4);
                                                            return true;
                                                        }
                                                    };
                                                    viewInflate3.setTag(R.id.add_to_my_collection_ftu_tooltip, onPreDrawListener);
                                                    viewTreeObserver3.addOnPreDrawListener(onPreDrawListener);
                                                    viewInflate3.setAlpha(0.0f);
                                                    viewInflate3.animate().alpha(1.0f).setDuration(200L).start();
                                                }
                                            }
                                        }
                                    }
                                }
                                viewTreeObserver2.removeOnPreDrawListener(this);
                                return true;
                            }
                            return true;
                        }
                    });
                }
                linearLayout.addView(viewInflate2);
            }
            toolbarLayoutManager.m5780c().addView(toolbarLayout.f11272g);
            Context context3 = (Context) weakContext.get();
            if (context3 == null || (resources = context3.getResources()) == null) {
                return;
            }
            float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_background_corner_radius);
            View viewFindViewById = toolbarLayoutManager.m5780c().findViewById(R.id.toolbar_background_blur_view);
            Context context4 = (Context) weakContext.get();
            if (context4 != null && (resources2 = context4.getResources()) != null) {
                numValueOf = Integer.valueOf(resources2.getColor(R.color.smart_select_toolbar_background_start));
            }
            AbstractC6405j.m14275c(numValueOf);
            ViewHelper.m6760g(viewFindViewById, dimensionPixelSize, numValueOf.intValue());
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5661b(ArrayList capsuleAdaptorList, SelectedDataType currentSelectedDataType, AbstractCapsuleAdaptor abstractCapsuleAdaptor, Function1 function1) {
        ArrayList arrayList;
        int iM5717r;
        AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
        AbstractC6405j.m14278f(currentSelectedDataType, "currentSelectedDataType");
        CapsuleLayoutManager capsuleLayoutManager = this.f10727m;
        int iM5775c = capsuleLayoutManager.m5775c() + CapsuleLayoutManager.m5774b(capsuleLayoutManager, capsuleAdaptorList);
        float f11 = iM5775c;
        Point point = this.f10723i;
        float fM5776d = point.x - (capsuleLayoutManager.m5776d() * 2);
        LoggerBase loggerBase = this.f10717c;
        if (f11 < fM5776d) {
            loggerBase.mo6511c(AbstractC8471a.m17545f(iM5775c, "Capsule is not moved or modified, layout width = "), new Object[0]);
            return false;
        }
        int size = capsuleAdaptorList.size();
        int i11 = this.f10719e;
        if (size >= i11) {
            arrayList = new ArrayList();
            int i12 = iM5775c;
            for (int size2 = capsuleAdaptorList.size() - 1; i12 >= point.x - (capsuleLayoutManager.m5776d() * 2) && size2 >= 0; size2--) {
                if (size2 >= capsuleAdaptorList.size()) {
                    iM5717r = 0;
                } else {
                    AbstractCapsuleAdaptor abstractCapsuleAdaptor2 = (AbstractCapsuleAdaptor) capsuleAdaptorList.get(size2);
                    BasicCapsuleView basicCapsuleView = abstractCapsuleAdaptor2.f10868i;
                    AbstractC6405j.m14275c(basicCapsuleView);
                    iM5717r = (int) abstractCapsuleAdaptor2.m5717r(basicCapsuleView);
                }
                if (Rune.f12992A0 && size2 < i11) {
                    break;
                }
                i12 -= iM5717r;
                arrayList.add(Integer.valueOf(size2));
            }
        } else {
            arrayList = new ArrayList();
        }
        if (Rune.f12992A0) {
            HashMap map = DeviceUtils.f12964a;
            if (Settings.System.getInt(this.f10715a.getContentResolver(), "easy_mode_switch", 1) != 0 && Resources.getSystem().getDisplayMetrics().density <= this.f10720f) {
                ArrayList arrayList2 = new ArrayList();
                int size3 = capsuleAdaptorList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    arrayList2.add(capsuleAdaptorList.get(i13));
                }
                for (int size4 = arrayList.size() - 1; -1 < size4; size4--) {
                    if (arrayList2.contains(capsuleAdaptorList.get(size4))) {
                        arrayList.remove(size4);
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (abstractCapsuleAdaptor != null && ((AbstractCapsuleAdaptor) capsuleAdaptorList.get(iIntValue)).equals(abstractCapsuleAdaptor)) {
                z9 = true;
            }
            function1.invoke(Integer.valueOf(iIntValue));
        }
        if (Rune.f12992A0) {
            int size5 = capsuleAdaptorList.size();
            for (int i14 = 0; i14 < size5; i14++) {
                AbstractCapsuleAdaptor abstractCapsuleAdaptor3 = (AbstractCapsuleAdaptor) capsuleAdaptorList.get(i14);
                float fM5776d2 = ((point.x - (capsuleLayoutManager.m5776d() * 2)) - capsuleLayoutManager.m5775c()) / capsuleAdaptorList.size();
                abstractCapsuleAdaptor3.f10870k = abstractCapsuleAdaptor3.f10869j;
                abstractCapsuleAdaptor3.f10869j = fM5776d2;
            }
        }
        if (abstractCapsuleAdaptor != null) {
            loggerBase.mo6511c("Capsule title = " + abstractCapsuleAdaptor.mo5551s() + ", isMoved = " + z9, new Object[0]);
        }
        loggerBase.mo6511c(AbstractC8471a.m17545f(iM5775c, "Capsule layoutWidth = "), new Object[0]);
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x021b  */
    /* JADX INFO: renamed from: c */
    public final void m5662c(List capsuleAdaptorList, RectF boundaryRect) {
        int measuredHeight;
        int i11;
        int i12;
        Pair pair;
        Pair pair2;
        int i13;
        int i14;
        int iMax;
        int i15;
        int i16;
        int i17;
        TranslateLayoutManager translateLayoutManager;
        int i18;
        AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        this.f10724j.m5659b();
        boolean zIsEmpty = capsuleAdaptorList.isEmpty();
        CapsuleLayoutManager capsuleLayoutManager = this.f10727m;
        TextButtonLayout textButtonLayout = capsuleLayoutManager.f11074j;
        LinearLayout linearLayout = capsuleLayoutManager.f11072h;
        if (textButtonLayout.getVisibility() == 0 || !zIsEmpty || capsuleLayoutManager.f11073i.getVisibility() == 0 || capsuleLayoutManager.f11075k.getVisibility() == 0) {
            measuredHeight = linearLayout.getMeasuredHeight();
            i11 = this.f10721g;
        } else {
            measuredHeight = 0;
            i11 = 0;
        }
        RectF rectF = new RectF(boundaryRect);
        WeakReference weakReference = this.f10718d;
        ScreenBoundaryInfo screenBoundaryInfo = this.f10722h;
        ActionLayoutInfo actionLayoutInfo = new ActionLayoutInfo(weakReference, measuredHeight, i11, rectF, screenBoundaryInfo);
        LayoutStatusProvider layoutStatusProvider = new LayoutStatusProvider(actionLayoutInfo);
        boolean zM5778b = layoutStatusProvider.m5778b();
        int i19 = actionLayoutInfo.f11062l;
        if (zM5778b && layoutStatusProvider.m5777a()) {
            pair = new Pair(0, 0);
            i12 = i19;
        } else {
            float fM5773a = actionLayoutInfo.m5773a();
            i12 = i19;
            int i21 = actionLayoutInfo.f11057g;
            if (fM5773a >= measuredHeight + i21 + i11 + i12 && !layoutStatusProvider.m5777a()) {
                pair2 = new Pair(2, 1);
            } else if (!layoutStatusProvider.m5778b() && (rectF.top - screenBoundaryInfo.m5978h()) - i11 >= measuredHeight + i21 + i11 + i12) {
                pair2 = new Pair(1, 2);
            } else if (!layoutStatusProvider.m5778b() || layoutStatusProvider.m5777a()) {
                pair = (layoutStatusProvider.m5778b() || !layoutStatusProvider.m5777a()) ? new Pair(3, 3) : new Pair(3, 0);
            } else {
                pair = new Pair(0, 3);
            }
            pair = pair2;
        }
        int iIntValue = ((Number) pair.f28131a).intValue();
        ToolbarLayoutManager toolbarLayoutManager = this.f10726l;
        toolbarLayoutManager.f11081a = iIntValue;
        capsuleLayoutManager.f11065a = ((Number) pair.f28132b).intValue();
        Rune.f13043a.getClass();
        boolean z9 = capsuleLayoutManager.f11074j.isChecked;
        toolbarLayoutManager.f11087g = new RectF(rectF);
        int iM5779b = toolbarLayoutManager.m5779b();
        Context context = toolbarLayoutManager.m5780c().getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        int i22 = measuredHeight;
        int iM5772a = AbstractLayoutManager.m5772a(iM5779b, rectF, context, toolbarLayoutManager.m5780c().getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin));
        ViewGroup.LayoutParams layoutParams = toolbarLayoutManager.m5780c().getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(iM5772a);
        int i23 = toolbarLayoutManager.f11081a;
        int i24 = actionLayoutInfo.f11058h;
        int i25 = actionLayoutInfo.f11056f;
        if (i23 != 0) {
            i13 = i25;
            if (i23 == 1) {
                i18 = (int) rectF.top;
            } else if (i23 != 2) {
                i18 = ((int) rectF.bottom) - actionLayoutInfo.f11060j;
            } else {
                i14 = ((i22 - i13) / 2) + i11 + i13 + ((((int) rectF.bottom) + i12) - ((i22 - i13) / 2));
            }
            i14 = (i18 - i12) - i24;
        } else {
            i13 = i25;
            i14 = ((int) rectF.bottom) + i12;
        }
        layoutParams2.topMargin = i14;
        toolbarLayoutManager.m5780c().setLayoutParams(layoutParams2);
        int iM5774b = CapsuleLayoutManager.m5774b(capsuleLayoutManager, capsuleAdaptorList);
        Context context2 = linearLayout.getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        int iM5772a2 = AbstractLayoutManager.m5772a(iM5774b, rectF, context2, capsuleLayoutManager.m5776d());
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginStart(iM5772a2);
        int i26 = capsuleLayoutManager.f11065a;
        if (i26 != 0) {
            if (i26 == 1) {
                iMax = ((int) rectF.bottom) + i12;
                i17 = (i22 - i13) / 2;
            } else if (i26 != 2) {
                iMax = (int) Math.max(rectF.top + actionLayoutInfo.f11061k, screenBoundaryInfo.m5972b().top + CapsuleLayoutManager.f11064o);
                i17 = (i22 - i13) / 2;
            } else {
                iMax = (((int) rectF.top) - i12) - i24;
                i15 = i11 + i13;
                i16 = (i22 - i13) / 2;
            }
            layoutParams4.topMargin = iMax - i17;
            linearLayout.setLayoutParams(layoutParams4);
            translateLayoutManager = this.f10728n;
            if (translateLayoutManager != null) {
                translateLayoutManager.m6051c(capsuleLayoutManager.f11065a, new TranslateLayoutInfo(weakReference, boundaryRect, this.f10722h));
            }
            capsuleLayoutManager.f11067c.bringToFront();
        }
        iMax = (int) rectF.top;
        i15 = i11 + i13;
        i16 = (i22 - i13) / 2;
        i17 = i16 + i15;
        layoutParams4.topMargin = iMax - i17;
        linearLayout.setLayoutParams(layoutParams4);
        translateLayoutManager = this.f10728n;
        if (translateLayoutManager != null) {
            translateLayoutManager.m6051c(capsuleLayoutManager.f11065a, new TranslateLayoutInfo(weakReference, boundaryRect, this.f10722h));
        }
        capsuleLayoutManager.f11067c.bringToFront();
    }

    /* JADX INFO: renamed from: d */
    public final void m5663d(ArrayList capsuleAdaptorList) {
        LinearLayout linearLayout;
        AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
        this.f10726l.m5781d(this.f10715a);
        if (capsuleAdaptorList.isEmpty()) {
            return;
        }
        CapsuleLayoutManager capsuleLayoutManager = this.f10727m;
        if (capsuleLayoutManager.f11068d) {
            return;
        }
        MoreButtonLayout moreButtonLayout = capsuleLayoutManager.f11073i;
        FrameLayout frameLayout = capsuleLayoutManager.f11067c;
        Iterator it = capsuleAdaptorList.iterator();
        while (it.hasNext()) {
            BasicCapsuleView basicCapsuleView = ((AbstractCapsuleAdaptor) it.next()).f10868i;
            if (basicCapsuleView != null && (linearLayout = (LinearLayout) basicCapsuleView.findViewById(R.id.capture_ai_bottom_action)) != null && !Rune.f13068j0) {
                linearLayout.setElevation(frameLayout.getResources().getDimension(R.dimen.ai_select_capsule_elevation));
            }
            capsuleLayoutManager.f11068d = true;
        }
        if (moreButtonLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = (LinearLayout) moreButtonLayout.findViewById(R.id.capture_ai_bottom_overflow_menu);
            if (Rune.f13068j0) {
                return;
            }
            linearLayout2.setElevation(frameLayout.getResources().getDimension(R.dimen.ai_select_capsule_elevation));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5664e() {
        CapsuleLayoutManager capsuleLayoutManager = this.f10727m;
        capsuleLayoutManager.getClass();
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.MORE;
        sALoggingHelper.getClass();
        SALoggingHelper.m5963c(capsuleAction);
        MoreButtonLayout moreButtonLayout = capsuleLayoutManager.f11073i;
        moreButtonLayout.setVisibility(0);
        CapsuleAnimator.m6075a(CapsuleAnimator.f12423a, moreButtonLayout);
    }
}
