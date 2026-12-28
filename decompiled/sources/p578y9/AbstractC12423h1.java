package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import cz.C3590c0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p004a3.C0079g;
import p306m8.C7238b;
import p376pp.C8251j;
import p483up.C10393d;
import p483up.C10394e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.h1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12423h1 {
    /* JADX INFO: renamed from: a */
    public static ArrayList m21940a(C7238b c7238b, byte[] pcrs) throws C8251j {
        int i11;
        String str;
        AbstractC6405j.m14278f(pcrs, "pcrs");
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (C10393d c10393d : AbstractC7332o.m15754p0((ArrayList) c7238b.f30698c, new C0079g(22))) {
            int i13 = c10393d.f41619a;
            if (i13 != 4) {
                switch (i13) {
                    case 11:
                        i11 = 32;
                        break;
                    case 12:
                        i11 = 48;
                        break;
                    case 13:
                        i11 = 64;
                        break;
                    default:
                        throw new C8251j(null, AbstractC2834b.m8492i("unsupported PCR bank hash 0x", Integer.toHexString(i13)));
                }
            } else {
                i11 = 20;
            }
            if (i13 != 4) {
                switch (i13) {
                    case 11:
                        str = "sha256";
                        break;
                    case 12:
                        str = "sha384";
                        break;
                    case 13:
                        str = "sha512";
                        break;
                    default:
                        throw new C8251j(null, AbstractC2834b.m8492i("unsupported PCR bank hash 0x", Integer.toHexString(i13)));
                }
            } else {
                str = "sha1";
            }
            Iterator it = AbstractC7332o.m15753o0(c10393d.f41620b).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                int i14 = i12 + i11;
                if (i14 > pcrs.length) {
                    throw new C8251j(null, "TPM PCR blob too short for PCR" + iIntValue + " bank " + str);
                }
                arrayList.add(new C10394e(AbstractC7329l.m15697n(i12, i14, pcrs), str, iIntValue));
                i12 = i14;
            }
        }
        if (i12 == pcrs.length) {
            return arrayList;
        }
        throw new C8251j(null, AbstractC8471a.m17546g(pcrs.length - i12, "TPM PCR blob has ", " trailing bytes"));
    }

    /* JADX INFO: renamed from: b */
    public static C7238b m21941b(byte[] quote) throws C8251j {
        AbstractC6405j.m14278f(quote, "quote");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(quote).order(ByteOrder.BIG_ENDIAN);
        try {
            int i11 = byteBufferOrder.getInt();
            if (i11 != -11254969) {
                throw new C8251j(null, "TPM quote bad magic 0x" + Integer.toHexString(i11));
            }
            short s5 = 65535;
            int i12 = byteBufferOrder.getShort() & 65535;
            if (i12 != 32792) {
                throw new C8251j(null, "TPM quote type 0x" + Integer.toHexString(i12) + ", want ATTEST_QUOTE");
            }
            byteBufferOrder.position(byteBufferOrder.position() + (byteBufferOrder.getShort() & 65535));
            byte[] bArr = new byte[byteBufferOrder.getShort() & 65535];
            byteBufferOrder.get(bArr);
            byteBufferOrder.position(byteBufferOrder.position() + 17);
            byteBufferOrder.position(byteBufferOrder.position() + 8);
            int i13 = byteBufferOrder.getInt();
            if (i13 <= 0 || i13 > 16) {
                throw new C8251j(null, "TPM quote PCR selection count out of range: " + i13);
            }
            ArrayList arrayList = new ArrayList(i13);
            int i14 = 0;
            while (i14 < i13) {
                int i15 = byteBufferOrder.getShort() & s5;
                int i16 = byteBufferOrder.get() & 255;
                byte[] bArr2 = new byte[i16];
                byteBufferOrder.get(bArr2);
                ArrayList arrayList2 = new ArrayList();
                for (int i17 = 0; i17 < i16; i17++) {
                    int i18 = bArr2[i17] & 255;
                    int i19 = 0;
                    while (i19 < 8) {
                        short s6 = s5;
                        if (((i18 >> i19) & 1) == 1) {
                            arrayList2.add(Integer.valueOf((i17 * 8) + i19));
                        }
                        i19++;
                        s5 = s6;
                    }
                }
                arrayList.add(new C10393d(i15, arrayList2));
                i14++;
                s5 = s5;
            }
            byte[] bArr3 = new byte[byteBufferOrder.getShort() & s5];
            byteBufferOrder.get(bArr3);
            return new C7238b(bArr, arrayList, bArr3, 27);
        } catch (C8251j e2) {
            throw e2;
        } catch (Exception e11) {
            throw new C8251j(e11, AbstractC2834b.m8492i("malformed TPM quote (TPMS_ATTEST): ", e11.getMessage()));
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3590c0 m21942c(byte[] sig) throws C8251j {
        AbstractC6405j.m14278f(sig, "sig");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(sig).order(ByteOrder.BIG_ENDIAN);
        try {
            int i11 = byteBufferOrder.getShort() & 65535;
            if (i11 != 20 && i11 != 22) {
                throw new C8251j(null, "unsupported TPM signature alg 0x" + Integer.toHexString(i11));
            }
            int i12 = byteBufferOrder.getShort() & 65535;
            byte[] bArr = new byte[65535 & byteBufferOrder.getShort()];
            byteBufferOrder.get(bArr);
            C3590c0 c3590c0 = new C3590c0();
            c3590c0.f19437a = i11;
            c3590c0.f19438b = i12;
            c3590c0.f19439c = bArr;
            return c3590c0;
        } catch (C8251j e2) {
            throw e2;
        } catch (Exception e11) {
            throw new C8251j(e11, AbstractC2834b.m8492i("malformed TPMT_SIGNATURE: ", e11.getMessage()));
        }
    }
}
