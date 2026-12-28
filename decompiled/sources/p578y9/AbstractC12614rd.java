package p578y9;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.View;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.rd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12614rd {
    /* JADX INFO: renamed from: a */
    public static final void m22143a(View view, Context context, float f11, boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(context, "context");
        if (f11 > 0.0f) {
            String string = Settings.System.getString(context.getContentResolver(), "current_sec_active_themepackage");
            if (string == null || string.length() == 0) {
                SeslStrokeDrawable seslStrokeDrawable = new SeslStrokeDrawable(context, (Drawable) null);
                Resources resources = context.getResources();
                seslStrokeDrawable.m836n(resources.getDimension(R.dimen.sesl_stroke_inner_width));
                int[] iArr = {context.getColor(z9 ? R.color.sesl_stroke_inner_start_color_light : R.color.sesl_stroke_inner_start_color_dark), context.getColor(R.color.sesl_stroke_inner_end_color)};
                TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.sesl_stroke_inner_gradient_stops);
                AbstractC6405j.m14277e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
                try {
                    int length = typedArrayObtainTypedArray.length();
                    float[] fArr = new float[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        fArr[i11] = typedArrayObtainTypedArray.getFloat(i11, 0.0f);
                    }
                    typedArrayObtainTypedArray.recycle();
                    SeslStrokeDrawable.m830y(iArr, fArr);
                    seslStrokeDrawable.f1491Z.f44971q = (int[]) iArr.clone();
                    seslStrokeDrawable.f1491Z.f44972r = (float[]) fArr.clone();
                    seslStrokeDrawable.f1491Z.f44973s = 270;
                    seslStrokeDrawable.f1484H = null;
                    seslStrokeDrawable.f1485L = null;
                    seslStrokeDrawable.invalidateSelf();
                    seslStrokeDrawable.m838p(f11);
                    view.setForeground(seslStrokeDrawable);
                } catch (Throwable th2) {
                    typedArrayObtainTypedArray.recycle();
                    throw th2;
                }
            }
        }
    }
}
