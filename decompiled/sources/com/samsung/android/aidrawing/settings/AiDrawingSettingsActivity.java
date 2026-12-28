package com.samsung.android.aidrawing.settings;

import android.R;
import android.os.Bundle;
import androidx.fragment.app.C0419a;
import androidx.fragment.app.C0445g1;
import kotlin.Metadata;
import p228j.AbstractActivityC5956p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSettingsActivity;", "Lj/p;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSettingsActivity extends AbstractActivityC5956p {
    @Override // p228j.AbstractActivityC5956p
    /* JADX INFO: renamed from: B */
    public final boolean mo5028B() {
        finish();
        return true;
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0445g1 c0445g1M1360w = m1360w();
        c0445g1M1360w.getClass();
        C0419a c0419a = new C0419a(c0445g1M1360w);
        c0419a.m1257i(R.id.content, new AiDrawingSettingsFragment(), null);
        c0419a.m1253e();
    }
}
