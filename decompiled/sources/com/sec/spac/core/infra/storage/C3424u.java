package com.sec.spac.core.infra.storage;

import af.C0244b;
import android.content.Context;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p099dq.AbstractC4012c;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C3424u {

    /* JADX INFO: renamed from: b */
    public final Context f19143b;

    /* JADX INFO: renamed from: d */
    public volatile SecretKeySpec f19145d;

    /* JADX INFO: renamed from: a */
    public final Function0 f19142a = new C0244b(23);

    /* JADX INFO: renamed from: c */
    public final Object f19144c = new Object();

    public C3424u(Context context) {
        this.f19143b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static Pair m10408a(DataInputStream dataInputStream) throws IOException {
        int i11 = dataInputStream.readInt();
        if (i11 != 1) {
            throw new C3423t(AbstractC8471a.m17545f(i11, "Unsupported settings key version: "), 0);
        }
        int i12 = dataInputStream.readInt();
        if (1 > i12 || i12 >= 17) {
            throw new C3423t(AbstractC8471a.m17545f(i12, "Invalid IV length: "), 0);
        }
        byte[] bArr = new byte[i12];
        dataInputStream.readFully(bArr);
        int i13 = dataInputStream.readInt();
        if (1 > i13 || i13 >= 65) {
            throw new C3423t(AbstractC8471a.m17545f(i13, "Invalid ciphertext length: "), 0);
        }
        byte[] bArr2 = new byte[i13];
        dataInputStream.readFully(bArr2);
        if (dataInputStream.read() == -1) {
            return new Pair(bArr, bArr2);
        }
        throw new C3423t("Wrapped settings key file contains trailing data", 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m10409b(File file, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (Key) this.f19142a.invoke());
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] iv2 = cipher.getIV();
        File file2 = new File(file.getParentFile(), AbstractC10177l0.m19441g(file.getName(), ".tmp"));
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2), SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
        try {
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(iv2.length);
            dataOutputStream.write(iv2);
            dataOutputStream.writeInt(bArrDoFinal.length);
            dataOutputStream.write(bArrDoFinal);
            dataOutputStream.close();
            file2.setReadable(true, true);
            file2.setWritable(true, true);
            file2.setExecutable(false, false);
            if (file2.renameTo(file)) {
                return;
            }
            file2.delete();
            throw new IOException("Failed to persist wrapped settings key");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(dataOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m10410c(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
        try {
            try {
                Pair pairM10408a = m10408a(dataInputStream);
                byte[] bArr = (byte[]) pairM10408a.f28131a;
                byte[] bArr2 = (byte[]) pairM10408a.f28132b;
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, (Key) this.f19142a.invoke(), new GCMParameterSpec(128, bArr));
                byte[] bArrDoFinal = cipher.doFinal(bArr2);
                AbstractC6405j.m14277e(bArrDoFinal, "doFinal(...)");
                dataInputStream.close();
                return bArrDoFinal;
            } catch (EOFException e2) {
                throw new C3423t("Wrapped settings key file is truncated", e2);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(dataInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final File m10411d() {
        return new File(this.f19143b.getNoBackupFilesDir(), "com.sec.spac.sdk.settings.key");
    }

    /* JADX INFO: renamed from: e */
    public final void m10412e() {
        this.f19145d = null;
        for (File file : AbstractC7333p.m15780j(m10411d(), new File(m10411d().getParentFile(), AbstractC10177l0.m19441g(m10411d().getName(), ".tmp")))) {
            if (file.exists() && !file.delete()) {
                AbstractC2834b.m8480A("Failed to delete settings key artifact: ", file.getAbsolutePath(), "SettingsKeyStore", null);
            }
        }
        Collection<C3417n> collectionValues = C3417n.f19121o.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        for (C3417n c3417n : collectionValues) {
            ReentrantLock reentrantLock = c3417n.f19128e;
            reentrantLock.lock();
            try {
                c3417n.f19131h.clear();
                c3417n.f19134k = true;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("com.sec.spac.sdk.settings.master_key.v1");
        } catch (Exception e2) {
            AbstractC4012c.m11454f("SettingsKeyStore", "Failed to delete settings master key entry during reset", e2);
        }
    }
}
