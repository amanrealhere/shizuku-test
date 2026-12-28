package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PackageHelper;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/ShoppingAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "runAction", "()Z", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "", "title", "Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "targetPackage", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC6854c
public final class ShoppingAction extends Action {
    private final Uri iconUri;
    private final String targetPackage;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingAction(Context context, Uri imageUri, C13113q info) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.iconUri = getResourceUri(R$drawable.ic_shopping_cart, context);
        String string = context.getString(R$string.entity_capsule_title_add_reminder);
        AbstractC6405j.m14277e(string, "getString(...)");
        this.title = string;
        this.targetPackage = PackageHelper.INSTANCE.isPackageExists(context, "com.samsung.android.app.reminder") ? "com.samsung.android.app.reminder" : "";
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
        String strMo3828t2;
        String strMo3828t3;
        String strMo3828t4;
        LibLogger.m5344i("ShoppingAction", "runAction");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        C13113q info = getInfo();
        JsonElement jsonElementM22587A = info.m22587A("BrandName");
        if (jsonElementM22587A != null && (strMo3828t4 = jsonElementM22587A.mo3828t()) != null && strMo3828t4.length() > 0 && !strMo3828t4.equals("N/A")) {
            sb2.append(strMo3828t4);
        }
        JsonElement jsonElementM22587A2 = info.m22587A("ProductName");
        if (jsonElementM22587A2 != null && (strMo3828t3 = jsonElementM22587A2.mo3828t()) != null) {
            if (sb2.length() > 0) {
                sb2.append(" ");
            }
            if (strMo3828t3.length() > 0 && !strMo3828t3.equals("N/A")) {
                sb2.append(strMo3828t3);
            }
        }
        JsonElement jsonElementM22587A3 = info.m22587A("OfferingPrice");
        if (jsonElementM22587A3 != null && (strMo3828t2 = jsonElementM22587A3.mo3828t()) != null && strMo3828t2.length() > 0 && !strMo3828t2.equals("N/A")) {
            sb3.append("Price: ");
            sb3.append(strMo3828t2);
        }
        JsonElement jsonElementM22587A4 = info.m22587A("WhereToBuyIt");
        if (jsonElementM22587A4 != null && (strMo3828t = jsonElementM22587A4.mo3828t()) != null) {
            if (sb3.length() > 0) {
                sb3.append("\n");
            }
            if (strMo3828t.length() > 0 && !strMo3828t.equals("N/A")) {
                sb3.append("Where to buy: ");
                sb3.append(strMo3828t);
            }
        }
        if (sb3.length() > 0) {
            sb3.append("\n\n");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setFlags(268435456);
        if (sb2.length() > 0) {
            intent.putExtra("android.intent.extra.SUBJECT", sb2.toString());
            intent.putExtra("android.intent.extra.TEXT", sb3.toString());
        } else {
            intent.putExtra("android.intent.extra.TEXT", sb3.toString());
        }
        intent.putExtra("android.intent.extra.STREAM", getImageUri());
        intent.setPackage(this.targetPackage);
        getContext().startActivity(intent);
        return true;
    }
}
