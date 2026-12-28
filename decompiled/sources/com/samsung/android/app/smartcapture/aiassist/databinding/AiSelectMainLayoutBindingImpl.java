package com.samsung.android.app.smartcapture.aiassist.databinding;

import android.util.SparseIntArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class AiSelectMainLayoutBindingImpl extends AiSelectMainLayoutBinding {

    /* JADX INFO: renamed from: y2 */
    public static final SparseIntArray f11957y2;

    /* JADX INFO: renamed from: x2 */
    public long f11958x2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11957y2 = sparseIntArray;
        sparseIntArray.put(R.id.overlay_view, 1);
        sparseIntArray.put(R.id.pre_interaction_view, 2);
        sparseIntArray.put(R.id.contextual_action, 3);
        sparseIntArray.put(R.id.capsule_parent, 4);
        sparseIntArray.put(R.id.text_extraction_view, 5);
        sparseIntArray.put(R.id.gif_animation_view, 6);
        sparseIntArray.put(R.id.objectCaptureLayout, 7);
        sparseIntArray.put(R.id.objectCaptureResultLayout, 8);
        sparseIntArray.put(R.id.loading_icon, 9);
        sparseIntArray.put(R.id.capsule_root_layout, 10);
        sparseIntArray.put(R.id.toolbar_layout, 11);
        sparseIntArray.put(R.id.basic_capsule_container, 12);
        sparseIntArray.put(R.id.external_search_button_layout, 13);
        sparseIntArray.put(R.id.text_button_layout, 14);
        sparseIntArray.put(R.id.capsule_layout_container, 15);
        sparseIntArray.put(R.id.more_root_layout, 16);
        sparseIntArray.put(R.id.translate_layout_container, 17);
        sparseIntArray.put(R.id.rewind_layout, 18);
        sparseIntArray.put(R.id.rewind_image_recycler_view, 19);
        sparseIntArray.put(R.id.rewind_select_button, 20);
        sparseIntArray.put(R.id.feedback_container, 21);
        sparseIntArray.put(R.id.feedback_button_positive, 22);
        sparseIntArray.put(R.id.feedback_button_negative, 23);
        sparseIntArray.put(R.id.resizable_area_container, 24);
        sparseIntArray.put(R.id.resizable_area_left_top_container, 25);
        sparseIntArray.put(R.id.resizable_area_left_top, 26);
        sparseIntArray.put(R.id.resizable_area_left_bottom_container, 27);
        sparseIntArray.put(R.id.resizable_area_left_bottom, 28);
        sparseIntArray.put(R.id.resizable_area_right_top_container, 29);
        sparseIntArray.put(R.id.resizable_area_right_top, 30);
        sparseIntArray.put(R.id.resizable_area_right_bottom_container, 31);
        sparseIntArray.put(R.id.resizable_area_right_bottom, 32);
        sparseIntArray.put(R.id.close_button, 33);
        sparseIntArray.put(R.id.ai_select_guide_icon, 34);
        sparseIntArray.put(R.id.progress_default, 35);
        sparseIntArray.put(R.id.progress_translate, 36);
        sparseIntArray.put(R.id.ai_select_guide_container, 37);
        sparseIntArray.put(R.id.ai_select_guide_text, 38);
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f11958x2 = 0L;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f11958x2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f11958x2 = 2L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
