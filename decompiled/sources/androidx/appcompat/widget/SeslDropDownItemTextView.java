package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import p179h.AbstractC5200a;
import p276l3.AbstractC6559k;
import p491v.AbstractC10518e1;
import p491v.AbstractC10579q2;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
public class SeslDropDownItemTextView extends AbstractC10579q2 {
    public SeslDropDownItemTextView(Context context) {
        this(context, null);
    }

    @Override // p491v.AbstractC10579q2, android.widget.Checkable
    public void setChecked(boolean z9) {
        Context context;
        super.setChecked(z9);
        setTypeface(Typeface.create(Typeface.create("sec", 0), z9 ? SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold : SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false));
        if (z9 && (context = getContext()) != null && getCurrentTextColor() == -65281) {
            Log.w("SeslDropDownItemTextView", "text color reload!");
            ColorStateList colorStateListM14612a = AbstractC6559k.m14612a(context.getResources(), AbstractC11782k8.m21089a(context) ? R.color.sesl_spinner_dropdown_text_color_light : R.color.sesl_spinner_dropdown_text_color_dark, context.getTheme());
            if (colorStateListM14612a != null) {
                setTextColor(colorStateListM14612a);
            } else {
                Log.w("SeslDropDownItemTextView", "Didn't set SeslDropDownItemTextView text color!!");
            }
        }
    }

    public SeslDropDownItemTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    public SeslDropDownItemTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, 0);
        this.f42294d = null;
        this.f42295e = null;
        this.f42296f = false;
        this.f42299s = false;
        this.f42288M = 8388611;
        int[] iArr = AbstractC5200a.f24268l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        try {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
            this.f42297h2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_checked_spinner_padding_end);
            boolean z9 = typedArrayObtainStyledAttributes.getBoolean(8, false);
            this.f42298i2 = z9;
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable != null) {
                setCheckMarkDrawable(drawable);
            }
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.f42295e = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(3, -1), this.f42295e);
                this.f42299s = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f42294d = typedArrayObtainStyledAttributes.getColorStateList(2);
                this.f42296f = true;
            }
            this.f42288M = typedArrayObtainStyledAttributes.getInt(5, 8388611);
            setChecked(typedArrayObtainStyledAttributes.getBoolean(0, false));
            typedArrayObtainStyledAttributes.recycle();
            this.f42290V1 = context.getResources().getDimensionPixelSize(R.dimen.sesl_checked_text_padding);
            if (z9) {
                m19876c();
            }
            m19874a();
            Resources resources = context.getResources();
            setMaxWidth(resources.getDisplayMetrics().widthPixels - (resources.getDimensionPixelSize(R.dimen.sesl_menu_popup_offset_horizontal) * 2));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
