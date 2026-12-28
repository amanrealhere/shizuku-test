package com.sec.spac.core.domain.model.tuf;

import androidx.fragment.app.C0436e0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;
import p566xx.AbstractC12172v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataRole;", "", "Companion", "ROOT", "TIMESTAMP", "SNAPSHOT", "TARGETS", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class TufMetadataRole {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TufMetadataRole[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final TufMetadataRole ROOT;
    public static final TufMetadataRole SNAPSHOT;
    public static final TufMetadataRole TARGETS;
    public static final TufMetadataRole TIMESTAMP;
    public static final String TIMESTAMP_FILE = "timestamp.json";

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataRole$Companion;", "", "", "TIMESTAMP_FILE", "Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static TufMetadataRole m10360a(String fileName) {
            AbstractC6405j.m14278f(fileName, "fileName");
            if (fileName.equalsIgnoreCase(TufMetadataRole.TIMESTAMP_FILE)) {
                return TufMetadataRole.TIMESTAMP;
            }
            if (AbstractC12172v.m21686g(fileName, ".root.json", true)) {
                return TufMetadataRole.ROOT;
            }
            if (AbstractC12172v.m21686g(fileName, ".snapshot.json", true)) {
                return TufMetadataRole.SNAPSHOT;
            }
            if (AbstractC12172v.m21686g(fileName, ".targets.json", true)) {
                return TufMetadataRole.TARGETS;
            }
            return null;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TufMetadataRole.values().length];
            try {
                iArr[TufMetadataRole.ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TufMetadataRole.TIMESTAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TufMetadataRole.SNAPSHOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TufMetadataRole.TARGETS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        TufMetadataRole tufMetadataRole = new TufMetadataRole("ROOT", 0);
        ROOT = tufMetadataRole;
        TufMetadataRole tufMetadataRole2 = new TufMetadataRole("TIMESTAMP", 1);
        TIMESTAMP = tufMetadataRole2;
        TufMetadataRole tufMetadataRole3 = new TufMetadataRole("SNAPSHOT", 2);
        SNAPSHOT = tufMetadataRole3;
        TufMetadataRole tufMetadataRole4 = new TufMetadataRole("TARGETS", 3);
        TARGETS = tufMetadataRole4;
        TufMetadataRole[] tufMetadataRoleArr = {tufMetadataRole, tufMetadataRole2, tufMetadataRole3, tufMetadataRole4};
        $VALUES = tufMetadataRoleArr;
        $ENTRIES = AbstractC11664aa.m20951a(tufMetadataRoleArr);
        INSTANCE = new Companion();
    }

    public static TufMetadataRole valueOf(String str) {
        return (TufMetadataRole) Enum.valueOf(TufMetadataRole.class, str);
    }

    public static TufMetadataRole[] values() {
        return (TufMetadataRole[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m10359a(Integer num) {
        int i11 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i11 == 1) {
            if (num.intValue() <= 0) {
                throw new IllegalArgumentException("Root version is required");
            }
            return num + ".root.json";
        }
        if (i11 == 2) {
            return TIMESTAMP_FILE;
        }
        if (i11 == 3) {
            if (num.intValue() <= 0) {
                throw new IllegalArgumentException("Snapshot version is required");
            }
            return num + ".snapshot.json";
        }
        if (i11 != 4) {
            throw new C0436e0(7);
        }
        if (num.intValue() <= 0) {
            throw new IllegalArgumentException("Targets version is required");
        }
        return num + ".targets.json";
    }
}
