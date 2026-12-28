package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class AiDrawingSettingsLayoutBindingImpl extends AiDrawingSettingsLayoutBinding {

    /* JADX INFO: renamed from: o2 */
    public static final SparseIntArray f8833o2;

    /* JADX INFO: renamed from: n2 */
    public long f8834n2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8833o2 = sparseIntArray;
        sparseIntArray.put(R.id.image_style_layout, 1);
        sparseIntArray.put(R.id.image_style_spinner, 2);
        sparseIntArray.put(R.id.guidance_scale_layout, 3);
        sparseIntArray.put(R.id.guidance_scale_layout_spinner, 4);
        sparseIntArray.put(R.id.original_image_weight_layout, 5);
        sparseIntArray.put(R.id.original_image_weight_spinner, 6);
        sparseIntArray.put(R.id.edit_mode_layout, 7);
        sparseIntArray.put(R.id.edit_mode_spinner, 8);
        sparseIntArray.put(R.id.imagen_model_layout, 9);
        sparseIntArray.put(R.id.imagen_model_spinner, 10);
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f8834n2 = 0L;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8834n2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8834n2 = 1L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
