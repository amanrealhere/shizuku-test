package p336o4;

import aq.C0726b0;
import java.nio.ByteBuffer;
import p366p4.C8119a;
import p366p4.C8120b;

/* JADX INFO: renamed from: o4.s */
/* JADX INFO: loaded from: classes.dex */
public final class C7812s {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f32622d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final int f32623a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f32624b;

    /* JADX INFO: renamed from: c */
    public volatile int f32625c = 0;

    public C7812s(C0726b0 c0726b0, int i11) {
        this.f32624b = c0726b0;
        this.f32623a = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m16549a(int i11) {
        C8119a c8119aM16550b = m16550b();
        int iM11258a = c8119aM16550b.m11258a(16);
        if (iM11258a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c8119aM16550b.f20443d;
        int i12 = iM11258a + c8119aM16550b.f20440a;
        return byteBuffer.getInt((i11 * 4) + byteBuffer.getInt(i12) + i12 + 4);
    }

    /* JADX INFO: renamed from: b */
    public final C8119a m16550b() {
        ThreadLocal threadLocal = f32622d;
        C8119a c8119a = (C8119a) threadLocal.get();
        if (c8119a == null) {
            c8119a = new C8119a();
            threadLocal.set(c8119a);
        }
        C8120b c8120b = (C8120b) this.f32624b.f3519b;
        int iM11258a = c8120b.m11258a(6);
        if (iM11258a != 0) {
            int i11 = iM11258a + c8120b.f20440a;
            int i12 = (this.f32623a * 4) + ((ByteBuffer) c8120b.f20443d).getInt(i11) + i11 + 4;
            int i13 = ((ByteBuffer) c8120b.f20443d).getInt(i12) + i12;
            ByteBuffer byteBuffer = (ByteBuffer) c8120b.f20443d;
            c8119a.f20443d = byteBuffer;
            if (byteBuffer != null) {
                c8119a.f20440a = i13;
                int i14 = i13 - byteBuffer.getInt(i13);
                c8119a.f20441b = i14;
                c8119a.f20442c = ((ByteBuffer) c8119a.f20443d).getShort(i14);
                return c8119a;
            }
            c8119a.f20440a = 0;
            c8119a.f20441b = 0;
            c8119a.f20442c = 0;
        }
        return c8119a;
    }

    public final String toString() {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        C8119a c8119aM16550b = m16550b();
        int iM11258a = c8119aM16550b.m11258a(4);
        sb2.append(Integer.toHexString(iM11258a != 0 ? ((ByteBuffer) c8119aM16550b.f20443d).getInt(iM11258a + c8119aM16550b.f20440a) : 0));
        sb2.append(", codepoints:");
        C8119a c8119aM16550b2 = m16550b();
        int iM11258a2 = c8119aM16550b2.m11258a(16);
        if (iM11258a2 != 0) {
            int i12 = iM11258a2 + c8119aM16550b2.f20440a;
            i11 = ((ByteBuffer) c8119aM16550b2.f20443d).getInt(((ByteBuffer) c8119aM16550b2.f20443d).getInt(i12) + i12);
        } else {
            i11 = 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(Integer.toHexString(m16549a(i13)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
