package com.samsung.android.app.smartcapture.solution.provisioning.resource;

import com.samsung.android.app.smartcapture.solution.provisioning.resource.data.ResourceItem;
import com.samsung.android.settings.external.BuildConfig;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7313b0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/resourceInfo;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class resourceInfo {

    /* JADX INFO: renamed from: a */
    public static final resourceInfo f16931a = new resourceInfo();

    /* JADX INFO: renamed from: b */
    public static final ResourceItem f16932b = new ResourceItem("sfm-en-c347", "key_sfm_resource_etag/en", "scsp/sfm", "0.0", "key_last_sfm_ver");

    /* JADX INFO: renamed from: c */
    public static final Object f16933c = AbstractC7313b0.m15640g(new Pair("vision", new ResourceItem("multimodalembedding-vision-fd7d", "key_tinyClip_vision_resource_etag", "scsp/tinyClip", BuildConfig.VERSION_NAME, "key_last_tinyClipg_vision_ver")), new Pair("text", new ResourceItem("multimodalembedding-text-fd7d", "key_tinyClip_text_resource_etag", "scsp/tinyClip", "0.0", "key_last_tinyClip_text_ver")));

    /* JADX INFO: renamed from: d */
    public static final ResourceItem f16934d = new ResourceItem("screen-fast-classification-0e3d", "key_screenFastClassification_resource_etag", "scsp/screenFastClassification", "0.0", "key_last_screenFastClassification_ver");

    private resourceInfo() {
    }
}
