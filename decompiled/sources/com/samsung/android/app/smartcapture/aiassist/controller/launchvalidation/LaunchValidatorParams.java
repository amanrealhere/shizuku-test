package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation;

import kotlin.Metadata;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/LaunchValidatorParams;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class LaunchValidatorParams {

    /* JADX INFO: renamed from: a */
    public final boolean f11401a;

    /* JADX INFO: renamed from: b */
    public final String f11402b;

    /* JADX INFO: renamed from: c */
    public final int f11403c;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/LaunchValidatorParams$Companion;", "", "<init>", "()V", "VALIDATION_REASON_BLOCKED_BY_NOT_INTENDED_OPERATION", "", "VALIDATION_REASON_BLOCKED_OTHER_REASONS", "VALIDATION_REASON_BLOCKED_BY_LOCKSCREEN", "VALIDATION_REASON_BLOCKED_BY_EDM", "VALIDATION_REASON_BLOCKED_BY_MDM", "VALIDATION_REASON_BLOCKED_BY_INCOMING_CALL", "VALIDATION_REASON_BLOCKED_BY_FLIPPING_FRONT_SCREEN", "VALIDATION_REASON_BLOCKED_BY_ACCOUNT", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public LaunchValidatorParams(int i11, int i12, String str, boolean z9) {
        str = (i12 & 2) != 0 ? "" : str;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        this.f11401a = z9;
        this.f11402b = str;
        this.f11403c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchValidatorParams)) {
            return false;
        }
        LaunchValidatorParams launchValidatorParams = (LaunchValidatorParams) obj;
        return this.f11401a == launchValidatorParams.f11401a && this.f11402b.equals(launchValidatorParams.f11402b) && this.f11403c == launchValidatorParams.f11403c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11403c) + AbstractC0073a.m151c(AbstractC6317a.m14159c(Boolean.hashCode(this.f11401a) * 31, 31, this.f11402b), 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LaunchValidatorParams(needToShowToast=");
        sb2.append(this.f11401a);
        sb2.append(", message=");
        sb2.append(this.f11402b);
        sb2.append(", needsToFinishAffinity=false, reason=");
        return AbstractC6317a.m14169m(sb2, this.f11403c, ")");
    }
}
