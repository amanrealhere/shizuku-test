package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/CredentialRefreshResult;", "", "REFRESHED", "SKIPPED_NOT_DUE", "SKIPPED_BOUND_BY_LTT", "SKIPPED_IN_PROGRESS", "FAILED", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class CredentialRefreshResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CredentialRefreshResult[] $VALUES;
    public static final CredentialRefreshResult FAILED;
    public static final CredentialRefreshResult REFRESHED;
    public static final CredentialRefreshResult SKIPPED_BOUND_BY_LTT;
    public static final CredentialRefreshResult SKIPPED_IN_PROGRESS;
    public static final CredentialRefreshResult SKIPPED_NOT_DUE;

    static {
        CredentialRefreshResult credentialRefreshResult = new CredentialRefreshResult("REFRESHED", 0);
        REFRESHED = credentialRefreshResult;
        CredentialRefreshResult credentialRefreshResult2 = new CredentialRefreshResult("SKIPPED_NOT_DUE", 1);
        SKIPPED_NOT_DUE = credentialRefreshResult2;
        CredentialRefreshResult credentialRefreshResult3 = new CredentialRefreshResult("SKIPPED_BOUND_BY_LTT", 2);
        SKIPPED_BOUND_BY_LTT = credentialRefreshResult3;
        CredentialRefreshResult credentialRefreshResult4 = new CredentialRefreshResult("SKIPPED_IN_PROGRESS", 3);
        SKIPPED_IN_PROGRESS = credentialRefreshResult4;
        CredentialRefreshResult credentialRefreshResult5 = new CredentialRefreshResult("FAILED", 4);
        FAILED = credentialRefreshResult5;
        CredentialRefreshResult[] credentialRefreshResultArr = {credentialRefreshResult, credentialRefreshResult2, credentialRefreshResult3, credentialRefreshResult4, credentialRefreshResult5};
        $VALUES = credentialRefreshResultArr;
        $ENTRIES = AbstractC11664aa.m20951a(credentialRefreshResultArr);
    }

    public static CredentialRefreshResult valueOf(String str) {
        return (CredentialRefreshResult) Enum.valueOf(CredentialRefreshResult.class, str);
    }

    public static CredentialRefreshResult[] values() {
        return (CredentialRefreshResult[]) $VALUES.clone();
    }
}
