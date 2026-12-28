package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class ActivityDrawingBindingImpl extends ActivityDrawingBinding {

    /* JADX INFO: renamed from: o2 */
    public static final SparseIntArray f8761o2;

    /* JADX INFO: renamed from: n2 */
    public long f8762n2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8761o2 = sparseIntArray;
        sparseIntArray.put(R.id.empty_window_view, 2);
        sparseIntArray.put(R.id.main_layout, 3);
        sparseIntArray.put(R.id.panel_top_gradation, 4);
        sparseIntArray.put(R.id.rootLayout, 5);
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f8762n2 = 0L;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8762n2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8762n2 = 2L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
