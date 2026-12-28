package com.sec.spac.core.infra.storage;

import ai.C0261d;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.samsung.android.sdk.pen.ocr.C2885a;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3407d {
    /* JADX INFO: renamed from: a */
    public static final C3425v m10383a(SettingsSnapshotWire settingsSnapshotWire) {
        String stringValue;
        AbstractC3421r c3420q;
        Long longValue;
        Boolean booleanValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap(settingsSnapshotWire.getEntries().size());
        for (Map.Entry entry : settingsSnapshotWire.getEntries().entrySet()) {
            String str = (String) entry.getKey();
            C3422s c3422s = (C3422s) entry.getValue();
            String type = c3422s.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != 98) {
                if (iHashCode != 108) {
                    if (iHashCode == 115 && type.equals("s") && (stringValue = c3422s.getStringValue()) != null) {
                        c3420q = new C3420q(stringValue);
                        linkedHashMap.put(str, c3420q);
                    }
                } else if (type.equals("l") && (longValue = c3422s.getLongValue()) != null) {
                    c3420q = new C3419p(longValue.longValue());
                    linkedHashMap.put(str, c3420q);
                }
            } else if (type.equals("b") && (booleanValue = c3422s.getBooleanValue()) != null) {
                c3420q = new C3418o(booleanValue.booleanValue());
                linkedHashMap.put(str, c3420q);
            }
        }
        return new C3425v(linkedHashMap);
    }

    /* JADX INFO: renamed from: b */
    public static String m10384b(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return str2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static SecretKey m10385c(boolean z9) {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("com.sec.spac.sdk.db.master_key.v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true).setIsStrongBoxBacked(z9).build();
        AbstractC6405j.m14277e(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        AbstractC6405j.m14277e(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX INFO: renamed from: d */
    public static SecretKey m10386d(boolean z9) {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("com.sec.spac.sdk.settings.master_key.v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true).setIsStrongBoxBacked(z9).build();
        AbstractC6405j.m14277e(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        AbstractC6405j.m14277e(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX INFO: renamed from: e */
    public static C3417n m10387e(Context context, C3410g config) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(config, "config");
        Object objComputeIfAbsent = C3417n.f19121o.computeIfAbsent(config.f19086a, new C2885a(3, new C0261d(8, context, config)));
        AbstractC6405j.m14277e(objComputeIfAbsent, "computeIfAbsent(...)");
        return (C3417n) objComputeIfAbsent;
    }
}
