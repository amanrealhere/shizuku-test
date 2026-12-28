package p145fb;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import p474u9.AbstractC10258s8;

/* JADX INFO: renamed from: fb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4723d extends AbstractC10258s8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f23040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextPaint f23041b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC10258s8 f23042c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4724e f23043d;

    public C4723d(C4724e c4724e, Context context, TextPaint textPaint, AbstractC10258s8 abstractC10258s8) {
        this.f23043d = c4724e;
        this.f23040a = context;
        this.f23041b = textPaint;
        this.f23042c = abstractC10258s8;
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: a */
    public final void mo12204a(int i11) {
        this.f23042c.mo12204a(i11);
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: b */
    public final void mo12205b(Typeface typeface, boolean z9) {
        this.f23043d.m12212e(this.f23040a, this.f23041b, typeface);
        this.f23042c.mo12205b(typeface, z9);
    }
}
