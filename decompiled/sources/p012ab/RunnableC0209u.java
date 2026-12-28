package p012ab;

import a10.C0009b;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.PopupWindow;
import androidx.core.widget.C0303a;
import androidx.core.widget.C0310d0;
import androidx.core.widget.EnumC0306b0;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.ViewOnTouchListenerC0309d;
import androidx.lifecycle.AbstractC0530e0;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslDatePicker;
import androidx.picker.widget.SeslNumberPicker;
import androidx.preference.PreferenceGroup;
import androidx.recyclerview.widget.RecyclerView;
import ca.C1612j;
import ca.InterfaceC1604b;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.oneui.floatingdock.widget.FloatingMenuItemView;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import mo.InterfaceC7289a;
import p005a4.C0099k;
import p005a4.RunnableC0090b;
import p081d2.C3790r;
import p083d4.AbstractC3898n0;
import p088d9.C3971a;
import p115e8.C4206c;
import p115e8.C4208e;
import p116e9.InterfaceC4211c;
import p143f9.AbstractDialogInterfaceOnCancelListenerC4680m;
import p143f9.BinderC4692y;
import p143f9.C4678k;
import p143f9.C4682o;
import p184h4.C5313e;
import p210i4.AbstractC5638l;
import p210i4.C5639m;
import p210i4.ViewOnAttachStateChangeListenerC5634h;
import p228j.C5942i;
import p228j.C5951m0;
import p228j.ViewOnLayoutChangeListenerC5928b;
import p278l5.C6605n0;
import p278l5.RunnableC6616y;
import p303m5.AbstractC7191v;
import p303m5.C7168e;
import p303m5.C7195z;
import p464u.MenuC9947k;
import p491v.C10553l1;

