package p436s;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.TypedValue;
import com.samsung.android.app.smartcapture.R;
import p301m3.C7141d;
import p545x9.AbstractC11782k8;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: s.c */
/* JADX INFO: loaded from: classes.dex */
public class C9360c {

    /* JADX INFO: renamed from: a */
    public final int f38394a;

    /* JADX INFO: renamed from: b */
    public final C9359b f38395b;

    /* JADX INFO: renamed from: c */
    public final C9359b f38396c;

    /* JADX INFO: renamed from: d */
    public final C9359b f38397d;

    /* JADX INFO: renamed from: e */
    public final C9359b f38398e;

    /* JADX INFO: renamed from: f */
    public int f38399f;

    /* JADX INFO: renamed from: g */
    public int f38400g;

    /* JADX INFO: renamed from: h */
    public int f38401h;

    /* JADX INFO: renamed from: i */
    public int f38402i;

    /* JADX INFO: renamed from: j */
    public int f38403j;

    /* JADX INFO: renamed from: k */
    public final Rect f38404k = new Rect();

    /* JADX INFO: renamed from: l */
    public C7141d f38405l = null;

    public C9360c(Context context, int i11) {
        int color;
        int i12;
        int i13;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_rounded_corner_radius);
        this.f38394a = dimensionPixelSize;
        boolean zM21089a = AbstractC11782k8.m21089a(context);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.roundedCornerColor, typedValue, true);
        int i14 = typedValue.resourceId;
        if (i14 <= 0 || (i13 = typedValue.type) < 28 || i13 > 31) {
            color = typedValue.data;
            if (color <= 0 || (i12 = typedValue.type) < 28 || i12 > 31) {
                color = resources.getColor(!zM21089a ? R.color.sesl_round_and_bgcolor_dark : R.color.sesl_round_and_bgcolor_light);
            }
        } else {
            color = resources.getColor(i14);
        }
        this.f38402i = color;
        this.f38401h = color;
        this.f38400g = color;
        this.f38399f = color;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN);
        C9359b c9359b = new C9359b(dimensionPixelSize, paint, 0.0f);
        this.f38395b = c9359b;
        c9359b.f38391d = porterDuffColorFilter;
        C9359b c9359b2 = new C9359b(dimensionPixelSize, paint, 90.0f);
        this.f38396c = c9359b2;
        c9359b2.f38391d = porterDuffColorFilter;
        C9359b c9359b3 = new C9359b(dimensionPixelSize, paint, 270.0f);
        this.f38397d = c9359b3;
        c9359b3.f38391d = porterDuffColorFilter;
        C9359b c9359b4 = new C9359b(dimensionPixelSize, paint, 180.0f);
        this.f38398e = c9359b4;
        c9359b4.f38391d = porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: a */
    public final void m18525a(Canvas canvas) {
        Rect rect = this.f38404k;
        int i11 = rect.left;
        C7141d c7141d = this.f38405l;
        int i12 = i11 + (c7141d != null ? c7141d.f30400a : 0);
        int i13 = rect.right - (c7141d != null ? c7141d.f30402c : 0);
        int i14 = rect.top + (c7141d != null ? c7141d.f30401b : 0);
        int i15 = rect.bottom - (c7141d != null ? c7141d.f30403d : 0);
        int i16 = this.f38403j & 1;
        int i17 = this.f38394a;
        if (i16 != 0) {
            C9359b c9359b = this.f38395b;
            c9359b.setBounds(i12, i14, i12 + i17, i14 + i17);
            c9359b.draw(canvas);
        }
        if ((this.f38403j & 2) != 0) {
            C9359b c9359b2 = this.f38396c;
            c9359b2.setBounds(i13 - i17, i14, i13, i14 + i17);
            c9359b2.draw(canvas);
        }
        if ((this.f38403j & 4) != 0) {
            C9359b c9359b3 = this.f38397d;
            c9359b3.setBounds(i12, i15 - i17, i12 + i17, i15);
            c9359b3.draw(canvas);
        }
        if ((this.f38403j & 8) != 0) {
            C9359b c9359b4 = this.f38398e;
            c9359b4.setBounds(i13 - i17, i15 - i17, i13, i15);
            c9359b4.draw(canvas);
        }
        int i18 = this.f38399f;
        if (i18 == this.f38400g && i18 == this.f38401h && i18 == this.f38402i) {
            Paint paint = new Paint();
            paint.setColor(i18);
            C7141d c7141d2 = this.f38405l;
            if (c7141d2 != null && c7141d2.f30401b > 0) {
                C7141d c7141d3 = this.f38405l;
                canvas.drawRect(new Rect(i12 - c7141d3.f30400a, i14 - c7141d3.f30401b, c7141d3.f30402c + i13, i14), paint);
            }
            C7141d c7141d4 = this.f38405l;
            if (c7141d4 != null && c7141d4.f30403d > 0) {
                C7141d c7141d5 = this.f38405l;
                canvas.drawRect(new Rect(i12 - c7141d5.f30400a, i15, c7141d5.f30402c + i13, c7141d5.f30403d + i15), paint);
            }
            C7141d c7141d6 = this.f38405l;
            if (c7141d6 != null && c7141d6.f30400a > 0) {
                C7141d c7141d7 = this.f38405l;
                canvas.drawRect(new Rect(i12 - c7141d7.f30400a, i14 - c7141d7.f30401b, i12, c7141d7.f30403d + i15), paint);
            }
            C7141d c7141d8 = this.f38405l;
            if (c7141d8 == null || c7141d8.f30402c <= 0) {
                return;
            }
            C7141d c7141d9 = this.f38405l;
            canvas.drawRect(new Rect(i13, i14 - c7141d9.f30401b, c7141d9.f30402c + i13, i15 + c7141d9.f30403d), paint);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18526b(int i11, int i12) {
        if (i11 == 0) {
            throw new IllegalArgumentException("There is no rounded corner on = " + this);
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        if ((i11 & 1) != 0) {
            this.f38399f = i12;
            this.f38395b.f38391d = porterDuffColorFilter;
        }
        if ((i11 & 2) != 0) {
            this.f38400g = i12;
            this.f38396c.f38391d = porterDuffColorFilter;
        }
        this.f38401h = i12;
        this.f38397d.f38391d = porterDuffColorFilter;
        this.f38402i = i12;
        this.f38398e.f38391d = porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: c */
    public final void m18527c(int i11) {
        if ((i11 & (-16)) != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Use wrong rounded corners to the param, corners = "));
        }
        this.f38403j = i11;
    }
}
