package com.samsung.android.aidrawing.databinding;

import com.samsung.android.app.smartcapture.R;
import p004a3.C0076d;

/* JADX INFO: loaded from: classes.dex */
public class RootLayoutBindingImpl extends RootLayoutBinding {

    /* JADX INFO: renamed from: p2 */
    public static final C0076d f8893p2;

    /* JADX INFO: renamed from: o2 */
    public long f8894o2;

    static {
        C0076d c0076d = new C0076d(22);
        f8893p2 = c0076d;
        int[] iArr = {R.layout.ai_drawing_toolbar_layout, R.layout.ai_drawing_debug_capsule_layout, R.layout.ai_drawing_body_layout};
        ((String[][]) c0076d.f178b)[1] = new String[]{"ai_drawing_toolbar_layout", "ai_drawing_debug_capsule_layout", "ai_drawing_body_layout"};
        ((int[][]) c0076d.f179c)[1] = new int[]{2, 3, 4};
        ((int[][]) c0076d.f180d)[1] = iArr;
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        synchronized (this) {
            this.f8894o2 = 0L;
        }
        this.f8892m2.m13163e();
        this.f8890k2.m13163e();
        this.f8889j2.m13163e();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                if (this.f8894o2 != 0) {
                    return true;
                }
                return this.f8892m2.mo4923g() || this.f8890k2.mo4923g() || this.f8889j2.mo4923g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8894o2 = 8L;
        }
        this.f8892m2.mo4924h();
        this.f8890k2.mo4924h();
        this.f8889j2.mo4924h();
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8894o2 |= 1;
        }
        return true;
    }
}
