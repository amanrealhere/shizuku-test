package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/FoodAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "runAction", "()Z", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "", "title", "Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC6854c
public final class FoodAction extends Action {
    private final Uri iconUri;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodAction(Context context, Uri imageUri, C13113q info) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.iconUri = getResourceUri(R$drawable.ic_fast_food_burger, context);
        String string = context.getString(R$string.add_to_youtube);
        AbstractC6405j.m14277e(string, "getString(...)");
        this.title = string;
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
    public boolean runAction() {
        String strMo3828t;
        LibLogger.m5344i("FoodAction", "runAction");
        JsonElement jsonElementM22587A = getInfo().m22587A("Name");
        if (jsonElementM22587A == null || (strMo3828t = jsonElementM22587A.mo3828t()) == null) {
            strMo3828t = "음식 정보";
        }
        getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/results?search_query=".concat(strMo3828t))));
        return true;
    }
}
