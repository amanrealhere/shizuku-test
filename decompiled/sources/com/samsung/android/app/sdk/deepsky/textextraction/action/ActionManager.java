package com.samsung.android.app.sdk.deepsky.textextraction.action;

import android.content.Context;
import android.net.Uri;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.Action;
import com.samsung.android.app.sdk.deepsky.textextraction.action.data.WalletAction;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.util.CapsuleUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityIconStyle;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionManager;", "", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Lzc/q;)V", "", "extractClassification", "(Lzc/q;)Ljava/lang/String;", "getClassification", "()Ljava/lang/String;", "", "isSupportAction", "()Z", DynamicActionBarProvider.METHOD_GET_DATA, "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;", "iconStyle", "getIconUri", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;)Landroid/net/Uri;", "", "runAction", "()V", "mContext", "Landroid/content/Context;", "classification", "Ljava/lang/String;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "targetAction", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/data/Action;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ActionManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String classification;
    private final Context mContext;
    private final Action targetAction;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionManager$Companion;", "", "<init>", "()V", "TAG", "", "JSON_KEY_CLASSIFICATION", "isValidClassification", "", "classification", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isValidClassification(String classification) {
            AbstractC6405j.m14278f(classification, "classification");
            return AbstractC7329l.m15689f(classification, ActionConstants.INSTANCE.getACTION_CATEGORY_LIST());
        }

        private Companion() {
        }
    }

    public ActionManager(Context context, Uri imageUri, C13113q data) {
        C13113q c13113q;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(data, "data");
        this.mContext = context;
        String strExtractClassification = extractClassification(data);
        this.classification = strExtractClassification;
        if (INSTANCE.isValidClassification(strExtractClassification)) {
            JsonElement jsonElementM22587A = data.m22587A(strExtractClassification);
            if (jsonElementM22587A != null) {
                c13113q = jsonElementM22587A.m3825q();
            } else {
                C13113q c13113q2 = new C13113q();
                LibLogger.m5342e("ActionManager", "Extracted data is null : " + data);
                c13113q = c13113q2;
            }
        } else {
            LibLogger.m5344i("ActionManager", "Invalid classification : " + strExtractClassification);
            c13113q = new C13113q();
        }
        this.targetAction = ActionFactory.INSTANCE.getAction(strExtractClassification, context, imageUri, c13113q);
    }

    private final String extractClassification(C13113q data) {
        JsonElement jsonElementM22587A = data.m22587A("Classification");
        if (jsonElementM22587A == null || (jsonElementM22587A instanceof C13112p)) {
            LibLogger.m5344i("ActionManager", "Classification is null or json null");
            return "Null";
        }
        String strMo3828t = jsonElementM22587A.mo3828t();
        AbstractC6405j.m14277e(strMo3828t, "getAsString(...)");
        return strMo3828t;
    }

    public static /* synthetic */ Uri getIconUri$default(ActionManager actionManager, EntityIconStyle entityIconStyle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            entityIconStyle = EntityIconStyle.DEFAULT;
        }
        return actionManager.getIconUri(entityIconStyle);
    }

    public final String getClassification() {
        return this.classification;
    }

    public final Uri getIconUri(EntityIconStyle iconStyle) {
        AbstractC6405j.m14278f(iconStyle, "iconStyle");
        return (iconStyle == EntityIconStyle.APP_ICON && (this.targetAction instanceof WalletAction)) ? CapsuleUtil.INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(this.mContext, R$drawable.ic_samsung_wallet_app) : this.targetAction.getIconUri();
    }

    public final String getTitle() {
        return this.targetAction.getTitle();
    }

    public final boolean isSupportAction() {
        return this.targetAction.getIsSupportAction();
    }

    public final void runAction() {
        this.targetAction.runAction();
    }
}
