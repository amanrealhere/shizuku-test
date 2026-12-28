package p420ra;

import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p145fb.C4724e;
import p190ha.C5366a;

/* JADX INFO: renamed from: ra.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8938j {

    /* JADX INFO: renamed from: c */
    public float f37225c;

    /* JADX INFO: renamed from: d */
    public float f37226d;

    /* JADX INFO: renamed from: f */
    public final WeakReference f37228f;

    /* JADX INFO: renamed from: g */
    public C4724e f37229g;

    /* JADX INFO: renamed from: a */
    public final TextPaint f37223a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    public final C8936h f37224b = new C8936h(this);

    /* JADX INFO: renamed from: e */
    public boolean f37227e = true;

    public C8938j(C5366a c5366a) {
        this.f37228f = new WeakReference(null);
        this.f37228f = new WeakReference(c5366a);
    }

    /* JADX INFO: renamed from: a */
    public final void m18230a(String str) {
        TextPaint textPaint = this.f37223a;
        this.f37225c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f37226d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f37227e = false;
    }
}