/* JADX INFO: renamed from: ab.u */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0209u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f598a;

    /* JADX INFO: renamed from: b */
    public final Object f599b;

    public /* synthetic */ RunnableC0209u(int i11, Object obj) {
        this.f598a = i11;
        this.f599b = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f598a) {
            case 0:
                PopupWindow popupWindow = ((C0214z) this.f599b).f615F2;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            case 1:
                ((FloatingMenuItemView) ((ArrayList) this.f599b).get(0)).sendAccessibilityEvent(8);
                return;
            case 2:
                ViewOnTouchListenerC0309d viewOnTouchListenerC0309d = (ViewOnTouchListenerC0309d) this.f599b;
                C10553l1 c10553l1 = viewOnTouchListenerC0309d.f1526c;
                C0303a c0303a = viewOnTouchListenerC0309d.f1524a;
                if (viewOnTouchListenerC0309d.f1520V1) {
                    if (viewOnTouchListenerC0309d.f1522Y) {
                        viewOnTouchListenerC0309d.f1522Y = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c0303a.f1510e = jCurrentAnimationTimeMillis;
                        c0303a.f1512g = -1L;
                        c0303a.f1511f = jCurrentAnimationTimeMillis;
                        c0303a.f1513h = 0.5f;
                    }
                    if ((c0303a.f1512g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0303a.f1512g + ((long) c0303a.f1514i)) || !viewOnTouchListenerC0309d.m859e()) {
                        viewOnTouchListenerC0309d.f1520V1 = false;
                        return;
                    }
                    if (viewOnTouchListenerC0309d.f1523Z) {
                        viewOnTouchListenerC0309d.f1523Z = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        c10553l1.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c0303a.f1511f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM849a = c0303a.m849a(jCurrentAnimationTimeMillis2);
                    long j11 = jCurrentAnimationTimeMillis2 - c0303a.f1511f;
                    c0303a.f1511f = jCurrentAnimationTimeMillis2;
                    viewOnTouchListenerC0309d.f1531i2.scrollListBy((int) (j11 * ((fM849a * 4.0f) + ((-4.0f) * fM849a * fM849a)) * c0303a.f1509d));
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    c10553l1.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                NestedScrollView nestedScrollView = (NestedScrollView) ((C0009b) this.f599b).f33b;
                if (nestedScrollView.mGoToTopController != null) {
                    nestedScrollView.mGoToTopController.f1549p = true;
                    if (Settings.System.getInt(nestedScrollView.mContext.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) != 1) {
                        nestedScrollView.mGoToTopController.f1539f.getClass();
                        if (nestedScrollView.mAvailableBounds != null) {
                            nestedScrollView.smoothScrollTo(0, 0, 700, true);
                            return;
                        } else {
                            nestedScrollView.smoothScrollTo(0, 0, 700);
                            return;
                        }
                    }
                    nestedScrollView.scrollTo(0, 0);
                    if (nestedScrollView.mAvailableBounds == null || nestedScrollView.mAvailableBounds.top == 0) {
                        return;
                    }
                    nestedScrollView.startNestedScroll(2, 1);
                    nestedScrollView.dispatchNestedScroll(0, 0, 0, -nestedScrollView.mAvailableBounds.top, null, 1);
                    nestedScrollView.stopNestedScroll(1);
                    return;
                }
                return;
            case 4:
                NestedScrollView nestedScrollView2 = (NestedScrollView) this.f599b;
                if ((nestedScrollView2.mGoToTopController == null || !nestedScrollView2.mGoToTopController.m870k()) && !nestedScrollView2.mHoverScrollEnabled) {
                    return;
                }
                boolean zCheckChildScrollableForGoToTopAndAutoScroll = nestedScrollView2.checkChildScrollableForGoToTopAndAutoScroll();
                nestedScrollView2.mIsSupportHoverScroll = zCheckChildScrollableForGoToTopAndAutoScroll;
                if (nestedScrollView2.mGoToTopController != null) {
                    nestedScrollView2.mGoToTopController.f1576C = zCheckChildScrollableForGoToTopAndAutoScroll;
                    return;
                }
                return;
            case 5:
                ((C0310d0) this.f599b).m861b(EnumC0306b0.NONE);
                return;
            case 6:
                synchronized (((AbstractC0530e0) this.f599b).f2135a) {
                    obj = ((AbstractC0530e0) this.f599b).f2140f;
                    ((AbstractC0530e0) this.f599b).f2140f = AbstractC0530e0.f2134k;
                    break;
                }
                ((AbstractC0530e0) this.f599b).mo1501d(obj);
                return;
            case 7:
                synchronized (((C1612j) this.f599b).f6540c) {
                    ((InterfaceC1604b) ((C1612j) this.f599b).f6541d).mo3453n();
                    break;
                }
                return;
            case 8:
                C3790r c3790r = (C3790r) this.f599b;
                c3790r.removeCallbacks(this);
                MotionEvent motionEvent = c3790r.f20201d3;
                if (motionEvent != null) {
                    boolean z9 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z9) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i11 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    C3790r c3790r2 = (C3790r) this.f599b;
                    c3790r2.m11129B(motionEvent, i11, c3790r2.f20203e3, false);
                    return;
                }
                return;
            case 9:
                ((C4682o) this.f599b).m12167f();
                return;
            case 10:
                InterfaceC4211c interfaceC4211c = ((C4682o) ((C4206c) this.f599b).f21320b).f22901h;
                interfaceC4211c.mo3596c(interfaceC4211c.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 11:
                ((BinderC4692y) this.f599b).f22940o.m11365g(new C3971a(4));
                return;
            case 12:
                throw null;
            case 13:
                ((C5313e) this.f599b).m12784m(0);
                return;
            case 14:
                synchronized (this) {
                    ((AbstractC5638l) this.f599b).f25714c = false;
                    break;
                }
                while (true) {
                    Reference referencePoll = AbstractC5638l.f25704V1.poll();
                    if (referencePoll == null) {
                        if (((AbstractC5638l) this.f599b).f25716e.isAttachedToWindow()) {
                            ((AbstractC5638l) this.f599b).m13164f();
                            return;
                        }
                        View view = ((AbstractC5638l) this.f599b).f25716e;
                        ViewOnAttachStateChangeListenerC5634h viewOnAttachStateChangeListenerC5634h = AbstractC5638l.f25707h2;
                        view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5634h);
                        ((AbstractC5638l) this.f599b).f25716e.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5634h);
                        return;
                    }
                    if (referencePoll instanceof C5639m) {
                        ((C5639m) referencePoll).m13169a();
                    }
                }
                break;
            case 15:
                ViewOnLayoutChangeListenerC5928b viewOnLayoutChangeListenerC5928b = (ViewOnLayoutChangeListenerC5928b) this.f599b;
                int i12 = ((C5942i) viewOnLayoutChangeListenerC5928b.f26560c).f26685a.getResources().getConfiguration().orientation;
                C5942i c5942i = (C5942i) viewOnLayoutChangeListenerC5928b.f26560c;
                if (i12 != c5942i.f26680F) {
                    Window window = c5942i.f26687c;
                    View viewFindViewById = window.findViewById(R.id.parentPanel);
                    View viewFindViewById2 = window.findViewById(R.id.middlePanel);
                    View viewFindViewById3 = viewFindViewById.findViewById(R.id.title_template);
                    View viewFindViewById4 = viewFindViewById.findViewById(R.id.scrollView);
                    View viewFindViewById5 = viewFindViewById.findViewById(R.id.topPanel);
                    View viewFindViewById6 = viewFindViewById.findViewById(R.id.buttonBarLayout);
                    View viewFindViewById7 = viewFindViewById.findViewById(R.id.customPanel);
                    View viewFindViewById8 = viewFindViewById.findViewById(R.id.contentPanel);
                    boolean z11 = (viewFindViewById7 == null || viewFindViewById7.getVisibility() == 8) ? false : true;
                    boolean z12 = (viewFindViewById5 == null || viewFindViewById5.getVisibility() == 8) ? false : true;
                    boolean z13 = (viewFindViewById8 == null || viewFindViewById8.getVisibility() == 8) ? false : true;
                    View view2 = c5942i.f26707w;
                    boolean z14 = (view2 == null || view2.getVisibility() == 8) ? false : true;
                    Resources resources = c5942i.f26685a.getResources();
                    if (viewFindViewById2 != null) {
                        if ((!z11 || z12 || z13) && !z14) {
                            viewFindViewById2.setPadding(0, resources.getDimensionPixelSize(R.dimen.sesl_dialog_title_padding_top), 0, 0);
                        } else {
                            viewFindViewById2.setPadding(0, 0, 0, 0);
                        }
                    }
                    if (viewFindViewById3 != null) {
                        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_dialog_padding_horizontal);
                        if (z11 && z12 && !z13) {
                            viewFindViewById3.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                        } else {
                            viewFindViewById3.setPadding(dimensionPixelSize, 0, dimensionPixelSize, resources.getDimensionPixelSize(R.dimen.sesl_dialog_title_padding_bottom));
                        }
                    }
                    if (viewFindViewById4 != null) {
                        viewFindViewById4.setPadding(resources.getDimensionPixelSize(R.dimen.sesl_dialog_body_text_scroll_padding_start), 0, resources.getDimensionPixelSize(R.dimen.sesl_dialog_body_text_scroll_padding_end), resources.getDimensionPixelSize(R.dimen.sesl_dialog_body_text_padding_bottom));
                    }
                    if (viewFindViewById6 != null) {
                        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.sesl_dialog_button_bar_padding_horizontal);
                        viewFindViewById6.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, resources.getDimensionPixelSize(R.dimen.sesl_dialog_button_bar_padding_bottom));
                    }
                    viewOnLayoutChangeListenerC5928b.f26559b.requestLayout();
                }
                C5942i c5942i2 = (C5942i) viewOnLayoutChangeListenerC5928b.f26560c;
                c5942i2.f26680F = c5942i2.f26685a.getResources().getConfiguration().orientation;
                return;
            case 16:
                C5951m0 c5951m0 = (C5951m0) this.f599b;
                Window.Callback callback = c5951m0.f26725b;
                Menu menuM13639s = c5951m0.m13639s();
                MenuC9947k menuC9947k = menuM13639s instanceof MenuC9947k ? (MenuC9947k) menuM13639s : null;
                if (menuC9947k != null) {
                    menuC9947k.m19238w();
                }
                try {
                    menuM13639s.clear();
                    if (!callback.onCreatePanelMenu(0, menuM13639s) || !callback.onPreparePanel(0, null, menuM13639s)) {
                        menuM13639s.clear();
                    }
                    if (menuC9947k != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (menuC9947k != null) {
                        menuC9947k.m19237v();
                    }
                }
                break;
            case 17:
                C4678k c4678k = (C4678k) this.f599b;
                c4678k.f22893c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c4678k.f22892b;
                C5313e c5313e = bottomSheetBehavior.f7034G2;
                if (c5313e != null && c5313e.m12777f()) {
                    c4678k.m12127b(c4678k.f22894d);
                    return;
                } else {
                    if (bottomSheetBehavior.f7033F2 == 2) {
                        bottomSheetBehavior.m3686E(c4678k.f22894d);
                        return;
                    }
                    return;
                }
            case 18:
                SeslDatePicker seslDatePicker = (SeslDatePicker) this.f599b;
                seslDatePicker.f2323K2.m2122w(seslDatePicker.f2316E2, false);
                return;
            case 19:
                RunnableC6616y runnableC6616y = (RunnableC6616y) this.f599b;
                InputMethodManager inputMethodManager = (InputMethodManager) ((Context) runnableC6616y.f28921b.f19915c).getSystemService("input_method");
                if (inputMethodManager != null) {
                    C0581a c0581a = runnableC6616y.f28921b;
                    if (c0581a.f2491k0 && c0581a.f2477f.isFocused()) {
                        inputMethodManager.showSoftInput(runnableC6616y.f28921b.f2477f, 0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                RunnableC0209u runnableC0209u = (RunnableC0209u) this.f599b;
                C0581a c0581a2 = ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b;
                c0581a2.m1603P(c0581a2.f2425G);
                ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b.f2425G.abortAnimation();
                ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b.f2429I.abortAnimation();
                ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b.m1593D(0);
                C0581a c0581a3 = ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b;
                c0581a3.f2425G = c0581a3.f2513v0;
                c0581a3.f2507s0 = false;
                ((SeslNumberPicker) c0581a3.f19914b).invalidate();
                ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b.m1613Z(true);
                ((RunnableC6616y) ((RunnableC0090b) runnableC0209u.f599b).f239c).f28921b.getClass();
                return;
            case 21:
                RunnableC0090b runnableC0090b = (RunnableC0090b) this.f599b;
                RunnableC6616y runnableC6616y2 = (RunnableC6616y) runnableC0090b.f239c;
                C0581a c0581a4 = runnableC6616y2.f28921b;
                if (!c0581a4.m1603P(c0581a4.f2425G)) {
                    C0581a c0581a5 = runnableC6616y2.f28921b;
                    c0581a5.m1603P(c0581a5.f2429I);
                }
                runnableC6616y2.f28921b.m1613Z(false);
                C0581a c0581a6 = runnableC6616y2.f28921b;
                c0581a6.f2431J = 0;
                c0581a6.f2425G.startScroll(0, 0, 0, -runnableC0090b.f238b, c0581a6.f2487i0 ? 857 : 557);
                ((SeslNumberPicker) runnableC6616y2.f28921b.f19914b).invalidate();
                new Handler().postDelayed(new RunnableC0209u(20, this), 857L);
                return;
            case 22:
                C6605n0 c6605n0 = (C6605n0) ((C4208e) this.f599b).f21324b;
                c6605n0.f28901z = false;
                SeslNumberPicker seslNumberPicker = c6605n0.f28886k;
                if (seslNumberPicker != null) {
                    seslNumberPicker.setEnabled(true);
                    return;
                }
                return;
            case 23:
                C6605n0 c6605n1 = (C6605n0) this.f599b;
                InputMethodManager inputMethodManager2 = (InputMethodManager) c6605n1.f28877b.getSystemService("input_method");
                if (!c6605n1.f28900y || inputMethodManager2 == null) {
                    return;
                }
                inputMethodManager2.showSoftInput(c6605n1.f28888m.hasFocus() ? c6605n1.f28888m : c6605n1.f28887l, 0);
                return;
            case 24:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f599b).f7290c.f29168s;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 25:
                C7168e c7168e = (C7168e) this.f599b;
                RunnableC0209u runnableC0209u2 = c7168e.f30468Q;
                long j12 = c7168e.f30469X;
                if (j12 == -1 || j12 + 1000 <= SystemClock.currentThreadTimeMillis()) {
                    return;
                }
                EditText editText = c7168e.f30466L;
                if (editText == null || !editText.isFocused()) {
                    c7168e.f30469X = -1L;
                    return;
                } else if (((InputMethodManager) c7168e.f30466L.getContext().getSystemService("input_method")).showSoftInput(c7168e.f30466L, 0)) {
                    c7168e.f30469X = -1L;
                    return;
                } else {
                    c7168e.f30466L.removeCallbacks(runnableC0209u2);
                    c7168e.f30466L.postDelayed(runnableC0209u2, 50L);
                    return;
                }
            case 26:
                RecyclerView recyclerView = ((AbstractC7191v) this.f599b).f30531c;
                recyclerView.focusableViewAvailable(recyclerView);
                return;
            case 27:
                synchronized (this) {
                    ((PreferenceGroup) this.f599b).f2591Q2.clear();
                    break;
                }
                return;
            case 28:
                ((C7195z) this.f599b).updatePreferences();
                return;
            default:
                InterfaceC7289a interfaceC7289a = (InterfaceC7289a) this.f599b;
                interfaceC7289a.run();
                interfaceC7289a.mo430c();
                return;
        }
    }

    public RunnableC0209u(AbstractDialogInterfaceOnCancelListenerC4680m abstractDialogInterfaceOnCancelListenerC4680m, C0099k c0099k) {
        this.f598a = 12;
        this.f599b = c0099k;
    }
}
