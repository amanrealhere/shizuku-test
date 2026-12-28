package androidx.preference.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.google.protobuf.EnumC1814f0;
import p303m5.AbstractC7171f0;

/* JADX INFO: loaded from: classes.dex */
public class PreferenceImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public int f2637a;

    /* JADX INFO: renamed from: b */
    public int f2638b;

    public PreferenceImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView
    public int getMaxHeight() {
        return this.f2638b;
    }

    @Override // android.widget.ImageView
    public int getMaxWidth() {
        return this.f2637a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int size = View.MeasureSpec.getSize(i11);
            int maxWidth = getMaxWidth();
            if (maxWidth != Integer.MAX_VALUE && (maxWidth < size || mode == 0)) {
                i11 = View.MeasureSpec.makeMeasureSpec(maxWidth, Integer.MIN_VALUE);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int size2 = View.MeasureSpec.getSize(i12);
            int maxHeight = getMaxHeight();
            if (maxHeight != Integer.MAX_VALUE && (maxHeight < size2 || mode2 == 0)) {
                i12 = View.MeasureSpec.makeMeasureSpec(maxHeight, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i11) {
        this.f2638b = i11;
        super.setMaxHeight(i11);
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i11) {
        this.f2637a = i11;
        super.setMaxWidth(i11);
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2637a = EnumC1814f0.EDITION_MAX_VALUE;
        this.f2638b = EnumC1814f0.EDITION_MAX_VALUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30482i, i11, 0);
        setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, EnumC1814f0.EDITION_MAX_VALUE));
        setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, EnumC1814f0.EDITION_MAX_VALUE));
        typedArrayObtainStyledAttributes.recycle();
    }
}
