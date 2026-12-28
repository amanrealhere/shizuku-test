package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p233j4.C6078q0;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b \u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/WalletAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "initTitle", "()Ljava/lang/String;", ExtensionConst.KEY_PARAM_FEATURE, "", "isSupportFeature", "(Ljava/lang/String;)Z", "getSourceName", "(Landroid/content/Context;)Ljava/lang/String;", "title$delegate", "Lkotlin/Lazy;", DynamicActionBarProvider.METHOD_GET_DATA, "title", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class WalletAction extends Action {

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final Lazy title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletAction(Context context, Uri imageUri, C13113q info) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.title = AbstractC11248pe.m20529b(new C6078q0(17, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String initTitle() {
        String string;
        String str = "Wallet";
        try {
            ContentResolver contentResolver = getContext().getContentResolver();
            Bundle bundleCall = contentResolver != null ? contentResolver.call(Uri.parse("content://com.samsung.android.spay.common.share/global"), "GET_global", "wallet_app_label_info", (Bundle) null) : null;
            if (bundleCall != null && (string = bundleCall.getString("app_label", "")) != null) {
                str = string;
            }
        } catch (Exception e2) {
            LibLogger.m5342e("WalletAction", "Exception occurred while get app name from wallet : " + e2);
        }
        String string2 = getContext().getString(R$string.add_to);
        AbstractC6405j.m14277e(string2, "getString(...)");
        return String.format(string2, Arrays.copyOf(new Object[]{str}, 1));
    }

    public final String getSourceName(Context context) {
        AbstractC6405j.m14278f(context, "context");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            String localClassName = activity.getLocalClassName();
            AbstractC6405j.m14277e(localClassName, "getLocalClassName(...)");
            if (AbstractC12165o.m21672s(localClassName, "AiAssistSmartSelectActivity", false)) {
                return AbstractC10177l0.m19441g(activity.getPackageName(), ".aiselect");
            }
        }
        String packageName = context.getPackageName();
        AbstractC6405j.m14275c(packageName);
        return packageName;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public String getTitle() {
        return (String) this.title.getValue();
    }

    public final boolean isSupportFeature(String feature) {
        Bundle bundle;
        AbstractC6405j.m14278f(feature, "feature");
        try {
            ContentResolver contentResolver = getContext().getContentResolver();
            if (contentResolver == null || (bundle = contentResolver.call(Uri.parse("content://com.samsung.android.spay.common.share/global"), "GET_global", "support_add_item_from_external_app", (Bundle) null)) == null) {
                bundle = new Bundle();
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("get_supported_feature_list");
            if (stringArrayList != null && !stringArrayList.isEmpty()) {
                LibLogger.m5344i("WalletAction", stringArrayList.contains(feature) ? "Wallet supports ".concat(feature) : "Wallet does not support ".concat(feature));
                return stringArrayList.contains(feature);
            }
            LibLogger.m5344i("WalletAction", "Wallet is not supported version");
            return false;
        } catch (Exception e2) {
            LibLogger.m5344i("WalletAction", "Exception during check wallet app : " + e2);
            return false;
        }
    }
}
