package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.samsung.android.aidrawing.generated.callback.OnClickListener;
import com.samsung.android.aidrawing.view.viewmodel.StylePopupViewModel;
import com.samsung.android.app.smartcapture.R;
import java.io.IOException;
import p210i4.AbstractC5638l;
import p210i4.C5632f;

/* JADX INFO: loaded from: classes.dex */
public class StylePopupLayoutBindingImpl extends StylePopupLayoutBinding implements OnClickListener.Listener {

    /* JADX INFO: renamed from: v2 */
    public static final SparseIntArray f8902v2;

    /* JADX INFO: renamed from: p2 */
    public final OnClickListener f8903p2;

    /* JADX INFO: renamed from: q2 */
    public final OnClickListener f8904q2;

    /* JADX INFO: renamed from: r2 */
    public final OnClickListener f8905r2;

    /* JADX INFO: renamed from: s2 */
    public final OnClickListener f8906s2;

    /* JADX INFO: renamed from: t2 */
    public final OnClickListener f8907t2;

    /* JADX INFO: renamed from: u2 */
    public long f8908u2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8902v2 = sparseIntArray;
        sparseIntArray.put(R.id.style_popup_main_layout, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StylePopupLayoutBindingImpl(View view) {
        Object[] objArrM13162j = AbstractC5638l.m13162j(view, 7, null, f8902v2);
        TextView textView = (TextView) objArrM13162j[1];
        TextView textView2 = (TextView) objArrM13162j[2];
        TextView textView3 = (TextView) objArrM13162j[3];
        TextView textView4 = (TextView) objArrM13162j[4];
        TextView textView5 = (TextView) objArrM13162j[5];
        super(null, view, textView, textView2, textView3, textView4, textView5);
        this.f8908u2 = -1L;
        ((FrameLayout) objArrM13162j[0]).setTag(null);
        this.f8896i2.setTag("1");
        this.f8897j2.setTag("2");
        this.f8898k2.setTag("3");
        this.f8899l2.setTag("4");
        this.f8900m2.setTag("5");
        view.setTag(R.id.dataBinding, this);
        this.f8903p2 = new OnClickListener(this, 1);
        this.f8904q2 = new OnClickListener(this, 5);
        this.f8905r2 = new OnClickListener(this, 2);
        this.f8906s2 = new OnClickListener(this, 3);
        this.f8907t2 = new OnClickListener(this, 4);
        mo4924h();
    }

    @Override // com.samsung.android.aidrawing.generated.callback.OnClickListener.Listener
    /* JADX INFO: renamed from: a */
    public final void mo4927a(View view, int i11) throws Throwable {
        StylePopupViewModel stylePopupViewModel;
        if (i11 == 1) {
            StylePopupViewModel stylePopupViewModel2 = this.f8901n2;
            if (stylePopupViewModel2 != null) {
                stylePopupViewModel2.m5169a(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            StylePopupViewModel stylePopupViewModel3 = this.f8901n2;
            if (stylePopupViewModel3 != null) {
                stylePopupViewModel3.m5169a(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            StylePopupViewModel stylePopupViewModel4 = this.f8901n2;
            if (stylePopupViewModel4 != null) {
                stylePopupViewModel4.m5169a(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            if (i11 == 5 && (stylePopupViewModel = this.f8901n2) != null) {
                stylePopupViewModel.m5169a(view);
                return;
            }
            return;
        }
        StylePopupViewModel stylePopupViewModel5 = this.f8901n2;
        if (stylePopupViewModel5 != null) {
            stylePopupViewModel5.m5169a(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() throws IOException {
        long j11;
        int i11;
        synchronized (this) {
            j11 = this.f8908u2;
            this.f8908u2 = 0L;
        }
        StylePopupViewModel stylePopupViewModel = this.f8901n2;
        long j12 = 7 & j11;
        if (j12 == 0) {
            i11 = 0;
        } else {
            C5632f c5632f = stylePopupViewModel != null ? stylePopupViewModel.f9870b : null;
            m13168p(c5632f);
            if (c5632f != null) {
                i11 = c5632f.f25692b;
            } else {
                i11 = 0;
            }
        }
        if ((j11 & 4) != 0) {
            this.f8896i2.setOnClickListener(this.f8903p2);
            this.f8897j2.setOnClickListener(this.f8905r2);
            this.f8898k2.setOnClickListener(this.f8906s2);
            this.f8899l2.setOnClickListener(this.f8907t2);
            this.f8900m2.setOnClickListener(this.f8904q2);
        }
        if (j12 != 0) {
            StylePopupViewModel.m5168b(this.f8896i2, i11);
            StylePopupViewModel.m5168b(this.f8897j2, i11);
            StylePopupViewModel.m5168b(this.f8898k2, i11);
            StylePopupViewModel.m5168b(this.f8899l2, i11);
            StylePopupViewModel.m5168b(this.f8900m2, i11);
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8908u2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8908u2 = 4L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8908u2 |= 1;
        }
        return true;
    }
}
