package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenrecorder.R$styleable;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11845q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/view/EnhancedRadioButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSelected", "", "setSoundButtonSelectedState", "(Z)V", "setScreenButtonSelectedState", IParameterKey.SRC_WIDTH, "setImageWidth", "(I)V", "imageId", "setImage", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EnhancedRadioButton extends ConstraintLayout {

    /* JADX INFO: renamed from: n2 */
    public final ImageView f14486n2;

    /* JADX INFO: renamed from: o2 */
    public final TextView f14487o2;

    /* JADX INFO: renamed from: p2 */
    public final RadioButton f14488p2;

    /* JADX INFO: renamed from: q2 */
    public final int f14489q2;

    /* JADX INFO: renamed from: r2 */
    public final int f14490r2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnhancedRadioButton(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public final void setImage(int imageId) {
        this.f14486n2.setImageResource(imageId);
    }

    public final void setImageWidth(int width) {
        ImageView imageView = this.f14486n2;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = width;
        imageView.setLayoutParams(layoutParams);
    }

    public final void setScreenButtonSelectedState(boolean isSelected) {
        this.f14488p2.setChecked(isSelected);
        int i11 = isSelected ? this.f14489q2 : this.f14490r2;
        int i12 = isSelected ? R.drawable.record_area_radio_image_background_checked : R.drawable.record_area_radio_image_background_unchecked;
        this.f14487o2.setTextColor(i11);
        this.f14486n2.setBackgroundResource(i12);
    }

    public final void setSoundButtonSelectedState(boolean isSelected) {
        this.f14488p2.setChecked(isSelected);
        int i11 = isSelected ? this.f14489q2 : this.f14490r2;
        this.f14486n2.getDrawable().setTint(i11);
        this.f14487o2.setTextColor(i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnhancedRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhancedRadioButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f14489q2 = AbstractC11845q.m21166a(this, android.R.attr.colorControlActivated);
        this.f14490r2 = AbstractC11845q.m21166a(this, android.R.attr.editTextColor);
        LayoutInflater.from(context).inflate(R.layout.enhanced_radio_button_layout, (ViewGroup) this, true);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.seslSelectableItemBackgroundFocusStroke, typedValue, true)) {
            setForeground(context.getDrawable(typedValue.resourceId));
        }
        View viewFindViewById = findViewById(R.id.imageView);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f14486n2 = imageView;
        View viewFindViewById2 = findViewById(R.id.textView);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f14487o2 = textView;
        View viewFindViewById3 = findViewById(R.id.radioButton);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.f14488p2 = (RadioButton) viewFindViewById3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f13876a, i11, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1 && dimensionPixelSize2 != -1) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize2;
            imageView.setLayoutParams(layoutParams);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, -1);
        if (resourceId != -1) {
            textView.setText(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId2 != -1) {
            imageView.setImageResource(resourceId2);
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        if (resourceId3 != -1) {
            imageView.setBackgroundResource(resourceId3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ EnhancedRadioButton(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
