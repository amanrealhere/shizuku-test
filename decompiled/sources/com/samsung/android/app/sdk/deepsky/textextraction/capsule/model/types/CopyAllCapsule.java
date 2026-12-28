package com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types;

import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/CopyAllCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/SimpleCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/Prioritized;", "id", "", "title", "actionType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "icon", "Landroid/net/Uri;", "listener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "priority", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Landroid/net/Uri;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "getActionType", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "getIcon", "()Landroid/net/Uri;", "getListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "getPriority", "()I", "getText", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CopyAllCapsule extends SimpleCapsule implements Prioritized {
    private final CapsuleActionType actionType;
    private final Uri icon;
    private final String id;
    private final UnifiedCapsuleListener listener;
    private final int priority;
    private final String text;
    private final String title;

    public /* synthetic */ CopyAllCapsule(String str, String str2, CapsuleActionType capsuleActionType, Uri uri, UnifiedCapsuleListener unifiedCapsuleListener, int i11, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "COPY_ALL" : str, str2, capsuleActionType, uri, unifiedCapsuleListener, (i12 & 32) != 0 ? 2 : i11, str3);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule, com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public CapsuleActionType getActionType() {
        return this.actionType;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule
    public Uri getIcon() {
        return this.icon;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public String getId() {
        return this.id;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule
    public UnifiedCapsuleListener getListener() {
        return this.listener;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized
    public int getPriority() {
        return this.priority;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule
    public String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyAllCapsule(String id2, String title, CapsuleActionType actionType, Uri icon, UnifiedCapsuleListener listener, int i11, String text) {
        super(id2, title, actionType, icon, listener);
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(actionType, "actionType");
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(text, "text");
        this.id = id2;
        this.title = title;
        this.actionType = actionType;
        this.icon = icon;
        this.listener = listener;
        this.priority = i11;
        this.text = text;
    }
}
