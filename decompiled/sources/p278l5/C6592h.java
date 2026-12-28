package p278l5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import androidx.picker.widget.SeslDatePicker;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.Calendar;
import p276l3.AbstractC6559k;
import p301m3.AbstractC7140c;
import p545x9.AbstractC11806m8;

/* JADX INFO: renamed from: l5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6592h extends View {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ SeslDatePicker f28780H;

    /* JADX INFO: renamed from: a */
    public final Calendar f28781a;

    /* JADX INFO: renamed from: b */
    public final Paint f28782b;

    /* JADX INFO: renamed from: c */
    public final int f28783c;

    /* JADX INFO: renamed from: d */
    public final int f28784d;

    /* JADX INFO: renamed from: e */
    public final int f28785e;

    /* JADX INFO: renamed from: f */
    public final int[] f28786f;

    /* JADX INFO: renamed from: s */
    public final String f28787s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6592h(SeslDatePicker seslDatePicker, Context context, TypedArray typedArray) {
        super(context);
        this.f28780H = seslDatePicker;
        this.f28786f = new int[7];
        this.f28781a = Calendar.getInstance();
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_month_day_label_text_size);
        int color = typedArray.getColor(6, resources.getColor(R.color.sesl_date_picker_normal_text_color_light));
        this.f28783c = color;
        this.f28784d = typedArray.getColor(10, resources.getColor(R.color.sesl_date_picker_sunday_text_color_light));
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        this.f28785e = resources.getColor(R.color.sesl_date_picker_saturday_week_text_color_light, null);
        String str = seslDatePicker.f2321I2;
        if (str != null) {
            this.f28787s = str;
        } else {
            this.f28787s = AbstractC11806m8.m21112a();
        }
        Paint paint = new Paint();
        this.f28782b = paint;
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setTextSize(dimensionPixelSize);
        paint.setTypeface(Typeface.create(Typeface.create("sec", 0), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL);
        paint.setFakeBoldText(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int[] iArr;
        int iM15475i;
        super.onDraw(canvas);
        SeslDatePicker seslDatePicker = this.f28780H;
        int i11 = seslDatePicker.f2374v2;
        int i12 = seslDatePicker.f2369r2;
        if (i12 == 0) {
            return;
        }
        int i13 = (seslDatePicker.f2313B2 * 2) / 3;
        int i14 = seslDatePicker.f2314C2 / (i12 * 2);
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int i17 = seslDatePicker.f2369r2;
            iArr = this.f28786f;
            if (i16 >= i17) {
                break;
            }
            char cCharAt = this.f28787s.charAt(i16);
            int i18 = (i16 + 2) % seslDatePicker.f2369r2;
            if (cCharAt != 'B') {
                iM15475i = cCharAt != 'R' ? AbstractC7140c.m15475i(this.f28783c, 204) : AbstractC7140c.m15475i(this.f28784d, ScoverState.TYPE_NFC_SMART_COVER);
            } else {
                iM15475i = AbstractC7140c.m15475i(this.f28785e, ScoverState.TYPE_NFC_SMART_COVER);
            }
            iArr[i18] = iM15475i;
            i16++;
        }
        while (true) {
            int i19 = seslDatePicker.f2369r2;
            if (i15 >= i19) {
                return;
            }
            int i21 = (seslDatePicker.f2371s2 + i15) % i19;
            Calendar calendar = this.f28781a;
            calendar.set(7, i21);
            String upperCase = seslDatePicker.f2336U2.format(calendar.getTime()).toUpperCase();
            int i22 = (((seslDatePicker.f2319H ? ((seslDatePicker.f2369r2 - 1) - i15) * 2 : i15 * 2) + 1) * i14) + i11;
            int i23 = iArr[i21];
            Paint paint = this.f28782b;
            paint.setColor(i23);
            canvas.drawText(upperCase, i22, i13, paint);
            i15++;
        }
    }
}
