package com.samsung.android.app.smartcapture.solution.repository;

import android.content.Context;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpRepository;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface SecMpRepository {
    /* JADX INFO: renamed from: a */
    void mo8027a(Context context, BarcodeEntity barcodeEntity, long j11);

    /* JADX INFO: renamed from: b */
    void mo8028b(Context context, MultimodalEntity multimodalEntity, long j11);
}
