package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class AiDrawingFtuDialogBindingImpl extends AiDrawingFtuDialogBinding {

    /* JADX INFO: renamed from: n2 */
    public static final SparseIntArray f8826n2;

    /* JADX INFO: renamed from: m2 */
    public long f8827m2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8826n2 = sparseIntArray;
        sparseIntArray.put(R.id.ai_drawing_ftu_dialog_desc_text_view, 1);
        sparseIntArray.put(R.id.when_you_generate_text_view, 2);
        sparseIntArray.put(R.id.check_our_privacy_text_view, 3);
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f8827m2 = 0L;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8827m2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8827m2 = 1L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
