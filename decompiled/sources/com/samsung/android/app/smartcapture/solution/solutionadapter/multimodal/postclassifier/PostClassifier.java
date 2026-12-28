package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier;

import android.content.Context;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/postclassifier/PostClassifier;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface PostClassifier {
    /* JADX INFO: renamed from: a */
    boolean mo8234a(List list);

    /* JADX INFO: renamed from: b */
    boolean mo8235b(Context context, MultimodalEntity multimodalEntity, List list);

    /* JADX INFO: renamed from: c */
    MultimodalEntity mo8236c(Context context, MultimodalEntity multimodalEntity, List list);
}
