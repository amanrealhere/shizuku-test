package com.samsung.android.app.smartcapture.smartselect.view.lasso;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CroppingMatrix {

    /* JADX INFO: renamed from: a */
    public final int[] f16359a;

    /* JADX INFO: renamed from: b */
    public final PortraitMarkingPolicy f16360b;

    /* JADX INFO: renamed from: c */
    public final LandscapeMarkingPolicy f16361c;

    /* JADX INFO: renamed from: d */
    public MarkingPolicy f16362d;

    public static final class LandscapeMarkingPolicy extends MarkingPolicy {
        @Override // com.samsung.android.app.smartcapture.smartselect.view.lasso.CroppingMatrix.MarkingPolicy
        /* JADX INFO: renamed from: a */
        public final int mo7813a(int i11, int i12) {
            return (i11 * this.f16363a) + i12;
        }
    }

    public static abstract class MarkingPolicy {

        /* JADX INFO: renamed from: a */
        public final int f16363a;

        /* JADX INFO: renamed from: b */
        public final int f16364b;

        public MarkingPolicy(int i11, int i12) {
            this.f16363a = i11;
            this.f16364b = i12;
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo7813a(int i11, int i12);
    }

    public static final class PortraitMarkingPolicy extends MarkingPolicy {
        @Override // com.samsung.android.app.smartcapture.smartselect.view.lasso.CroppingMatrix.MarkingPolicy
        /* JADX INFO: renamed from: a */
        public final int mo7813a(int i11, int i12) {
            return (i11 * this.f16364b) + i12;
        }
    }

    public CroppingMatrix(int i11, int i12, boolean z9) {
        this.f16359a = null;
        int[] iArr = new int[i11 * i12];
        this.f16359a = iArr;
        PortraitMarkingPolicy portraitMarkingPolicy = new PortraitMarkingPolicy(i11, i12);
        this.f16360b = portraitMarkingPolicy;
        LandscapeMarkingPolicy landscapeMarkingPolicy = new LandscapeMarkingPolicy(i11, i12);
        this.f16361c = landscapeMarkingPolicy;
        this.f16362d = z9 ? portraitMarkingPolicy : landscapeMarkingPolicy;
        Arrays.fill(iArr, LassoConstants.f16369e);
    }

    /* JADX INFO: renamed from: a */
    public final int m7811a(int i11, int i12) {
        return this.f16359a[this.f16362d.mo7813a(i11, i12)];
    }

    /* JADX INFO: renamed from: b */
    public final void m7812b(int i11, int i12, int i13) {
        this.f16359a[this.f16362d.mo7813a(i11, i12)] = i13;
    }
}
