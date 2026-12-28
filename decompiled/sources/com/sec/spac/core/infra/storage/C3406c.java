package com.sec.spac.core.infra.storage;

import a20.C0072c;
import androidx.fragment.app.C0436e0;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import p008a7.C0153r;
import p233j4.C6042b;
import p233j4.InterfaceC6088v0;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12399fd;
import p610zc.C13107k;
import p610zc.C13114r;
import p610zc.C13117u;
import tm.C9809a;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3406c implements InterfaceC6088v0 {

    /* JADX INFO: renamed from: a */
    public final C9809a f19081a;

    /* JADX INFO: renamed from: b */
    public final C13107k f19082b;

    /* JADX INFO: renamed from: c */
    public final C3425v f19083c;

    public C3406c(C9809a c9809a) {
        C13107k c13107k = new C13107k();
        this.f19081a = c9809a;
        this.f19082b = c13107k;
        this.f19083c = new C3425v();
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: a */
    public final Object mo6273a() {
        return this.f19083c;
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: b */
    public final Object mo6274b(FileInputStream fileInputStream) throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM21915b = AbstractC12399fd.m21915b(fileInputStream);
        if (bArrM21915b.length != 0) {
            try {
                SettingsSnapshotWire settingsSnapshotWire = (SettingsSnapshotWire) this.f19082b.m22571d(new String(this.f19081a.m19045w(bArrM21915b), AbstractC12151a.f46090a), SettingsSnapshotWire.class);
                if (settingsSnapshotWire != null) {
                    return AbstractC3407d.m10383a(settingsSnapshotWire);
                }
            } catch (C3408e e2) {
                throw new C6042b("Malformed encrypted settings payload", e2);
            } catch (AEADBadTagException e11) {
                throw new C6042b("Failed to authenticate encrypted settings", e11);
            } catch (BadPaddingException e12) {
                throw new C6042b("Failed to authenticate encrypted settings", e12);
            } catch (C13117u e13) {
                throw new C6042b("Failed to parse decrypted settings", e13);
            } catch (C13114r e14) {
                throw new C6042b("Failed to parse decrypted settings", e14);
            }
        }
        return this.f19083c;
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: c */
    public final void mo6275c(Object obj, C0072c c0072c) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        C3422s c3422s;
        Map map = ((C3425v) obj).f19146a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            AbstractC3421r abstractC3421r = (AbstractC3421r) entry.getValue();
            if (abstractC3421r instanceof C3420q) {
                c3422s = new C3422s("s", ((C3420q) abstractC3421r).f19137a, null, null, 12);
            } else if (abstractC3421r instanceof C3419p) {
                c3422s = new C3422s("l", null, Long.valueOf(((C3419p) abstractC3421r).f19136a), null, 10);
            } else {
                if (!(abstractC3421r instanceof C3418o)) {
                    throw new C0436e0(7);
                }
                c3422s = new C3422s("b", null, null, Boolean.valueOf(((C3418o) abstractC3421r).f19135a), 6);
            }
            linkedHashMap.put(key, c3422s);
        }
        String strM22577j = this.f19082b.m22577j(new SettingsSnapshotWire(linkedHashMap));
        AbstractC6405j.m14277e(strM22577j, "toJson(...)");
        byte[] bytes = strM22577j.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        C9809a c9809a = this.f19081a;
        c9809a.getClass();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (Key) ((C0153r) c9809a.f40245b).invoke());
        byte[] iv2 = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] bArrArray = ByteBuffer.allocate(iv2.length + 2 + bArrDoFinal.length).put((byte) 1).put((byte) iv2.length).put(iv2).put(bArrDoFinal).array();
        AbstractC6405j.m14277e(bArrArray, "array(...)");
        c0072c.write(bArrArray);
    }
}
