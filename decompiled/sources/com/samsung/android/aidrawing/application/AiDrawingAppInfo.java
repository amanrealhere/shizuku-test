package com.samsung.android.aidrawing.application;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.security.keystore.AttestationUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/application/AiDrawingAppInfo;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getClientIdNative", "(Landroid/content/Context;)Ljava/lang/String;", "getApiKeyNative", "getApiKeyNoSaNative", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingAppInfo {

    /* JADX INFO: renamed from: a */
    public static final AiDrawingAppInfo f8368a = new AiDrawingAppInfo();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8369b;

    /* JADX INFO: renamed from: c */
    public static String f8370c;

    /* JADX INFO: renamed from: d */
    public static String f8371d;

    /* JADX INFO: renamed from: e */
    public static String f8372e;

    static {
        Logger.f8663a.getClass();
        f8369b = Logger.Companion.m4849a("AiDrawingAppInfo");
    }

    private AiDrawingAppInfo() {
    }

    /* JADX INFO: renamed from: a */
    public static String m4786a() throws IOException {
        String str = f8372e;
        if (str == null) {
            AbstractC6405j.m14283k("API_KEY");
            throw null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            Charset UTF_8 = StandardCharsets.UTF_8;
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            byte[] bytes = str.getBytes(UTF_8);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            for (int i11 = 0; i11 < 7; i11++) {
                bytes = messageDigest.digest(bytes);
                AbstractC6405j.m14277e(bytes, "digest(...)");
            }
            StringBuilder sb2 = new StringBuilder(bytes.length * 2);
            for (byte b9 : bytes) {
                sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1)));
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return string;
        } catch (Exception unused) {
            f8369b.m4852c("Exception during make long hash", new Object[0]);
            return "";
        }
    }

    private final native String getApiKeyNative(Context context);

    private final native String getApiKeyNoSaNative(Context context);

    private final native String getClientIdNative(Context context);

    /* JADX INFO: renamed from: b */
    public final void m4787b(DrawingActivity drawingActivity) {
        String charsString;
        LoggerBase loggerBase = f8369b;
        try {
            System.loadLibrary("AiDrawingApiKeys");
        } catch (UnsatisfiedLinkError e2) {
            loggerBase.m4852c("Could not load libAiDrawingApiKeys.so " + e2 + " ", new Object[0]);
        }
        loggerBase.m4853d("initSignKey() called", new Object[0]);
        SigningInfo signingInfo = drawingActivity.getPackageManager().getPackageInfo(drawingActivity.getPackageName(), 134217728).signingInfo;
        Signature[] apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
        if (apkContentsSigners != null) {
            charsString = apkContentsSigners[0].toCharsString();
            AbstractC6405j.m14275c(charsString);
        } else {
            loggerBase.m4853d("can't get signature", new Object[0]);
            charsString = "NOT_VALID_SIGNATURE";
        }
        f8370c = charsString;
        loggerBase.m4853d("initClientId() called", new Object[0]);
        String clientIdNative = getClientIdNative(drawingActivity);
        AbstractC6405j.m14278f(clientIdNative, "<set-?>");
        f8371d = clientIdNative;
        loggerBase.m4853d("initApiKey() called", new Object[0]);
        f8372e = getApiKeyNative(drawingActivity);
        loggerBase.m4853d("initApiKeyNoSa() called", new Object[0]);
        getApiKeyNoSaNative(drawingActivity);
    }
}
