package com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/control/ResourceDownloadState;", "", "MODIFIED", "NOT_MODIFIED", "NO_STATE", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ResourceDownloadState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResourceDownloadState[] $VALUES;
    public static final ResourceDownloadState MODIFIED;
    public static final ResourceDownloadState NOT_MODIFIED;
    public static final ResourceDownloadState NO_STATE;

    static {
        ResourceDownloadState resourceDownloadState = new ResourceDownloadState("MODIFIED", 0);
        MODIFIED = resourceDownloadState;
        ResourceDownloadState resourceDownloadState2 = new ResourceDownloadState("NOT_MODIFIED", 1);
        NOT_MODIFIED = resourceDownloadState2;
        ResourceDownloadState resourceDownloadState3 = new ResourceDownloadState("NO_STATE", 2);
        NO_STATE = resourceDownloadState3;
        ResourceDownloadState[] resourceDownloadStateArr = {resourceDownloadState, resourceDownloadState2, resourceDownloadState3};
        $VALUES = resourceDownloadStateArr;
        $ENTRIES = AbstractC11664aa.m20951a(resourceDownloadStateArr);
    }

    public static ResourceDownloadState valueOf(String str) {
        return (ResourceDownloadState) Enum.valueOf(ResourceDownloadState.class, str);
    }

    public static ResourceDownloadState[] values() {
        return (ResourceDownloadState[]) $VALUES.clone();
    }
}
