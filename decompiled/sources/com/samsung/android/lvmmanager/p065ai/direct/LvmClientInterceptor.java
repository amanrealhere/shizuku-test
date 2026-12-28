package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.os.SemSystemProperties;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.utils.LogFilter;
import io.grpc.ClientInterceptor;
import io.grpc.Metadata;
import java.util.BitSet;
import java.util.Locale;
import java.util.Map;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;
import p559xq.C12064d;

/* JADX INFO: loaded from: classes.dex */
public class LvmClientInterceptor {
    private static final String TAG = "LvmClientInterceptor";
    private static long mPreviousTimeMillis = -1;

    private static synchronized long generateNewRequestId() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = mPreviousTimeMillis;
            if (j11 == -1 || j11 < jCurrentTimeMillis) {
                mPreviousTimeMillis = jCurrentTimeMillis;
            } else {
                mPreviousTimeMillis = j11 + 1;
            }
            LogFilter.m8460i(TAG, "@generateNewRequestId, request id " + mPreviousTimeMillis);
        } catch (Throwable th2) {
            throw th2;
        }
        return mPreviousTimeMillis;
    }

    public static ClientInterceptor getInterceptor(Map<String, String> header, ClientInfo clientInfo) {
        Metadata metadata = getMetadata(clientInfo);
        if (header != null) {
            header.forEach(new C2823a(metadata, 1));
        }
        return new C12064d(metadata);
    }

    private static Metadata getMetadata(ClientInfo clientInfo) {
        Metadata metadata = new Metadata();
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13231h(new C8676w0("request-id", c8633i), String.valueOf(generateNewRequestId()));
        metadata.m13231h(new C8676w0("country-code", c8633i), SemSystemProperties.getCountryIso());
        metadata.m13231h(new C8676w0("device-locale", c8633i), getSystemLocale().toLanguageTag());
        metadata.m13231h(new C8676w0("device-type", c8633i), "mobile");
        metadata.m13231h(new C8676w0("device-model", c8633i), Build.MODEL);
        metadata.m13231h(new C8676w0("device-os-type", c8633i), "Android");
        metadata.m13231h(new C8676w0("device-os-ver", c8633i), String.valueOf(Build.VERSION.SDK_INT));
        metadata.m13231h(new C8676w0("device-one-ui-ver", c8633i), String.valueOf(getOneUiVersion()));
        if (clientInfo == null) {
            LogFilter.m8459e(TAG, "@getMetadata, client info is null");
            return metadata;
        }
        metadata.m13231h(new C8676w0("api-key", c8633i), clientInfo.getClientKey());
        metadata.m13231h(new C8676w0("package-name", c8633i), clientInfo.getPackageName());
        metadata.m13231h(new C8676w0("package-signing-key", c8633i), clientInfo.getPackageSigningKey());
        metadata.m13231h(new C8676w0("ssp-app-id", c8633i), clientInfo.getClientId());
        metadata.m13231h(new C8676w0("ssp-access-token", c8633i), clientInfo.getSspToken());
        metadata.m13231h(new C8676w0("ssp-server-url", c8633i), clientInfo.getSspServer());
        return metadata;
    }

    private static float getOneUiVersion() {
        int i11 = SemSystemProperties.getInt("ro.build.version.oneui", 0);
        return Float.parseFloat((i11 / 10000) + "." + ((((i11 % 10000) / 100) * 10) + (i11 % 100)));
    }

    public static ClientInterceptor getRduInterceptor(Map<String, String> header, ClientInfo clientInfo) {
        Metadata rduMetadata = getRduMetadata(clientInfo);
        if (header != null) {
            header.forEach(new C2823a(rduMetadata, 0));
        }
        return new C12064d(rduMetadata);
    }

    private static Metadata getRduMetadata(ClientInfo clientInfo) {
        Metadata metadata = new Metadata();
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13231h(new C8676w0("request-id", c8633i), String.valueOf(generateNewRequestId()));
        metadata.m13231h(new C8676w0("client-type", c8633i), "SCS");
        metadata.m13231h(new C8676w0("device-type", c8633i), "mobile");
        metadata.m13231h(new C8676w0("api-key", c8633i), clientInfo.getClientKey());
        metadata.m13231h(new C8676w0("package-name", c8633i), clientInfo.getPackageName());
        metadata.m13231h(new C8676w0("package-signing-key", c8633i), clientInfo.getPackageSigningKey());
        metadata.m13231h(new C8676w0("ssp-app-id", c8633i), clientInfo.getClientId());
        metadata.m13231h(new C8676w0("device-model", c8633i), Build.MODEL);
        metadata.m13231h(new C8676w0("country-code", c8633i), SemSystemProperties.getCountryIso());
        metadata.m13231h(new C8676w0("device-locale", c8633i), getSystemLocale().toLanguageTag());
        return metadata;
    }

    public static Locale getSystemLocale() {
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        return !locales.isEmpty() ? locales.get(0) : Locale.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getInterceptor$0(Metadata metadata, String str, String str2) {
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13232i(new C8676w0(str, c8633i));
        metadata.m13231h(new C8676w0(str, c8633i), str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getRduInterceptor$1(Metadata metadata, String str, String str2) {
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13232i(new C8676w0(str, c8633i));
        metadata.m13231h(new C8676w0(str, c8633i), str2);
    }
}
