package p368p6;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.picker.widget.SeslDatePicker;
import androidx.viewpager.widget.ViewPager;
import p278l5.C6586e;

/* JADX INFO: renamed from: p6.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8175a {

    /* JADX INFO: renamed from: a */
    public final DataSetObservable f34546a = new DataSetObservable();

    /* JADX INFO: renamed from: b */
    public DataSetObserver f34547b;

    /* JADX INFO: renamed from: a */
    public final void m17298a(ViewPager viewPager, int i11, Object obj) {
        PathInterpolator pathInterpolator = SeslDatePicker.f2311k3;
        viewPager.removeView((View) obj);
        ((C6586e) this).f28765c.remove(i11);
    }

    /* JADX INFO: renamed from: b */
    public final void m17299b() {
        C6586e c6586e = (C6586e) this;
        PathInterpolator pathInterpolator = SeslDatePicker.f2311k3;
        c6586e.f28766d = null;
        c6586e.f28767e = null;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo14649c();

    /* JADX INFO: renamed from: d */
    public final void m17300d() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f34547b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f34546a.notifyChanged();
    }

    /* JADX INFO: renamed from: e */
    public final void m17301e() {
        C6586e c6586e = (C6586e) this;
        PathInterpolator pathInterpolator = SeslDatePicker.f2311k3;
        c6586e.f28766d = null;
        c6586e.f28767e = null;
    }
}
