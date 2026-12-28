package com.samsung.android.spen;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/SpenCompatibilityException;", "Lcom/samsung/android/sdk/SsdkUnsupportedException;", "reason", "Lcom/samsung/android/spen/SpenCompatibilityException$Reason;", "updateUri", "Landroid/net/Uri;", Contract.MESSAGE, "", "<init>", "(Lcom/samsung/android/spen/SpenCompatibilityException$Reason;Landroid/net/Uri;Ljava/lang/String;)V", "getReason", "()Lcom/samsung/android/spen/SpenCompatibilityException$Reason;", "getUpdateUri", "()Landroid/net/Uri;", "value", "", "isResolutionLaunched", "()Z", "hasResolution", "getHasResolution", "resolve", "context", "Landroid/content/Context;", "Reason", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenCompatibilityException extends com.samsung.android.sdk.SsdkUnsupportedException {
    private boolean isResolutionLaunched;
    private final Reason reason;
    private final Uri updateUri;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/spen/SpenCompatibilityException$Reason;", "", "defaultMessage", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDefaultMessage$SPenApi_release", "()Ljava/lang/String;", "CORE_NOT_INSTALLED", "CORE_UPDATE_REQUIRED", "VERSION_NOT_SUPPORTED", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum Reason {
        CORE_NOT_INSTALLED("SPen Core must be installed."),
        CORE_UPDATE_REQUIRED("SPen Core must be updated."),
        VERSION_NOT_SUPPORTED("This SPen API version is not supported.");

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
        private final String defaultMessage;

        Reason(String str) {
            this.defaultMessage = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getDefaultMessage$SPenApi_release, reason: from getter */
        public final String getDefaultMessage() {
            return this.defaultMessage;
        }
    }

    public /* synthetic */ SpenCompatibilityException(Reason reason, Uri uri, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(reason, (i11 & 2) != 0 ? null : uri, (i11 & 4) != 0 ? null : str);
    }

    public final boolean getHasResolution() {
        return this.reason == Reason.CORE_UPDATE_REQUIRED && this.updateUri != null;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final Uri getUpdateUri() {
        return this.updateUri;
    }

    /* JADX INFO: renamed from: isResolutionLaunched, reason: from getter */
    public final boolean getIsResolutionLaunched() {
        return this.isResolutionLaunched;
    }

    public final boolean resolve(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Uri uri = this.updateUri;
        if (getHasResolution() && uri != null) {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.setPackage("com.sec.android.app.samsungapps");
            intent.addFlags(268435456);
            try {
                context.startActivity(intent);
                this.isResolutionLaunched = true;
                return true;
            } catch (ActivityNotFoundException e2) {
                Log.e("SpenCompatibilityException", "Galaxy Store is not available.", e2);
            } catch (SecurityException e11) {
                Log.e("SpenCompatibilityException", "Galaxy Store launch is not allowed.", e11);
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenCompatibilityException(Reason reason, Uri uri, String str) {
        super(str == null ? reason.getDefaultMessage() : str, 2);
        AbstractC6405j.m14278f(reason, "reason");
        this.reason = reason;
        this.updateUri = uri;
    }
}
