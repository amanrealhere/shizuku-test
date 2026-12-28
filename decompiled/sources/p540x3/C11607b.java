package p540x3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import java.util.Arrays;

/* JADX INFO: renamed from: x3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11607b extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public Drawable.ConstantState f44955a;

    /* JADX INFO: renamed from: b */
    public int f44956b;

    /* JADX INFO: renamed from: c */
    public int f44957c;

    /* JADX INFO: renamed from: d */
    public int f44958d;

    /* JADX INFO: renamed from: e */
    public float f44959e;

    /* JADX INFO: renamed from: f */
    public float f44960f;

    /* JADX INFO: renamed from: g */
    public float f44961g;

    /* JADX INFO: renamed from: h */
    public float f44962h;

    /* JADX INFO: renamed from: i */
    public float f44963i;

    /* JADX INFO: renamed from: j */
    public float f44964j;

    /* JADX INFO: renamed from: k */
    public float f44965k;

    /* JADX INFO: renamed from: l */
    public float f44966l;

    /* JADX INFO: renamed from: m */
    public float f44967m;

    /* JADX INFO: renamed from: n */
    public int[] f44968n;

    /* JADX INFO: renamed from: o */
    public float[] f44969o;

    /* JADX INFO: renamed from: p */
    public int f44970p;

    /* JADX INFO: renamed from: q */
    public int[] f44971q;

    /* JADX INFO: renamed from: r */
    public float[] f44972r;

    /* JADX INFO: renamed from: s */
    public int f44973s;

    /* JADX INFO: renamed from: t */
    public boolean f44974t;

    /* JADX INFO: renamed from: u */
    public int[] f44975u;

    public C11607b(C11607b c11607b) {
        this.f44956b = 0;
        this.f44957c = 0;
        this.f44958d = 0;
        this.f44959e = 0.0f;
        this.f44960f = 0.0f;
        this.f44961g = 0.0f;
        this.f44962h = 0.0f;
        this.f44963i = -1.0f;
        this.f44964j = -1.0f;
        this.f44965k = -1.0f;
        this.f44966l = -1.0f;
        this.f44967m = -1.0f;
        this.f44970p = 270;
        this.f44973s = 270;
        this.f44974t = true;
        this.f44975u = StateSet.WILD_CARD;
        if (c11607b != null) {
            this.f44955a = c11607b.f44955a;
            this.f44956b = c11607b.f44956b;
            this.f44957c = c11607b.f44957c;
            this.f44958d = c11607b.f44958d;
            this.f44959e = c11607b.f44959e;
            this.f44960f = c11607b.f44960f;
            this.f44961g = c11607b.f44961g;
            this.f44962h = c11607b.f44962h;
            this.f44963i = c11607b.f44963i;
            this.f44964j = c11607b.f44964j;
            this.f44965k = c11607b.f44965k;
            this.f44966l = c11607b.f44966l;
            this.f44967m = c11607b.f44967m;
            int[] iArr = c11607b.f44968n;
            this.f44968n = iArr != null ? (int[]) iArr.clone() : null;
            float[] fArr = c11607b.f44969o;
            this.f44969o = fArr != null ? (float[]) fArr.clone() : null;
            this.f44970p = c11607b.f44970p;
            int[] iArr2 = c11607b.f44971q;
            this.f44971q = iArr2 != null ? (int[]) iArr2.clone() : null;
            float[] fArr2 = c11607b.f44972r;
            this.f44972r = fArr2 != null ? (float[]) fArr2.clone() : null;
            this.f44973s = c11607b.f44973s;
            this.f44974t = c11607b.f44974t;
            int[] iArr3 = c11607b.f44975u;
            this.f44975u = Arrays.copyOf(iArr3, iArr3.length);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        Drawable.ConstantState constantState = this.f44955a;
        return this.f44956b | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new SeslStrokeDrawable(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new SeslStrokeDrawable(this, resources);
    }
}
