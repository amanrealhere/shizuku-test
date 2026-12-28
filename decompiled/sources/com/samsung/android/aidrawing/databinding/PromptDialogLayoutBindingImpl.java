package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class PromptDialogLayoutBindingImpl extends PromptDialogLayoutBinding {

    /* JADX INFO: renamed from: j2 */
    public static final SparseIntArray f8881j2;

    /* JADX INFO: renamed from: i2 */
    public long f8882i2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8881j2 = sparseIntArray;
        sparseIntArray.put(R.id.save_dialog_text_input_layout, 1);
        sparseIntArray.put(R.id.save_dialog_edit_text, 2);
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f8882i2 = 0L;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8882i2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8882i2 = 1L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
