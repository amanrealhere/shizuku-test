package com.samsung.android.app.sdk.deepsky.textextraction.onboarding;

import ag.C0255a;
import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.security.keystore.AttestationUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/OnboardingPreferences;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "isConsentAgreed", "", "accountId", "", "setConsentAgreed", "", "reset", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OnboardingPreferences {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final SharedPreferences sharedPreferences;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/OnboardingPreferences$Companion;", "", "<init>", "()V", "TAG", "", "ONBOARDING_PREFERENCE", "KEY_CONSENT_ACCOUNT_HASH", "ACCOUNT_HASH_SALT", "hashAccountId", "accountId", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence hashAccountId$lambda$0(byte b9) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1));
        }

        public final String hashAccountId(String accountId) throws NoSuchAlgorithmException {
            AbstractC6405j.m14278f(accountId, "accountId");
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            byte[] bytes = "com.samsung.android.app.deepsky.TRANSLATION_ONBOARDING.".concat(accountId).getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            AbstractC6405j.m14277e(bArrDigest, "digest(...)");
            return AbstractC7329l.m15670D(bArrDigest, "", new C0255a(10), 30);
        }

        private Companion() {
        }
    }

    public OnboardingPreferences(Context context) {
        AbstractC6405j.m14278f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.samsung.android.app.deepsky.TRANSLATION_ONBOARDING", 4);
        AbstractC6405j.m14277e(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    public final boolean isConsentAgreed(String accountId) throws NoSuchAlgorithmException {
        String str;
        AbstractC6405j.m14278f(accountId, "accountId");
        String string = this.sharedPreferences.getString("CONSENT_ACCOUNT_HASH", null);
        String strHashAccountId = INSTANCE.hashAccountId(accountId);
        if (string == null) {
            str = "none";
        } else {
            str = string.equals(strHashAccountId) ? "this account" : "another account";
        }
        LibLogger.m5344i("OnboardingPreferences", "saved consent: ".concat(str));
        return AbstractC6405j.m14274b(string, strHashAccountId);
    }

    public final void reset() {
        LibLogger.m5344i("OnboardingPreferences", "consent is reset");
        this.sharedPreferences.edit().remove("CONSENT_ACCOUNT_HASH").commit();
    }

    public final void setConsentAgreed(String accountId) {
        AbstractC6405j.m14278f(accountId, "accountId");
        this.sharedPreferences.edit().putString("CONSENT_ACCOUNT_HASH", INSTANCE.hashAccountId(accountId)).commit();
    }
}
