package p511vw;

import androidx.fragment.app.C0436e0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import p341ob.C7840d;

/* JADX INFO: renamed from: vw.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10813b implements InterfaceC10848y {
    static {
        int i11 = C10823g.f43146b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC10811a m20151b(ByteArrayInputStream byteArrayInputStream, C10823g c10823g) throws C10843t {
        AbstractC10811a abstractC10811a;
        try {
            int i11 = byteArrayInputStream.read();
            if (i11 == -1) {
                abstractC10811a = null;
            } else {
                if ((i11 & 128) != 0) {
                    i11 &= 127;
                    int i12 = 7;
                    while (true) {
                        if (i12 < 32) {
                            int i13 = byteArrayInputStream.read();
                            if (i13 == -1) {
                                throw C10843t.m20222b();
                            }
                            i11 |= (i13 & 127) << i12;
                            if ((i13 & 128) == 0) {
                                break;
                            }
                            i12 += 7;
                        } else {
                            while (true) {
                                if (i12 >= 64) {
                                    throw new C10843t("CodedInputStream encountered a malformed varint.");
                                }
                                int i14 = byteArrayInputStream.read();
                                if (i14 == -1) {
                                    throw C10843t.m20222b();
                                }
                                if ((i14 & 128) == 0) {
                                    break;
                                }
                                i12 += 7;
                            }
                        }
                    }
                }
                C10819e c10819e = new C10819e(new C7840d(byteArrayInputStream, i11));
                abstractC10811a = (AbstractC10811a) mo17376a(c10819e, c10823g);
                try {
                    c10819e.m20172a(0);
                } catch (C10843t e2) {
                    e2.f43168a = abstractC10811a;
                    throw e2;
                }
            }
            if (abstractC10811a == null || abstractC10811a.mo17391b()) {
                return abstractC10811a;
            }
            C10843t c10843t = new C10843t(new C0436e0().getMessage());
            c10843t.f43168a = abstractC10811a;
            throw c10843t;
        } catch (IOException e11) {
            throw new C10843t(e11.getMessage());
        }
    }
}
