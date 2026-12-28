package p336o4;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: renamed from: o4.u */
/* JADX INFO: loaded from: classes.dex */
public final class C7814u implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f32631a = false;

    /* JADX INFO: renamed from: b */
    public Spannable f32632b;

    public C7814u(Spannable spannable) {
        this.f32632b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        return this.f32632b.charAt(i11);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f32632b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f32632b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f32632b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f32632b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f32632b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i11, int i12, Class cls) {
        return this.f32632b.getSpans(i11, i12, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f32632b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i11, int i12, Class cls) {
        return this.f32632b.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f32632b;
        if (!this.f32631a && (spannable instanceof PrecomputedText)) {
            this.f32632b = new SpannableString(spannable);
        }
        this.f32631a = true;
        this.f32632b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i11, int i12, int i13) {
        Spannable spannable = this.f32632b;
        if (!this.f32631a && (spannable instanceof PrecomputedText)) {
            this.f32632b = new SpannableString(spannable);
        }
        this.f32631a = true;
        this.f32632b.setSpan(obj, i11, i12, i13);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        return this.f32632b.subSequence(i11, i12);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f32632b.toString();
    }
}
