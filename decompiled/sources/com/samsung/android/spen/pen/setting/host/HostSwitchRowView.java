package com.samsung.android.spen.pen.setting.host;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.spen.C3169R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u000fJ\u001c\u0010\u0016\u001a\u00020\u00122\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\u0014\u0010\u001a\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostSwitchRowView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", AlarmParameter.FIELD_LABEL, "", "labelStyle", "Lcom/samsung/android/spen/pen/setting/host/RemoverLabelStyle;", "<init>", "(Landroid/content/Context;Ljava/lang/CharSequence;Lcom/samsung/android/spen/pen/setting/host/RemoverLabelStyle;)V", "titleView", "Landroid/widget/TextView;", "hostSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "suppressChange", "", "checkedChangeListener", "Lkotlin/Function1;", "", "setChecked", "checked", "isSwitchChecked", "setOnCheckedChangeListener", "listener", "setEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "applyHostDrawables", "findSwitchCompat", "root", "Landroid/view/View;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostSwitchRowView extends LinearLayout {
    private Function1 checkedChangeListener;
    private final SwitchCompat hostSwitch;
    private boolean suppressChange;
    private final TextView titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostSwitchRowView(Context context, CharSequence charSequence, RemoverLabelStyle removerLabelStyle) {
        SwitchCompat switchCompat;
        super(context);
        AbstractC6405j.m14278f(context, "context");
        setOrientation(0);
        setGravity(16);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int iResolveDimensionFromTheme = HostSwitchStyleResolver.INSTANCE.resolveDimensionFromTheme(context, R.attr.listPreferredItemPaddingStart);
        String packageName = context.getPackageName();
        setPaddingRelative(iResolveDimensionFromTheme, 0, iResolveDimensionFromTheme, 0);
        setMinimumHeight(context.getResources().getDimensionPixelSize(C3169R.dimen.spen_api_switch_row_min_height));
        TextView textView = new TextView(context);
        textView.setId(R.id.title);
        textView.setText(charSequence);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (removerLabelStyle != null) {
            textView.setTextSize(0, removerLabelStyle.getTextSizePx());
            ColorStateList textColor = removerLabelStyle.getTextColor();
            if (textColor != null) {
                textView.setTextColor(textColor);
            }
            Typeface typeface = removerLabelStyle.getTypeface();
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
        }
        this.titleView = textView;
        addView(textView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(context.getResources().getDimensionPixelSize(C3169R.dimen.spen_api_switch_label_spacing));
        linearLayout.setLayoutParams(layoutParams);
        int identifier = context.getResources().getIdentifier("sesl_preference_widget_switch", "layout", packageName);
        if (identifier != 0) {
            linearLayout.addView(LayoutInflater.from(context).inflate(identifier, (ViewGroup) linearLayout, false));
            switchCompat = findSwitchCompat(linearLayout);
            if (switchCompat != null) {
                switchCompat.setShowText(false);
                applyHostDrawables(switchCompat, context);
            } else {
                switchCompat = null;
            }
        } else {
            switchCompat = new SwitchCompat(context);
            switchCompat.setShowText(false);
            applyHostDrawables(switchCompat, context);
            linearLayout.addView(switchCompat, new LinearLayout.LayoutParams(-2, -2));
        }
        this.hostSwitch = switchCompat;
        addView(linearLayout);
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new C3174a(this, 1));
        }
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.samsung.android.spen.pen.setting.host.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HostSwitchRowView._init_$lambda$9(this.f18643a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$8(HostSwitchRowView hostSwitchRowView, CompoundButton compoundButton, boolean z9) {
        Function1 function1;
        AbstractC6405j.m14278f(compoundButton, "<unused var>");
        if (hostSwitchRowView.suppressChange || (function1 = hostSwitchRowView.checkedChangeListener) == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(z9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$9(HostSwitchRowView hostSwitchRowView, View view) {
        SwitchCompat switchCompat = hostSwitchRowView.hostSwitch;
        if (switchCompat != null) {
            switchCompat.toggle();
        }
    }

    private final void applyHostDrawables(SwitchCompat switchCompat, Context context) {
        HostSwitchStyleResolver hostSwitchStyleResolver = HostSwitchStyleResolver.INSTANCE;
        Drawable drawableResolveHostSwitchThumb = hostSwitchStyleResolver.resolveHostSwitchThumb(context);
        Drawable drawableResolveHostSwitchTrack = hostSwitchStyleResolver.resolveHostSwitchTrack(context);
        if (drawableResolveHostSwitchThumb == null || drawableResolveHostSwitchTrack == null) {
            return;
        }
        switchCompat.setThumbDrawable(drawableResolveHostSwitchThumb);
        switchCompat.setTrackDrawable(drawableResolveHostSwitchTrack);
        switchCompat.setThumbTintList(null);
        switchCompat.setTrackTintList(null);
        int iLoadHostDimensionPx = hostSwitchStyleResolver.loadHostDimensionPx(context, "sesl_switch_width");
        if (iLoadHostDimensionPx > 0) {
            switchCompat.setSwitchMinWidth(iLoadHostDimensionPx);
        }
        switchCompat.jumpDrawablesToCurrentState();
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

    public final boolean isSwitchChecked() {
        SwitchCompat switchCompat = this.hostSwitch;
        return switchCompat != null && switchCompat.isChecked();
    }

    public final void setChecked(boolean checked) {
        SwitchCompat switchCompat = this.hostSwitch;
        if (switchCompat == null || switchCompat.isChecked() == checked) {
            return;
        }
        this.suppressChange = true;
        switchCompat.setChecked(checked);
        this.suppressChange = false;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.titleView.setEnabled(enabled);
        SwitchCompat switchCompat = this.hostSwitch;
        if (switchCompat != null) {
            switchCompat.setEnabled(enabled);
        }
    }

    public final void setOnCheckedChangeListener(Function1 listener) {
        this.checkedChangeListener = listener;
    }
}
