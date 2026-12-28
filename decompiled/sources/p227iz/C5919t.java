package p227iz;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: iz.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5919t {

    /* JADX INFO: renamed from: a */
    public final byte[] f26543a;

    /* JADX INFO: renamed from: b */
    public int f26544b;

    /* JADX INFO: renamed from: c */
    public int f26545c;

    /* JADX INFO: renamed from: d */
    public boolean f26546d;

    /* JADX INFO: renamed from: e */
    public final boolean f26547e;

    /* JADX INFO: renamed from: f */
    public C5919t f26548f;

    /* JADX INFO: renamed from: g */
    public C5919t f26549g;

    public C5919t() {
        this.f26543a = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        this.f26547e = true;
        this.f26546d = false;
    }

    /* JADX INFO: renamed from: a */
    public final C5919t m13563a() {
        C5919t c5919t = this.f26548f;
        if (c5919t == this) {
            c5919t = null;
        }
        C5919t c5919t2 = this.f26549g;
        AbstractC6405j.m14275c(c5919t2);
        c5919t2.f26548f = this.f26548f;
        C5919t c5919t3 = this.f26548f;
        AbstractC6405j.m14275c(c5919t3);
        c5919t3.f26549g = this.f26549g;
        this.f26548f = null;
        this.f26549g = null;
        return c5919t;
    }

    /* JADX INFO: renamed from: b */
    public final void m13564b(C5919t segment) {
        AbstractC6405j.m14278f(segment, "segment");
        segment.f26549g = this;
        segment.f26548f = this.f26548f;
        C5919t c5919t = this.f26548f;
        AbstractC6405j.m14275c(c5919t);
        c5919t.f26549g = segment;
        this.f26548f = segment;
    }

    /* JADX INFO: renamed from: c */
    public final C5919t m13565c() {
        this.f26546d = true;
        return new C5919t(this.f26543a, this.f26544b, this.f26545c, true, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m13566d(C5919t sink, int i11) {
        AbstractC6405j.m14278f(sink, "sink");
        if (!sink.f26547e) {
            throw new IllegalStateException("only owner can write");
        }
        int i12 = sink.f26545c;
        int i13 = i12 + i11;
        if (i13 > 8192) {
            if (sink.f26546d) {
                throw new IllegalArgumentException();
            }
            int i14 = sink.f26544b;
            if (i13 - i14 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f26543a;
            AbstractC7329l.m15694k(0, i14, i12, 2, bArr, bArr);
            sink.f26545c -= sink.f26544b;
            sink.f26544b = 0;
        }
        byte[] bArr2 = sink.f26543a;
        int i15 = sink.f26545c;
        int i16 = this.f26544b;
        AbstractC7329l.m15693j(this.f26543a, i15, i16, bArr2, i16 + i11);
        sink.f26545c += i11;
        this.f26544b += i11;
    }

    public C5919t(byte[] data, int i11, int i12, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(data, "data");
        this.f26543a = data;
        this.f26544b = i11;
        this.f26545c = i12;
        this.f26546d = z9;
        this.f26547e = z11;
    }
}
