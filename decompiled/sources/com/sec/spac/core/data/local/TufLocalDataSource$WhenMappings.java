package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* synthetic */ class TufLocalDataSource$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[TufMetadataRole.values().length];
        try {
            iArr[TufMetadataRole.ROOT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TufMetadataRole.SNAPSHOT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TufMetadataRole.TARGETS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
