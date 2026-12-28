package com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types;

import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/Prioritized;", "", "id", "title", "Landroid/net/Uri;", "icon", "", "priority", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "Lkotlin/Function0;", "", CommandContract.KEY_ACTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;ILjava/util/List;Lkotlin/jvm/functions/Function0;)V", "click", "()V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "Landroid/net/Uri;", "getIcon", "()Landroid/net/Uri;", "I", "getPriority", "()I", "Ljava/util/List;", "getTableList", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewTableCapsule extends Capsule implements Prioritized {
    private final Function0 action;
    private final Uri icon;
    private final String id;
    private final int priority;
    private final List<OcrData.TableInfo> tableList;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTableCapsule(String id2, String title, Uri icon, int i11, List<OcrData.TableInfo> tableList, Function0 action) {
        super(id2, title, CapsuleActionType.VIEW_TABLE, icon, null);
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(tableList, "tableList");
        AbstractC6405j.m14278f(action, "action");
        this.id = id2;
        this.title = title;
        this.icon = icon;
        this.priority = i11;
        this.tableList = tableList;
        this.action = action;
    }

    public final void click() {
        this.action.invoke();
    }

    public Uri getIcon() {
        return this.icon;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public String getId() {
        return this.id;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized
    public int getPriority() {
        return this.priority;
    }

    public String getTitle() {
        return this.title;
    }
}
