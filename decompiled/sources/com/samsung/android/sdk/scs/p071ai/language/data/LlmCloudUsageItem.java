package com.samsung.android.sdk.scs.p071ai.language.data;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/language/data/LlmCloudUsageItem;", "", ScpmApiContract.Key.PACKAGE_NAME, "", "domain", "usedUsage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getPackageName", "()Ljava/lang/String;", "getDomain", "getUsedUsage", "()J", "toString", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LlmCloudUsageItem {
    private final String domain;
    private final String packageName;
    private final long usedUsage;

    public LlmCloudUsageItem(String packageName, String domain, long j11) {
        AbstractC6405j.m14278f(packageName, "packageName");
        AbstractC6405j.m14278f(domain, "domain");
        this.packageName = packageName;
        this.domain = domain;
        this.usedUsage = j11;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getUsedUsage() {
        return this.usedUsage;
    }

    public String toString() {
        return AbstractC0073a.m157i(this.usedUsage, "\n\n", AbstractC8471a.m17555p("packageName : ", this.packageName, " \ndomain : ", this.domain, "\nusedUsage : "));
    }
}
