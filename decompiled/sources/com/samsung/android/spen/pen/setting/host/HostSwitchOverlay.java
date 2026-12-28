package com.samsung.android.spen.pen.setting.host;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.samsung.android.spen.C3169R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0002J \u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0002J \u0010\"\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J \u0010$\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0002J\u001e\u0010%\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0002J\u0014\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010-\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u000fH\u0002J$\u00100\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00112\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001802H\u0002J\u0012\u00103\u001a\u0004\u0018\u0001042\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u00065"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostSwitchOverlay;", "", "<init>", "()V", "TAG", "", "WRAPPER_TAG", "SPEN_SWITCH_VIEW_CLASS", "REMOVER_SWITCH_ID_NAMES", "", "getREMOVER_SWITCH_ID_NAMES", "()Ljava/util/Set;", "SELECTION_SWITCH_ID_NAMES", "getSELECTION_SWITCH_ID_NAMES", "isFullyApplied", "", "root", "Landroid/view/View;", "switchIdAllowlist", "install", "", "hostContext", "Landroid/content/Context;", "collectSpenSwitchViews", "", "view", "out", "", "wrapSwitch", "backend", "syncWrapperVisibility", "wrapper", "hostRow", "Lcom/samsung/android/spen/pen/setting/host/HostSwitchRowView;", "applyOverlayAndHostVisuals", "suppressSdkRowPaint", "attachBackendPaintSuppressor", "isSwitchTarget", "copyLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "extractLabel", "", "findTextView", "Landroid/widget/TextView;", "bindCheckedState", "propagateToggleToBackend", "checked", "chainBackendCheckedListener", "onHostSync", "Lkotlin/Function1;", "findSwitchCompat", "Landroidx/appcompat/widget/SwitchCompat;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostSwitchOverlay {
    public static final HostSwitchOverlay INSTANCE = new HostSwitchOverlay();
    private static final Set<String> REMOVER_SWITCH_ID_NAMES = AbstractC7329l.m15683Q(new String[]{"remover_cutter_switch", "remover_cutter_tape_switch"});
    private static final Set<String> SELECTION_SWITCH_ID_NAMES = AbstractC7325h0.m15659g("partially_selected_switch");
    private static final String SPEN_SWITCH_VIEW_CLASS = "com.samsung.android.sdk.pen.setting.common.SpenSwitchView";
    private static final String TAG = "HostSwitchOverlay";
    public static final String WRAPPER_TAG = "spen_host_switch_overlay_wrapper";

    private HostSwitchOverlay() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyOverlayAndHostVisuals(View wrapper, View backend, HostSwitchRowView hostRow) {
        wrapper.setVisibility(backend.getVisibility());
        float fFloatValue = 1.0f;
        if (backend.getVisibility() != 0) {
            wrapper.setTag(C3169R.id.spen_host_switch_mirrored_alpha, null);
            backend.setAlpha(1.0f);
            hostRow.setAlpha(1.0f);
            return;
        }
        float alpha = backend.getAlpha();
        if (alpha > 0.0f) {
            wrapper.setTag(C3169R.id.spen_host_switch_mirrored_alpha, Float.valueOf(alpha));
        }
        Object tag = wrapper.getTag(C3169R.id.spen_host_switch_mirrored_alpha);
        Float f11 = tag instanceof Float ? (Float) tag : null;
        if (f11 != null) {
            Float f12 = f11.floatValue() > 0.0f ? f11 : null;
            if (f12 != null) {
                fFloatValue = f12.floatValue();
            }
        }
        hostRow.setEnabled(backend.isEnabled());
        hostRow.setAlpha(fFloatValue);
        suppressSdkRowPaint(backend);
    }

    private final void attachBackendPaintSuppressor(final View wrapper, final View backend, final HostSwitchRowView hostRow) {
        Object tag = wrapper.getTag(C3169R.id.spen_host_switch_paint_suppressor_attached);
        Boolean bool = Boolean.TRUE;
        if (AbstractC6405j.m14274b(tag, bool)) {
            return;
        }
        wrapper.setTag(C3169R.id.spen_host_switch_paint_suppressor_attached, bool);
        wrapper.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.spen.pen.setting.host.HostSwitchOverlay.attachBackendPaintSuppressor.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                HostSwitchOverlay.INSTANCE.applyOverlayAndHostVisuals(wrapper, backend, hostRow);
                return true;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindCheckedState(final View backend, final HostSwitchRowView hostRow) {
        Checkable checkable = backend instanceof Checkable ? (Checkable) backend : null;
        if (checkable == null) {
            return;
        }
        hostRow.setChecked(checkable.isChecked());
        final int i11 = 0;
        hostRow.setOnCheckedChangeListener(new Function1() { // from class: com.samsung.android.spen.pen.setting.host.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return HostSwitchOverlay.bindCheckedState$lambda$10(backend, ((Boolean) obj).booleanValue());
                    default:
                        return HostSwitchOverlay.bindCheckedState$lambda$11((HostSwitchRowView) backend, ((Boolean) obj).booleanValue());
                }
            }
        });
        final int i12 = 1;
        chainBackendCheckedListener(backend, new Function1() { // from class: com.samsung.android.spen.pen.setting.host.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        return HostSwitchOverlay.bindCheckedState$lambda$10(hostRow, ((Boolean) obj).booleanValue());
                    default:
                        return HostSwitchOverlay.bindCheckedState$lambda$11((HostSwitchRowView) hostRow, ((Boolean) obj).booleanValue());
                }
            }
        });
        hostRow.setEnabled(backend.isEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindCheckedState$lambda$10(View view, boolean z9) {
        INSTANCE.propagateToggleToBackend(view, z9);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindCheckedState$lambda$11(HostSwitchRowView hostSwitchRowView, boolean z9) {
        hostSwitchRowView.setChecked(z9);
        return Unit.f28134a;
    }

    private final void chainBackendCheckedListener(View backend, final Function1 onHostSync) {
        Object objM20541a;
        try {
            Field declaredField = backend.getClass().getDeclaredField("mOnCheckedChangedListener");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(backend);
            final CompoundButton.OnCheckedChangeListener onCheckedChangeListener = obj instanceof CompoundButton.OnCheckedChangeListener ? (CompoundButton.OnCheckedChangeListener) obj : null;
            objM20541a = backend.getClass().getMethod("setOnCheckedChangeListener", CompoundButton.OnCheckedChangeListener.class).invoke(backend, new CompoundButton.OnCheckedChangeListener() { // from class: com.samsung.android.spen.pen.setting.host.d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                    HostSwitchOverlay.chainBackendCheckedListener$lambda$13$lambda$12(onCheckedChangeListener, onHostSync, compoundButton, z9);
                }
            });
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.w(TAG, "Failed to chain SpenSwitchView listener", thM14262a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chainBackendCheckedListener$lambda$13$lambda$12(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, Function1 function1, CompoundButton buttonView, boolean z9) {
        AbstractC6405j.m14278f(buttonView, "buttonView");
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(buttonView, z9);
        }
        function1.invoke(Boolean.valueOf(z9));
    }

    private final void collectSpenSwitchViews(View view, List<View> out, Set<String> switchIdAllowlist) {
        if (AbstractC6405j.m14274b(view.getTag(), WRAPPER_TAG)) {
            return;
        }
        if (view.getClass().getName().equals(SPEN_SWITCH_VIEW_CLASS) && !AbstractC6405j.m14274b(view.getTag(C3169R.id.spen_host_switch_overlay_applied), Boolean.TRUE) && isSwitchTarget(view, switchIdAllowlist)) {
            out.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                AbstractC6405j.m14277e(childAt, "getChildAt(...)");
                collectSpenSwitchViews(childAt, out, switchIdAllowlist);
            }
        }
    }

    private final ViewGroup.LayoutParams copyLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return null;
        }
        return layoutParams instanceof RelativeLayout.LayoutParams ? new RelativeLayout.LayoutParams((RelativeLayout.LayoutParams) layoutParams) : layoutParams;
    }

    private final CharSequence extractLabel(View backend) {
        Object objM20541a;
        CharSequence text;
        TextView textViewFindTextView = findTextView(backend);
        if (textViewFindTextView != null && (text = textViewFindTextView.getText()) != null) {
            if (text.length() <= 0) {
                text = null;
            }
            if (text != null) {
                return text;
            }
        }
        try {
            Object objInvoke = backend.getClass().getMethod("getText", null).invoke(backend, null);
            objM20541a = objInvoke instanceof CharSequence ? (CharSequence) objInvoke : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return (CharSequence) (objM20541a instanceof C6864m ? null : objM20541a);
    }

    private final SwitchCompat findSwitchCompat(View root) {
        if (root instanceof SwitchCompat) {
            return (SwitchCompat) root;
        }
        if (!(root instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            AbstractC6405j.m14277e(childAt, "getChildAt(...)");
            SwitchCompat switchCompatFindSwitchCompat = findSwitchCompat(childAt);
            if (switchCompatFindSwitchCompat != null) {
                return switchCompatFindSwitchCompat;
            }
        }
        return null;
    }

    private final TextView findTextView(View root) {
        if (root instanceof TextView) {
            return (TextView) root;
        }
        if (!(root instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            AbstractC6405j.m14277e(childAt, "getChildAt(...)");
            TextView textViewFindTextView = findTextView(childAt);
            if (textViewFindTextView != null) {
                return textViewFindTextView;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int install$default(HostSwitchOverlay hostSwitchOverlay, View view, Context context, Set set, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            set = REMOVER_SWITCH_ID_NAMES;
        }
        return hostSwitchOverlay.install(view, context, set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean isFullyApplied$default(HostSwitchOverlay hostSwitchOverlay, View view, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            set = REMOVER_SWITCH_ID_NAMES;
        }
        return hostSwitchOverlay.isFullyApplied(view, set);
    }

    private final boolean isSwitchTarget(View view, Set<String> switchIdAllowlist) {
        Object objM20541a;
        if (view.getId() == -1) {
            return false;
        }
        try {
            objM20541a = Boolean.valueOf(switchIdAllowlist.contains(view.getResources().getResourceEntryName(view.getId())));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void propagateToggleToBackend(View backend, boolean checked) {
        SwitchCompat switchCompatFindSwitchCompat = findSwitchCompat(backend);
        if (switchCompatFindSwitchCompat != null) {
            if (switchCompatFindSwitchCompat.isChecked() != checked) {
                switchCompatFindSwitchCompat.setChecked(checked);
            }
        } else {
            Checkable checkable = backend instanceof Checkable ? (Checkable) backend : null;
            if (checkable == null || checkable.isChecked() == checked) {
                return;
            }
            checkable.setChecked(checked);
        }
    }

    private final void suppressSdkRowPaint(View backend) {
        backend.setWillNotDraw(true);
        if (backend.getAlpha() != 0.0f) {
            backend.setAlpha(0.0f);
        }
        if (backend instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) backend;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                childAt.setWillNotDraw(true);
                if (childAt.getAlpha() != 0.0f) {
                    childAt.setAlpha(0.0f);
                }
            }
        }
    }

    private final void syncWrapperVisibility(View wrapper, View backend, final HostSwitchRowView hostRow) {
        applyOverlayAndHostVisuals(wrapper, backend, hostRow);
        attachBackendPaintSuppressor(wrapper, backend, hostRow);
        backend.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.samsung.android.spen.pen.setting.host.f
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                HostSwitchOverlay.syncWrapperVisibility$lambda$3(hostRow, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncWrapperVisibility$lambda$3(HostSwitchRowView hostSwitchRowView, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null && AbstractC6405j.m14274b(view2.getTag(), WRAPPER_TAG)) {
            INSTANCE.applyOverlayAndHostVisuals(view2, view, hostSwitchRowView);
        }
    }

    private final boolean wrapSwitch(View root, View backend, Context hostContext) {
        int iIndexOfChild;
        Object tag = backend.getTag(C3169R.id.spen_host_switch_overlay_applied);
        Boolean bool = Boolean.TRUE;
        if (AbstractC6405j.m14274b(tag, bool)) {
            return false;
        }
        ViewParent parent = backend.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || AbstractC6405j.m14274b(viewGroup.getTag(), WRAPPER_TAG) || (iIndexOfChild = viewGroup.indexOfChild(backend)) < 0) {
            return false;
        }
        ViewGroup.LayoutParams layoutParamsCopyLayoutParams = copyLayoutParams(backend.getLayoutParams());
        int id2 = backend.getId();
        CharSequence charSequenceExtractLabel = extractLabel(backend);
        RemoverLabelStyle removerLabelStyleResolveRemoverLabelStyle = HostSwitchStyleResolver.INSTANCE.resolveRemoverLabelStyle(root, backend);
        if (removerLabelStyleResolveRemoverLabelStyle == null) {
            Log.w(TAG, "Keep SDK switch row: label style is unavailable");
            return false;
        }
        HostSwitchRowView hostSwitchRowView = new HostSwitchRowView(hostContext, charSequenceExtractLabel, removerLabelStyleResolveRemoverLabelStyle);
        FrameLayout frameLayout = new FrameLayout(hostContext);
        frameLayout.setTag(WRAPPER_TAG);
        frameLayout.setLayoutParams(layoutParamsCopyLayoutParams);
        if (id2 != -1) {
            frameLayout.setId(id2);
        }
        if (id2 != -1) {
            backend.setId(-1);
        }
        backend.setClickable(false);
        backend.setFocusable(false);
        viewGroup.removeView(backend);
        frameLayout.addView(backend, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(hostSwitchRowView, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(frameLayout, iIndexOfChild);
        backend.setTag(C3169R.id.spen_host_switch_overlay_applied, bool);
        bindCheckedState(backend, hostSwitchRowView);
        syncWrapperVisibility(frameLayout, backend, hostSwitchRowView);
        Log.i(TAG, "Overlay applied for label=" + ((Object) charSequenceExtractLabel) + " visibility=" + backend.getVisibility());
        return true;
    }

    public final Set<String> getREMOVER_SWITCH_ID_NAMES() {
        return REMOVER_SWITCH_ID_NAMES;
    }

    public final Set<String> getSELECTION_SWITCH_ID_NAMES() {
        return SELECTION_SWITCH_ID_NAMES;
    }

    public final int install(View root, Context hostContext, Set<String> switchIdAllowlist) {
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(hostContext, "hostContext");
        AbstractC6405j.m14278f(switchIdAllowlist, "switchIdAllowlist");
        ArrayList arrayList = new ArrayList();
        collectSpenSwitchViews(root, arrayList, switchIdAllowlist);
        int i11 = 0;
        if (arrayList.isEmpty()) {
            Log.w(TAG, "No SpenSwitchView instances found under root");
            return 0;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (INSTANCE.wrapSwitch(root, (View) it.next(), hostContext)) {
                i11++;
            }
        }
        Log.i(TAG, "Applied overlay to " + i11 + " switch row(s)");
        return i11;
    }

    public final boolean isFullyApplied(View root, Set<String> switchIdAllowlist) {
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(switchIdAllowlist, "switchIdAllowlist");
        ArrayList arrayList = new ArrayList();
        collectSpenSwitchViews(root, arrayList, switchIdAllowlist);
        return arrayList.isEmpty();
    }
}
