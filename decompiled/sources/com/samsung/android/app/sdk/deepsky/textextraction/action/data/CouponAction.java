package com.samsung.android.app.sdk.deepsky.textextraction.action.data;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.LocaleList;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p233j4.C6078q0;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u001b\u0010#\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\f¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/CouponAction;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/WalletAction;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "info", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "initExpirationDate", "()J", "", "couponTypeString", "parseCouponType", "(Ljava/lang/String;)Ljava/lang/String;", "", "isSupportOldCoupon", "()Z", "isSupportCoupon", "runAction", "couponType", "Ljava/lang/String;", "iconUri", "Landroid/net/Uri;", "getIconUri", "()Landroid/net/Uri;", "isSupportAction", "Z", "brandName", "couponName", "expirationDate$delegate", "Lkotlin/Lazy;", "getExpirationDate", "expirationDate", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CouponAction extends WalletAction {
    private final String brandName;
    private final String couponName;
    private String couponType;

    /* JADX INFO: renamed from: expirationDate$delegate, reason: from kotlin metadata */
    private final Lazy expirationDate;
    private final Uri iconUri;
    private final boolean isSupportAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    public CouponAction(Context context, Uri imageUri, C13113q info) {
        String strMo3828t;
        super(context, imageUri, info);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(info, "info");
        this.couponType = "CODE_128";
        this.iconUri = getResourceUri(R$drawable.ic_coupon_ticket, context);
        boolean z9 = isSupportCoupon() || isSupportOldCoupon();
        if (!z9) {
            LibLogger.m5344i("CouponAction", "Wallet app doesn't support coupon");
        }
        this.isSupportAction = z9;
        JsonElement jsonElementM22587A = info.m22587A("Brand");
        String str = null;
        if (jsonElementM22587A != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
            strMo3828t = strMo3828t.equals("N/A") ? null : strMo3828t;
            strMo3828t = strMo3828t == null ? "" : strMo3828t;
        }
        this.brandName = strMo3828t;
        JsonElement jsonElementM22587A2 = info.m22587A("CouponName");
        String strMo3828t2 = jsonElementM22587A2 != null ? jsonElementM22587A2.mo3828t() : null;
        if (!AbstractC6405j.m14274b(strMo3828t2, "N/A") && strMo3828t2 != null) {
            str = strMo3828t2;
        }
        this.couponName = str != null ? str : "";
        this.expirationDate = AbstractC11248pe.m20529b(new C6078q0(16, this));
    }

    private final long getExpirationDate() {
        return ((Number) this.expirationDate.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long initExpirationDate() {
        Date date;
        Instant instant;
        Configuration configuration;
        LocaleList locales;
        JsonElement jsonElementM22587A = getInfo().m22587A("ValidYear");
        String strMo3828t = jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null;
        JsonElement jsonElementM22587A2 = getInfo().m22587A("ValidMonth");
        String strMo3828t2 = jsonElementM22587A2 != null ? jsonElementM22587A2.mo3828t() : null;
        JsonElement jsonElementM22587A3 = getInfo().m22587A("ValidDay");
        String strMo3828t3 = jsonElementM22587A3 != null ? jsonElementM22587A3.mo3828t() : null;
        String str = strMo3828t2 + "/" + strMo3828t3 + "/" + strMo3828t;
        Resources resources = getContext().getResources();
        Locale locale = (resources == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null) ? null : locales.get(0);
        if (AbstractC7329l.m15683Q(new String[]{strMo3828t, strMo3828t2, strMo3828t3}).contains("N/A") || AbstractC7329l.m15683Q(new String[]{strMo3828t, strMo3828t2, strMo3828t3}).contains(null) || (date = new SimpleDateFormat("MM/dd/yyyy", locale).parse(str)) == null || (instant = date.toInstant()) == null) {
            return -1L;
        }
        return instant.toEpochMilli();
    }

    private final boolean isSupportCoupon() {
        return isSupportFeature("COUPONS");
    }

    private final boolean isSupportOldCoupon() {
        ApplicationInfo applicationInfo = null;
        try {
            PackageManager packageManager = getContext().getPackageManager();
            if (packageManager != null) {
                applicationInfo = packageManager.getApplicationInfo("com.samsung.android.spay", 128);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            LibLogger.m5344i("CouponAction", "Can't find wallet app : " + e2);
        } catch (IllegalArgumentException e11) {
            LibLogger.m5344i("CouponAction", "Can't find wallet app : " + e11);
        } catch (Exception e12) {
            LibLogger.m5344i("CouponAction", "Exception during check old wallet app : " + e12);
        }
        if (applicationInfo != null) {
            return applicationInfo.metaData.getBoolean("com.samsung.android.spay.vas.coupons.support.addFromExternalApp", false);
        }
        return false;
    }

    private final String parseCouponType(String couponTypeString) {
        return AbstractC12165o.m21672s(couponTypeString, "Barcode_", false) ? AbstractC12172v.m21691l(couponTypeString, "Barcode_", "", false) : couponTypeString;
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

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action
    public boolean runAction() {
        String strMo3828t;
        JsonElement jsonElementM22587A;
        LibLogger.m5344i("CouponAction", "runAction");
        if (getIsSupportAction()) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_key_coupon_name", this.couponName);
            bundle.putParcelable("extra_key_original_image_uri", getImageUri());
            if (getExpirationDate() != -1) {
                bundle.putLong("extra_key_expiration_date", getExpirationDate());
            }
            bundle.putString("extra_key_brand_name", this.brandName);
            C13113q info = getInfo();
            JsonElement jsonElementM22587A2 = info.m22587A("HowToUse");
            if (jsonElementM22587A2 == null || (strMo3828t = jsonElementM22587A2.mo3828t()) == null) {
                strMo3828t = "";
            } else {
                if (strMo3828t.length() <= 0 || strMo3828t.equals("N/A")) {
                    strMo3828t = null;
                }
                if (strMo3828t == null) {
                    strMo3828t = "";
                }
            }
            bundle.putString("extra_key_memo", strMo3828t);
            JsonElement jsonElementM22587A3 = info.m22587A("CouponType");
            if (jsonElementM22587A3 != null) {
                String strMo3828t2 = jsonElementM22587A3.mo3828t();
                AbstractC6405j.m14277e(strMo3828t2, "getAsString(...)");
                this.couponType = parseCouponType(strMo3828t2);
            }
            if (this.couponType.length() > 0 && (jsonElementM22587A = info.m22587A("CouponCodeValue")) != null) {
                bundle.putString("extra_key_barcode_serial_number", jsonElementM22587A.mo3828t());
            }
            if (this.couponType.length() > 0) {
                bundle.putString("extra_key_barcode_format", this.couponType);
            }
            getContext().grantUriPermission("com.samsung.android.spay", getImageUri(), 1);
            bundle.putBoolean("extra_key_need_coupon_image_extraction", true);
            String sourceName = getSourceName(getContext());
            bundle.putString("extra_key_add_from", sourceName);
            boolean z9 = this.couponName.length() > 0;
            LibLogger.m5344i("CouponAction", "Send coupon intent : " + z9 + ArcCommonLog.TAG_COMMA + getImageUri() + ArcCommonLog.TAG_COMMA + sourceName);
            Intent intent = new Intent();
            intent.setFlags(268468224);
            intent.setData(Uri.parse("samsungpay://launch?action=coupons_add"));
            intent.putExtras(bundle);
            getContext().startActivity(intent);
        }
        return true;
    }
}
