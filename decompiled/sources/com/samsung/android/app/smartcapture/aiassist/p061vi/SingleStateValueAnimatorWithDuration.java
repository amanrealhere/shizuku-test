package com.samsung.android.app.smartcapture.aiassist.p061vi;

import android.animation.ValueAnimator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/SingleStateValueAnimatorWithDuration;", "Lcom/samsung/android/app/smartcapture/aiassist/vi/SingleStateValueAnimator;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SingleStateValueAnimatorWithDuration extends SingleStateValueAnimator {

    /* JADX INFO: renamed from: f */
    public long f12526f;

    /* JADX INFO: renamed from: g */
    public Runnable f12527g;

    @Override // com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator
    /* JADX INFO: renamed from: a */
    public final void mo6115a(float f11) {
        if (this.f12523d != 0.0f) {
            super.mo6115a(0.0f);
            return;
        }
        ValueAnimator valueAnimator = this.f12524e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator
    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF12526f() {
        return this.f12526f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator
    /* JADX INFO: renamed from: c */
    public final void mo6117c() {
        this.f12527g.run();
    }
}
