package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.net.Uri;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/UnclassifiedAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "", "reason", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;Ljava/lang/String;)V", "", "runAction", "()Z", "Ljava/lang/String;", "getReason", "()Ljava/lang/String;", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "title", DynamicActionBarProvider.METHOD_GET_DATA, "isSupportAction", "Z", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UnclassifiedAction extends Action {
    private final Uri iconUri;
    private final boolean isSupportAction;
    private final String reason;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnclassifiedAction(Context context, Uri imageUri, C13113q info, String reason) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        AbstractC6405j.m14278f(reason, "reason");
        this.reason = reason;
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        this.iconUri = EMPTY;
        this.title = "";
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public Uri getIconUri() {
        return this.iconUri;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public String getTitle() {
        return this.title;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    /* JADX INFO: renamed from: isSupportAction, reason: from getter */
    public boolean getIsSupportAction() {
        return this.isSupportAction;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public boolean runAction() {
        throw new UnsupportedOperationException("Not supported");
    }
}
