package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6559k;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
public class SeslMenuDivider extends ImageView {

    /* JADX INFO: renamed from: a */
    public final float f1033a;

    /* JADX INFO: renamed from: b */
    public final float f1034b;

    /* JADX INFO: renamed from: c */
    public final Paint f1035c;

    public SeslMenuDivider(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float height = getHeight();
        float f11 = this.f1034b;
        float fMin = Math.min(f11, height) / 2.0f;
        float height2 = getHeight() / 2.0f;
        float fCeil = (float) Math.ceil(getPaddingStart() + fMin);
        float fFloor = ((float) Math.floor((getWidth() - getPaddingEnd()) - fMin)) - fCeil;
        int iMax = Math.max(0, Math.round(fFloor / (f11 + this.f1033a)));
        float f12 = iMax > 0 ? fFloor / iMax : 0.0f;
        for (int i11 = 0; i11 <= iMax; i11++) {
            canvas.drawCircle(Math.round((i11 * f12) + fCeil), height2, fMin, this.f1035c);
        }
    }

    public SeslMenuDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeslMenuDivider(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f1034b = TypedValue.applyDimension(1, 1.5f, displayMetrics);
        this.f1033a = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        Paint paint = new Paint();
        this.f1035c = paint;
        paint.setFlags(1);
        Resources resources = context.getResources();
        int i12 = AbstractC11782k8.m21089a(context) ? R.color.sesl_popup_menu_divider_color_light : R.color.sesl_popup_menu_divider_color_dark;
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        paint.setColor(resources.getColor(i12, null));
    }
}
