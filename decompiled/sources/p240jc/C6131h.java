package p240jc;

import java.io.IOException;
import java.io.StringWriter;
import org.tensorflow.lite.C7965d;
import p392qc.AbstractC8564e;
import p392qc.C8561b;
import p392qc.C8563d;
import p392qc.C8565f;

/* JADX INFO: renamed from: jc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6131h extends AbstractC8564e {

    /* JADX INFO: renamed from: c */
    public final int f27253c;

    public C6131h(int i11, int i12) {
        super(i11);
        this.f27253c = i12;
    }

    /* JADX INFO: renamed from: g */
    public final int m13913g() {
        int length = this.f36185b.length;
        if (length == 0) {
            return 0;
        }
        AbstractC6130g abstractC6130g = (AbstractC6130g) m17672d(length - 1);
        return abstractC6130g.mo13908b() + abstractC6130g.m13909c();
    }

    /* JADX INFO: renamed from: h */
    public final void m13914h(C8561b c8561b) {
        int i11 = c8561b.f36180c;
        int length = this.f36185b.length;
        if (c8561b.m17661d()) {
            for (int i12 = 0; i12 < length; i12++) {
                AbstractC6130g abstractC6130g = (AbstractC6130g) m17672d(i12);
                int iMo13908b = abstractC6130g.mo13908b() * 2;
                String string = null;
                if (iMo13908b != 0) {
                    int i13 = c8561b.f36183f;
                    int i14 = c8561b.f36182e - ((i13 / 2) + ((i13 * 2) + 8));
                    String strMo13901e = abstractC6130g.mo13901e();
                    if (strMo13901e != null) {
                        String str = "  " + abstractC6130g.m13910d() + ": ";
                        int length2 = str.length();
                        int length3 = i14 == 0 ? strMo13901e.length() : i14 - length2;
                        StringWriter stringWriter = new StringWriter((str.length() + strMo13901e.length()) * 3);
                        C7965d c7965d = new C7965d(stringWriter, length2, length3, "");
                        try {
                            ((C8565f) c7965d.f33829e).write(str);
                            ((C8565f) c7965d.f33830f).write(strMo13901e);
                            StringBuffer stringBuffer = (StringBuffer) c7965d.f33828d;
                            StringBuffer stringBuffer2 = (StringBuffer) c7965d.f33827c;
                            C8565f c8565f = (C8565f) c7965d.f33830f;
                            C8565f c8565f2 = (C8565f) c7965d.f33829e;
                            try {
                                C7965d.m17032a(stringBuffer2, c8565f2);
                                C7965d.m17032a(stringBuffer, c8565f);
                                c7965d.m17034d();
                                C7965d.m17032a(stringBuffer2, c8565f2);
                                while (stringBuffer2.length() != 0) {
                                    c8565f.write(10);
                                    c7965d.m17034d();
                                }
                                C7965d.m17032a(stringBuffer, c8565f);
                                while (stringBuffer.length() != 0) {
                                    c8565f2.write(10);
                                    c7965d.m17034d();
                                }
                                string = stringWriter.toString();
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        } catch (IOException e11) {
                            throw new RuntimeException("shouldn't happen", e11);
                        }
                    }
                }
                if (string != null) {
                    c8561b.m17659b(iMo13908b, string);
                } else if (iMo13908b != 0) {
                    c8561b.m17659b(iMo13908b, "");
                }
            }
        }
        for (int i15 = 0; i15 < length; i15++) {
            AbstractC6130g abstractC6130g2 = (AbstractC6130g) m17672d(i15);
            try {
                abstractC6130g2.mo13912j(c8561b);
            } catch (RuntimeException e12) {
                throw C8563d.m17671a(e12, "...while writing " + abstractC6130g2);
            }
        }
        int i16 = (c8561b.f36180c - i11) / 2;
        if (i16 == m13913g()) {
            return;
        }
        throw new RuntimeException("write length mismatch; expected " + m13913g() + " but actually wrote " + i16);
    }
}
