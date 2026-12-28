package p336o4;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: o4.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7810q implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a */
    public final Object f32618a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f32619b = new AtomicInteger(0);

    public C7810q(Object obj) {
        this.f32618a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f32618a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        ((TextWatcher) this.f32618a).beforeTextChanged(charSequence, i11, i12, i13);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i11, int i12) {
        if (this.f32619b.get() <= 0 || !(obj instanceof C7813t)) {
            ((SpanWatcher) this.f32618a).onSpanAdded(spannable, obj, i11, i12);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i11, int i12, int i13, int i14) {
        if (this.f32619b.get() <= 0 || !(obj instanceof C7813t)) {
            ((SpanWatcher) this.f32618a).onSpanChanged(spannable, obj, i11, i12, i13, i14);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i11, int i12) {
        if (this.f32619b.get() <= 0 || !(obj instanceof C7813t)) {
            ((SpanWatcher) this.f32618a).onSpanRemoved(spannable, obj, i11, i12);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        ((TextWatcher) this.f32618a).onTextChanged(charSequence, i11, i12, i13);
    }
}
