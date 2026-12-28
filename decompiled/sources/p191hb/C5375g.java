package p191hb;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.samsung.android.sdk.cover.ScoverState;
import qa.C8558a;

/* JADX INFO: renamed from: hb.g */
/* JADX INFO: loaded from: classes.dex */
public class C5375g extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public C5381m f24903a;

    /* JADX INFO: renamed from: b */
    public C5392x f24904b;

    /* JADX INFO: renamed from: c */
    public C8558a f24905c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f24906d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f24907e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f24908f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f24909g;

    /* JADX INFO: renamed from: h */
    public Rect f24910h;

    /* JADX INFO: renamed from: i */
    public final float f24911i;

    /* JADX INFO: renamed from: j */
    public float f24912j;

    /* JADX INFO: renamed from: k */
    public float f24913k;

    /* JADX INFO: renamed from: l */
    public int f24914l;

    /* JADX INFO: renamed from: m */
    public float f24915m;

    /* JADX INFO: renamed from: n */
    public float f24916n;

    /* JADX INFO: renamed from: o */
    public int f24917o;

    /* JADX INFO: renamed from: p */
    public int f24918p;

    /* JADX INFO: renamed from: q */
    public final Paint.Style f24919q;

    public C5375g(C5381m c5381m) {
        this.f24906d = null;
        this.f24907e = null;
        this.f24908f = null;
        this.f24909g = PorterDuff.Mode.SRC_IN;
        this.f24910h = null;
        this.f24911i = 1.0f;
        this.f24912j = 1.0f;
        this.f24914l = ScoverState.TYPE_NFC_SMART_COVER;
        this.f24915m = 0.0f;
        this.f24916n = 0.0f;
        this.f24917o = 0;
        this.f24918p = 0;
        this.f24919q = Paint.Style.FILL_AND_STROKE;
        this.f24903a = c5381m;
        this.f24905c = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C5377i c5377i = new C5377i(this);
        c5377i.f24935f = true;
        c5377i.f24947s = true;
        return c5377i;
    }

    public C5375g(C5375g c5375g) {
        this.f24906d = null;
        this.f24907e = null;
        this.f24908f = null;
        this.f24909g = PorterDuff.Mode.SRC_IN;
        this.f24910h = null;
        this.f24911i = 1.0f;
        this.f24912j = 1.0f;
        this.f24914l = ScoverState.TYPE_NFC_SMART_COVER;
        this.f24915m = 0.0f;
        this.f24916n = 0.0f;
        this.f24917o = 0;
        this.f24918p = 0;
        this.f24919q = Paint.Style.FILL_AND_STROKE;
        this.f24903a = c5375g.f24903a;
        this.f24904b = c5375g.f24904b;
        this.f24905c = c5375g.f24905c;
        this.f24913k = c5375g.f24913k;
        this.f24906d = c5375g.f24906d;
        this.f24907e = c5375g.f24907e;
        this.f24909g = c5375g.f24909g;
        this.f24908f = c5375g.f24908f;
        this.f24914l = c5375g.f24914l;
        this.f24911i = c5375g.f24911i;
        this.f24918p = c5375g.f24918p;
        this.f24912j = c5375g.f24912j;
        this.f24915m = c5375g.f24915m;
        this.f24916n = c5375g.f24916n;
        this.f24917o = c5375g.f24917o;
        this.f24919q = c5375g.f24919q;
        if (c5375g.f24910h != null) {
            this.f24910h = new Rect(c5375g.f24910h);
        }
    }
}
