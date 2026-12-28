package p022b;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p367p5.C8164u0;
import p491v.AbstractC10577q0;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0955b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4024a = 2;

    /* JADX INFO: renamed from: b */
    public final int f4025b;

    /* JADX INFO: renamed from: c */
    public final Object f4026c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4027d;

    public RunnableC0955b(C0956c c0956c, int i11, Bundle bundle) {
        this.f4027d = c0956c;
        this.f4025b = i11;
        this.f4026c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f4024a;
        int i12 = this.f4025b;
        Object obj = this.f4027d;
        Object obj2 = this.f4026c;
        switch (i11) {
            case 0:
                ((C0956c) obj).mo595a(i12, (Bundle) obj2);
                break;
            case 1:
                ((BottomSheetBehavior) obj).m3688G((View) obj2, i12, false);
                break;
            default:
                TextView textView = (TextView) obj2;
                Typeface typeface = (Typeface) obj;
                C8164u0 c8164u0 = AbstractC10577q0.f42268a;
                String fontVariationSettings = textView.getFontVariationSettings();
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    AbstractC10577q0.m19870c(textView, null);
                }
                textView.setTypeface(typeface, i12);
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    AbstractC10577q0.m19870c(textView, fontVariationSettings);
                }
                break;
        }
    }

    public RunnableC0955b(TextView textView, Typeface typeface, int i11) {
        this.f4026c = textView;
        this.f4027d = typeface;
        this.f4025b = i11;
    }

    public RunnableC0955b(BottomSheetBehavior bottomSheetBehavior, View view, int i11) {
        this.f4027d = bottomSheetBehavior;
        this.f4026c = view;
        this.f4025b = i11;
    }
}
