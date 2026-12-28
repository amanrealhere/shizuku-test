package com.samsung.android.spen;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/CoreCompatibilityPolicy;", "", "<init>", "()V", "evaluateClientVersion", "Lcom/samsung/android/spen/ClientCompatibilityDecision;", "clientVersionName", "", "minSupportedClientVersionName", "maxSupportedClientVersionName", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class CoreCompatibilityPolicy {
    public static final CoreCompatibilityPolicy INSTANCE = new CoreCompatibilityPolicy();

    private CoreCompatibilityPolicy() {
    }

    public final ClientCompatibilityDecision evaluateClientVersion(String clientVersionName, String minSupportedClientVersionName, String maxSupportedClientVersionName) {
        AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
        if (minSupportedClientVersionName == null) {
            return new ClientCompatibilityDecision.InvalidConfiguration("Missing minimum supported client API version");
        }
        if (maxSupportedClientVersionName == null) {
            return new ClientCompatibilityDecision.InvalidConfiguration("Missing maximum supported client API version");
        }
        NumericVersion.Companion companion = NumericVersion.INSTANCE;
        NumericVersion numericVersion = companion.parse(clientVersionName);
        if (numericVersion == null) {
            return new ClientCompatibilityDecision.InvalidConfiguration("Invalid client API version: ".concat(clientVersionName));
        }
        NumericVersion numericVersion2 = companion.parse(minSupportedClientVersionName);
        if (numericVersion2 == null) {
            return new ClientCompatibilityDecision.InvalidConfiguration("Invalid minimum supported client API version: ".concat(minSupportedClientVersionName));
        }
        NumericVersion numericVersion3 = companion.parse(maxSupportedClientVersionName);
        if (numericVersion3 == null) {
            return new ClientCompatibilityDecision.InvalidConfiguration("Invalid maximum supported client API version: ".concat(maxSupportedClientVersionName));
        }
        if (numericVersion2.compareTo(numericVersion3) > 0) {
            return new ClientCompatibilityDecision.InvalidConfiguration(AbstractC0073a.m162n("Minimum supported client API version ", minSupportedClientVersionName, " is greater than maximum ", maxSupportedClientVersionName));
        }
        if (numericVersion.compareTo(numericVersion2) < 0) {
            return new ClientCompatibilityDecision.ClientUpdateRequired(clientVersionName, minSupportedClientVersionName);
        }
        return numericVersion.compareTo(numericVersion3) > 0 ? new ClientCompatibilityDecision.CoreUpdateRequired(clientVersionName, maxSupportedClientVersionName) : ClientCompatibilityDecision.Compatible.INSTANCE;
    }
}
