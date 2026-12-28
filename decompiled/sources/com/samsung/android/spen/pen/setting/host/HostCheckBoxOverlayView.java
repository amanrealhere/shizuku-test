package com.samsung.android.spen.pen.setting.host;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001c\u0010\u0017\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostCheckBoxOverlayView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "backend", "Landroid/widget/CheckBox;", "<init>", "(Landroid/content/Context;Landroid/widget/CheckBox;)V", "hostCheckBox", "addBackend", "", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "syncState", "animate", "", "toggleFromUser", "setHostChecked", "checked", "findListItemView", "Landroid/view/View;", "createHostCheckBox", "applyHostTint", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
final class HostCheckBoxOverlayView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int DEFAULT_UNCHECKED_COLOR = -863006833;
    private final CheckBox backend;
    private final CheckBox hostCheckBox;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostCheckBoxOverlayView$Companion;", "", "<init>", "()V", "DEFAULT_UNCHECKED_COLOR", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostCheckBoxOverlayView(Context context, CheckBox backend) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(backend, "backend");
        this.backend = backend;
        CheckBox checkBoxCreateHostCheckBox = createHostCheckBox(context);
        checkBoxCreateHostCheckBox.setClickable(false);
        checkBoxCreateHostCheckBox.setFocusable(false);
        checkBoxCreateHostCheckBox.setImportantForAccessibility(2);
        checkBoxCreateHostCheckBox.setGravity(17);
        applyHostTint(checkBoxCreateHostCheckBox, context, backend);
        this.hostCheckBox = checkBoxCreateHostCheckBox;
        setClickable(false);
        setFocusable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addBackend$lambda$1(HostCheckBoxOverlayView hostCheckBoxOverlayView, CompoundButton compoundButton, boolean z9) {
        AbstractC6405j.m14278f(compoundButton, "<unused var>");
        hostCheckBoxOverlayView.setHostChecked(z9);
    }

    private final void applyHostTint(CheckBox checkBox, Context context, CheckBox checkBox2) {
        int iResolveThemeColor = HostSwitchStyleResolver.INSTANCE.resolveThemeColor(context, R.attr.colorPrimary);
        int[] iArr = {-16842912};
        ColorStateList buttonTintList = checkBox2.getButtonTintList();
        int colorForState = DEFAULT_UNCHECKED_COLOR;
        if (buttonTintList != null) {
            colorForState = buttonTintList.getColorForState(iArr, DEFAULT_UNCHECKED_COLOR);
        }
        checkBox.setButtonTintList(new ColorStateList(new int[][]{iArr, new int[]{R.attr.state_checked}}, new int[]{colorForState, iResolveThemeColor}));
    }

    private final CheckBox createHostCheckBox(Context context) {
        int identifier = context.getResources().getIdentifier("sesl_list_menu_item_checkbox", "layout", context.getPackageName());
        if (identifier != 0) {
            View viewInflate = LayoutInflater.from(context).inflate(identifier, (ViewGroup) null, false);
            CheckBox checkBox = viewInflate instanceof CheckBox ? (CheckBox) viewInflate : null;
            if (checkBox != null) {
                return checkBox;
            }
        }
        return new CheckBox(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x000d, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final View findListItemView() {
        Object parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            while (view != null) {
                if (view.getParent() instanceof AdapterView) {
                    return view;
                }
                Object parent2 = view.getParent();
                view = parent2 instanceof View ? (View) parent2 : null;
            }
            return null;
        }
    }

    private final void setHostChecked(boolean checked) {
        if (this.hostCheckBox.isChecked() != checked) {
            this.hostCheckBox.setChecked(checked);
        }
    }

    public static /* synthetic */ void syncState$default(HostCheckBoxOverlayView hostCheckBoxOverlayView, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = true;
        }
        hostCheckBoxOverlayView.syncState(z9);
    }

    public final void addBackend() {
        addView(this.backend, new FrameLayout.LayoutParams(-1, -1, 17));
        addView(this.hostCheckBox, new FrameLayout.LayoutParams(-1, -1, 17));
        syncState(false);
        this.backend.setOnCheckedChangeListener(new C3174a(this, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        syncState$default(this, false, 1, null);
        super.dispatchDraw(canvas);
    }

    public final void syncState(boolean animate) {
        View viewFindListItemView = findListItemView();
        boolean z9 = false;
        if (viewFindListItemView != null && viewFindListItemView.isPressed()) {
            z9 = true;
        }
        if (this.hostCheckBox.isPressed() != z9) {
            this.hostCheckBox.setPressed(z9);
        }
        setHostChecked(this.backend.isChecked());
        if (this.hostCheckBox.isEnabled() != this.backend.isEnabled()) {
            this.hostCheckBox.setEnabled(this.backend.isEnabled());
        }
        if (this.hostCheckBox.getVisibility() != this.backend.getVisibility()) {
            this.hostCheckBox.setVisibility(this.backend.getVisibility());
        }
        this.backend.setAlpha(0.0f);
        if (animate) {
            return;
        }
        this.hostCheckBox.jumpDrawablesToCurrentState();
    }

    public final void toggleFromUser() {
        if (this.hostCheckBox.isEnabled()) {
            this.hostCheckBox.toggle();
        }
    }
}
