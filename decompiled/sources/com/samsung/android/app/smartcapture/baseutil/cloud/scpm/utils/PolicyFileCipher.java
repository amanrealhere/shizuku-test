package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/utils/PolicyFileCipher;", "", "KeyStoreHolder", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PolicyFileCipher {

    /* JADX INFO: renamed from: a */
    public final Context f12907a;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/utils/PolicyFileCipher$Companion;", "", "<init>", "()V", "TAG", "", "AES_CBC_PKCS_7_PADDING", "SCSPCIPHER_FORMAT", "ANDROID_KEY_STORE", "BUFFER_SIZE", "", "KEY_SIZE", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/utils/PolicyFileCipher$KeyStoreHolder;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class KeyStoreHolder {

        /* JADX INFO: renamed from: a */
        public static final KeyStoreHolder f12908a = new KeyStoreHolder();

        private KeyStoreHolder() {
        }

        /* JADX INFO: renamed from: a */
        public static SecretKey m6250a(Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            String str = String.format("%s_scspcipher_%s", Arrays.copyOf(new Object[]{context.getPackageName(), "rztysiq7d3"}, 2));
            Key key = keyStore.getKey(str, null);
            if (key == null) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setDigests(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).setUserAuthenticationRequired(false).setKeySize(256).build();
                AbstractC6405j.m14277e(keyGenParameterSpecBuild, "build(...)");
                keyGenerator.init(keyGenParameterSpecBuild);
                key = keyGenerator.generateKey();
                AbstractC6405j.m14277e(key, "generateKey(...)");
            }
            return (SecretKey) key;
        }
    }

    static {
        new Companion(0);
    }

    public PolicyFileCipher(Context context) {
        this.f12907a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m6247a(String encryptedFilePath) {
        AbstractC6405j.m14278f(encryptedFilePath, "encryptedFilePath");
        try {
            FileInputStream fileInputStream = new FileInputStream(encryptedFilePath);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                int i11 = fileInputStream.read();
                byte[] bArr = new byte[i11];
                fileInputStream.read(bArr, 0, i11);
                KeyStoreHolder keyStoreHolder = KeyStoreHolder.f12908a;
                Context context = this.f12907a;
                keyStoreHolder.getClass();
                cipher.init(2, KeyStoreHolder.m6250a(context), new IvParameterSpec(bArr));
                CipherInputStream cipherInputStream = new CipherInputStream(fileInputStream, cipher);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(cipherInputStream);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    String string = sb2.toString();
                                    bufferedReader.close();
                                    inputStreamReader.close();
                                    cipherInputStream.close();
                                    fileInputStream.close();
                                    return string;
                                }
                                sb2.append(line);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC12417gd.m21935a(inputStreamReader, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC12417gd.m21935a(bufferedReader, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        AbstractC12417gd.m21935a(cipherInputStream, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    AbstractC12417gd.m21935a(fileInputStream, th8);
                    throw th9;
                }
            }
        } catch (Throwable th10) {
            Log.m6502b("PolicyFileCipher", "decryptFile(): error in decrypting file: " + encryptedFilePath + " . e=" + th10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6248b(FileInputStream fileInputStream, FileOutputStream fileOutputStream) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            KeyStoreHolder keyStoreHolder = KeyStoreHolder.f12908a;
            Context context = this.f12907a;
            keyStoreHolder.getClass();
            cipher.init(1, KeyStoreHolder.m6250a(context));
            byte[] iv2 = cipher.getIV();
            fileOutputStream.write(iv2.length);
            fileOutputStream.write(iv2);
            byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    fileOutputStream.write(cipher.doFinal());
                    return true;
                }
                byte[] bArrUpdate = cipher.update(bArr, 0, i11);
                if (bArrUpdate != null) {
                    fileOutputStream.write(bArrUpdate);
                }
            }
        } catch (Throwable th2) {
            Log.m6502b("PolicyFileCipher", "encrypt(): error in encrypting file . e=" + th2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6249c(FileDescriptor fileDescriptor, String encryptedFilePath) {
        AbstractC6405j.m14278f(encryptedFilePath, "encryptedFilePath");
        try {
            FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(encryptedFilePath);
                try {
                    boolean zM6248b = m6248b(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                    return zM6248b;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12417gd.m21935a(fileInputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            Log.m6502b("PolicyFileCipher", "encryptFile(): error in generating encrypted file: " + encryptedFilePath + " . e=" + th6.getMessage());
            return false;
        }
    }
}
