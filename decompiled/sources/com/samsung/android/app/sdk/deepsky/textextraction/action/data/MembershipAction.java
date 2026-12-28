package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/MembershipAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/WalletAction;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "isSupportMembership", "()Z", "runAction", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "isSupportAction", "Z", "", "membershipName", "Ljava/lang/String;", "qrData", "qrFormat", "Landroid/graphics/Rect;", "barcodeRect", "Landroid/graphics/Rect;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class MembershipAction extends WalletAction {
    private final Rect barcodeRect;
    private final Uri iconUri;
    private final boolean isSupportAction;
    private final String membershipName;
    private final String qrData;
    private final String qrFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    public MembershipAction(Context context, Uri imageUri, C13113q info) {
        String strMo3828t;
        String strMo3828t2;
        Rect rectUnflattenFromString;
        String strMo3828t3;
        String strMo3828t4;
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.iconUri = getResourceUri(R$drawable.ic_membership_rectangle_barcode, context);
        boolean zIsSupportMembership = isSupportMembership();
        if (!zIsSupportMembership) {
            LibLogger.m5344i("MembershipAction", "Wallet doesn't support Membership.");
        }
        this.isSupportAction = zIsSupportMembership;
        JsonElement jsonElementM22587A = info.m22587A("membershipName");
        if (jsonElementM22587A != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
            strMo3828t = strMo3828t.equals("N/A") ? null : strMo3828t;
            strMo3828t = strMo3828t == null ? "Membership Card" : strMo3828t;
        }
        this.membershipName = strMo3828t;
        JsonElement jsonElementM22587A2 = info.m22587A("QrCodeValue");
        String str = "";
        this.qrData = (jsonElementM22587A2 == null || (strMo3828t4 = jsonElementM22587A2.mo3828t()) == null) ? "" : strMo3828t4;
        JsonElement jsonElementM22587A3 = info.m22587A("QrCodeType");
        if (jsonElementM22587A3 != null && (strMo3828t3 = jsonElementM22587A3.mo3828t()) != null) {
            str = strMo3828t3;
        }
        this.qrFormat = str;
        JsonElement jsonElementM22587A4 = info.m22587A("RECT");
        this.barcodeRect = (jsonElementM22587A4 == null || (strMo3828t2 = jsonElementM22587A4.mo3828t()) == null || (rectUnflattenFromString = Rect.unflattenFromString(strMo3828t2)) == null) ? new Rect() : rectUnflattenFromString;
    }

    private final boolean isSupportMembership() {
        return isSupportFeature("MEMBERSHIP");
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
        LibLogger.m5344i("MembershipAction", "runAction");
        if (getIsSupportAction()) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_key_name", this.membershipName);
            bundle.putParcelable("extra_key_original_image_uri", getImageUri());
            getContext().grantUriPermission("com.samsung.android.spay", getImageUri(), 1);
            bundle.putString("extra_key_crop_image_uri", "membershipImg");
            bundle.putBoolean("extra_key_need_crop_image_extraction", false);
            bundle.putString("extra_key_barcode_serial_number", this.qrData);
            bundle.putString("extra_key_barcode_format", this.qrFormat);
            String sourceName = getSourceName(getContext());
            bundle.putString("extra_key_add_from", sourceName);
            String str = this.membershipName;
            Uri imageUri = getImageUri();
            String str2 = this.qrData;
            String str3 = this.qrFormat;
            StringBuilder sb2 = new StringBuilder("Insert membershipName : ");
            sb2.append(str);
            sb2.append(", URi: ");
            sb2.append(imageUri);
            sb2.append(", IS_MEMBERSHIP_IMG: false, qrData: ");
            AbstractC0073a.m146B(sb2, str2, ", qrFormat: ", str3, ", source: ");
            sb2.append(sourceName);
            LibLogger.m5344i("MembershipAction", sb2.toString());
            Intent intent = new Intent();
            intent.setData(Uri.parse("samsungpay://launch?action=membership_add"));
            intent.setFlags(268435456);
            intent.putExtras(bundle);
            getContext().startActivity(intent);
        }
        return true;
    }
}
