package p100dr;

import com.sec.spac.core.domain.model.CredentialRefreshResult;

/* JADX INFO: renamed from: dr.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC4019g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f20828a;

    static {
        int[] iArr = new int[CredentialRefreshResult.values().length];
        try {
            iArr[CredentialRefreshResult.REFRESHED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CredentialRefreshResult.SKIPPED_NOT_DUE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CredentialRefreshResult.SKIPPED_BOUND_BY_LTT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CredentialRefreshResult.SKIPPED_IN_PROGRESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CredentialRefreshResult.FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f20828a = iArr;
    }
}
