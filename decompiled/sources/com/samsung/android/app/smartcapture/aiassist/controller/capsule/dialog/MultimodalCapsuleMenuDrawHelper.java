package com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import p015ak.RunnableC0272g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/MultimodalCapsuleMenuDrawHelper;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/BasicCapsuleMenuDrawHelper;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MultimodalCapsuleMenuDrawHelper extends BasicCapsuleMenuDrawHelper {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f11050b = 0;

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BasicCapsuleMenuDrawHelper
    /* JADX INFO: renamed from: e */
    public final void mo5760e(Context context) {
        SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
        if (seslProgressBar != null) {
            seslProgressBar.post(new RunnableC0272g(3, seslProgressBar));
        }
    }
}
