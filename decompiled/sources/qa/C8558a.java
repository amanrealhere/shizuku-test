package qa;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import p301m3.AbstractC7140c;
import p474u9.AbstractC10238q8;
import p545x9.AbstractC11845q;

/* JADX INFO: renamed from: qa.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8558a {

    /* JADX INFO: renamed from: f */
    public static final int f36169f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f36170a;

    /* JADX INFO: renamed from: b */
    public final int f36171b;

    /* JADX INFO: renamed from: c */
    public final int f36172c;

    /* JADX INFO: renamed from: d */
    public final int f36173d;

    /* JADX INFO: renamed from: e */
    public final float f36174e;

    public C8558a(Context context) {
        Integer numValueOf;
        Integer numValueOf2;
        boolean zM19508b = AbstractC10238q8.m19508b(context, R.attr.elevationOverlayEnabled, false);
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, R.attr.elevationOverlayColor);
        Integer numValueOf3 = null;
        if (typedValueM19507a != null) {
            int i11 = typedValueM19507a.resourceId;
            numValueOf = Integer.valueOf(i11 != 0 ? context.getColor(i11) : typedValueM19507a.data);
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        TypedValue typedValueM19507a2 = AbstractC10238q8.m19507a(context, R.attr.elevationOverlayAccentColor);
        if (typedValueM19507a2 != null) {
            int i12 = typedValueM19507a2.resourceId;
            numValueOf2 = Integer.valueOf(i12 != 0 ? context.getColor(i12) : typedValueM19507a2.data);
        } else {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        TypedValue typedValueM19507a3 = AbstractC10238q8.m19507a(context, R.attr.colorSurface);
        if (typedValueM19507a3 != null) {
            int i13 = typedValueM19507a3.resourceId;
            numValueOf3 = Integer.valueOf(i13 != 0 ? context.getColor(i13) : typedValueM19507a3.data);
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f36170a = zM19508b;
        this.f36171b = iIntValue;
        this.f36172c = iIntValue2;
        this.f36173d = iIntValue3;
        this.f36174e = f11;
    }

    /* JADX INFO: renamed from: a */
    public final int m17656a(float f11, int i11) {
        int i12;
        if (!this.f36170a || AbstractC7140c.m15475i(i11, ScoverState.TYPE_NFC_SMART_COVER) != this.f36173d) {
            return i11;
        }
        float f12 = this.f36174e;
        float fMin = (f12 <= 0.0f || f11 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f11 / f12)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i11);
        int iM21168c = AbstractC11845q.m21168c(fMin, AbstractC7140c.m15475i(i11, ScoverState.TYPE_NFC_SMART_COVER), this.f36171b);
        if (fMin > 0.0f && (i12 = this.f36172c) != 0) {
            iM21168c = AbstractC7140c.m15473g(AbstractC7140c.m15475i(i12, f36169f), iM21168c);
        }
        return AbstractC7140c.m15475i(iM21168c, iAlpha);
    }
}
