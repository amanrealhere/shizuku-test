package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SemSystemProperties;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionConstants;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\f¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/BoardingPassAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/WalletAction;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "isSupportOldBoardingPass", "()Z", "isSupportBoardingPass", "isSupportFormat", "isChineseModel", "", ScpmApiContract.Key.PACKAGE_NAME, "getReferrerId", "(Ljava/lang/String;)Ljava/lang/String;", "runAction", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "isSupportAction", "Z", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BoardingPassAction extends WalletAction {
    private static final Map<String, String> SERVICE_NAME_TO_REFERRER_ID = AbstractC7313b0.m15640g(new Pair("com.samsung.android.app.smartcapture", "smart_capture"), new Pair("com.samsung.android.app.smartcapture.aiselect", "ai_select"), new Pair("com.sec.android.gallery3d", SuggestionConst.CLIENT_GALLERY), new Pair("com.sec.android.app.camera", "camera"));
    private final Uri iconUri;
    private final boolean isSupportAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoardingPassAction(Context context, Uri imageUri, C13113q info) {
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.iconUri = getResourceUri(R$drawable.ic_travel_airplane, context);
        boolean z9 = (isSupportBoardingPass() || isSupportOldBoardingPass()) && isSupportFormat();
        if (!z9) {
            LibLogger.m5344i("BoardingPassAction", "Wallet doesn't support boarding pass.");
        }
        this.isSupportAction = z9;
    }

    private final String getReferrerId(String packageName) {
        Object next;
        String str;
        Iterator<T> it = SERVICE_NAME_TO_REFERRER_ID.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(packageName, ((Map.Entry) next).getKey()));
        Map.Entry entry = (Map.Entry) next;
        return (entry == null || (str = (String) entry.getValue()) == null) ? "" : str;
    }

    private final boolean isChineseModel() {
        return AbstractC6405j.m14274b(SemSystemProperties.getCountryIso(), "CN");
    }

    private final boolean isSupportBoardingPass() {
        return isSupportFeature("BOARDING_PASS");
    }

    private final boolean isSupportFormat() {
        if (!isChineseModel()) {
            return true;
        }
        JsonElement jsonElementM22587A = getInfo().m22587A("QrCodeType");
        return AbstractC7332o.m15710A(ActionConstants.INSTANCE.getSUPPORTED_BARCODE_FORMATS_IN_CN(), jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null);
    }

    private final boolean isSupportOldBoardingPass() {
        try {
            PackageManager packageManager = getContext().getPackageManager();
            return packageManager != null && packageManager.getComponentEnabledSetting(new ComponentName("com.samsung.android.spay", "com.samsung.android.spay.BoardingPassReceiver")) == 1;
        } catch (PackageManager.NameNotFoundException unused) {
            LibLogger.m5342e("BoardingPassAction", "Samsung Wallet is not installed");
            return false;
        } catch (Exception e2) {
            LibLogger.m5342e("BoardingPassAction", "Exception occurred while check wallet app : " + e2);
            return false;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public Uri getIconUri() {
        return this.iconUri;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    /* JADX INFO: renamed from: isSupportAction, reason: from getter */
    public boolean getIsSupportAction() {
        return this.isSupportAction;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public boolean runAction() {
        LibLogger.m5344i("BoardingPassAction", "runAction");
        if (getIsSupportAction()) {
            Bundle bundle = new Bundle();
            JsonElement jsonElementM22587A = getInfo().m22587A("QrCodeValue");
            String strMo3828t = jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null;
            JsonElement jsonElementM22587A2 = getInfo().m22587A("QrCodeType");
            String strMo3828t2 = jsonElementM22587A2 != null ? jsonElementM22587A2.mo3828t() : null;
            bundle.putString("extra_key_qr_data", strMo3828t);
            Integer num = ActionConstants.INSTANCE.getBARCODE_LOOKUP_TABLE().get(strMo3828t2);
            bundle.putInt("extra_key_qr_format", num != null ? num.intValue() : -1);
            String sourceName = getSourceName(getContext());
            String referrerId = getReferrerId(sourceName);
            if (isChineseModel()) {
                bundle.putString("extra_key_referrer", "DEEP_SKY");
            } else {
                bundle.putString("extra_key_referrer", referrerId);
            }
            bundle.putString("extra_key_add_from", sourceName);
            boolean z9 = strMo3828t == null || strMo3828t.length() == 0;
            StringBuilder sb2 = new StringBuilder("Send boarding pass intent : ");
            sb2.append(!z9);
            sb2.append(" ");
            sb2.append(sourceName);
            sb2.append(ArcCommonLog.TAG_COMMA);
            sb2.append(referrerId);
            LibLogger.m5344i("BoardingPassAction", sb2.toString());
            Intent intent = new Intent();
            intent.setData(Uri.parse("samsungpay://launch?action=usbpc_add"));
            intent.setFlags(268435456);
            intent.putExtras(bundle);
            getContext().startActivity(intent);
        }
        return true;
    }
}
