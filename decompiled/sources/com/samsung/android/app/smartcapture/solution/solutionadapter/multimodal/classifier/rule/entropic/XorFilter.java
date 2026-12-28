package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Predicate;
import p004a3.AbstractC0073a;
import p032bc.AbstractC1100e;
import p032bc.C1096a;
import p032bc.C1104i;
import p474u9.AbstractC10209o;
import p474u9.AbstractC10219p;

/* JADX INFO: loaded from: classes.dex */
public class XorFilter<T> implements Predicate<T> {

    /* JADX INFO: renamed from: a */
    public final Strategy f17447a;

    /* JADX INFO: renamed from: b */
    public final int f17448b;

    /* JADX INFO: renamed from: c */
    public final AbstractC10209o f17449c;

    /* JADX INFO: renamed from: d */
    public final C1096a f17450d;

    /* JADX INFO: renamed from: e */
    public final KBitValueArray f17451e;

    public static abstract class KBitValueArray {

        /* JADX INFO: renamed from: a */
        public final int f17452a;

        /* JADX INFO: renamed from: b */
        public final int f17453b;

        public static class _16 extends KBitValueArray {

            /* JADX INFO: renamed from: c */
            public final short[] f17454c;

            public _16(int i11) {
                super(i11);
                this.f17454c = new short[i11];
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.KBitValueArray
            /* JADX INFO: renamed from: a */
            public final boolean mo8207a(long j11, int i11, int i12, int i13) {
                short s5 = (short) (j11 >>> 48);
                short[] sArr = this.f17454c;
                return s5 == (sArr[i13] ^ (sArr[i11] ^ sArr[i12]));
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.KBitValueArray
            /* JADX INFO: renamed from: b */
            public final void mo8208b(DataInputStream dataInputStream) {
                int i11 = 0;
                while (true) {
                    short[] sArr = this.f17454c;
                    if (i11 >= sArr.length) {
                        return;
                    }
                    sArr[i11] = dataInputStream.readShort();
                    i11++;
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return Arrays.equals(this.f17454c, ((_16) obj).f17454c);
            }

            public final int hashCode() {
                return Arrays.hashCode(this.f17454c);
            }
        }

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter$KBitValueArray$_8 */
        public static class C2723_8 extends KBitValueArray {

            /* JADX INFO: renamed from: c */
            public final byte[] f17455c;

            public C2723_8(int i11) {
                super(i11);
                this.f17455c = new byte[i11];
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.KBitValueArray
            /* JADX INFO: renamed from: a */
            public final boolean mo8207a(long j11, int i11, int i12, int i13) {
                byte b9 = (byte) (j11 >>> 56);
                byte[] bArr = this.f17455c;
                return b9 == (bArr[i13] ^ (bArr[i11] ^ bArr[i12]));
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.KBitValueArray
            /* JADX INFO: renamed from: b */
            public final void mo8208b(DataInputStream dataInputStream) {
                int i11 = 0;
                while (true) {
                    byte[] bArr = this.f17455c;
                    if (i11 >= bArr.length) {
                        return;
                    }
                    bArr[i11] = dataInputStream.readByte();
                    i11++;
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return Arrays.equals(this.f17455c, ((C2723_8) obj).f17455c);
            }

            public final int hashCode() {
                return Arrays.hashCode(this.f17455c);
            }
        }

        public KBitValueArray(int i11) {
            this.f17452a = i11;
            this.f17453b = i11 / 3;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo8207a(long j11, int i11, int i12, int i13);

        /* JADX INFO: renamed from: b */
        public abstract void mo8208b(DataInputStream dataInputStream);

        public final String toString() {
            return AbstractC0073a.m166r(new StringBuilder("KBitValueArray {capacity="), this.f17452a, '}');
        }
    }

    public enum Strategy {
        MURMUR128_XOR8 { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy.1
            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy
            /* JADX INFO: renamed from: a */
            public final KBitValueArray mo8209a(int i11) {
                return new KBitValueArray.C2723_8(i11);
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy
            /* JADX INFO: renamed from: b */
            public final C1104i mo8210b(int i11) {
                int i12 = AbstractC1100e.f4916a;
                return new C1104i(i11);
            }
        },
        MURMUR128_XOR16 { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy.2
            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy
            /* JADX INFO: renamed from: a */
            public final KBitValueArray mo8209a(int i11) {
                return new KBitValueArray._16(i11);
            }

            @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilter.Strategy
            /* JADX INFO: renamed from: b */
            public final C1104i mo8210b(int i11) {
                int i12 = AbstractC1100e.f4916a;
                return new C1104i(i11);
            }
        };

        /* JADX INFO: renamed from: a */
        public abstract KBitValueArray mo8209a(int i11);

        /* JADX INFO: renamed from: b */
        public abstract C1104i mo8210b(int i11);
    }

    public XorFilter(Strategy strategy, int i11, C1096a c1096a, KBitValueArray kBitValueArray) {
        this.f17447a = strategy;
        this.f17448b = i11;
        this.f17449c = strategy.mo8210b(i11);
        this.f17450d = c1096a;
        this.f17451e = kBitValueArray;
    }

    /* JADX INFO: renamed from: b */
    public static XorFilter m8205b(ByteArrayInputStream byteArrayInputStream, C1096a c1096a) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            if (dataInputStream.available() <= 0) {
                dataInputStream.close();
                return null;
            }
            Strategy strategy = Strategy.values()[dataInputStream.readByte()];
            int i11 = dataInputStream.readInt();
            KBitValueArray kBitValueArrayMo8209a = strategy.mo8209a(dataInputStream.readInt());
            kBitValueArrayMo8209a.mo8208b(dataInputStream);
            XorFilter xorFilter = new XorFilter(strategy, i11, c1096a, kBitValueArrayMo8209a);
            dataInputStream.close();
            return xorFilter;
        } catch (Throwable th2) {
            try {
                dataInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8206a(Object obj) {
        AbstractC10219p abstractC10219pMo2764a = this.f17449c.mo2764a();
        this.f17450d.getClass();
        abstractC10219pMo2764a.mo2763c(((CharSequence) obj).toString().getBytes(StandardCharsets.UTF_8));
        long jM2760a = abstractC10219pMo2764a.mo2761a().m2760a();
        long j11 = ((jM2760a >>> 33) ^ jM2760a) * (-49064778989728563L);
        long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
        long j13 = j12 ^ (j12 >>> 33);
        KBitValueArray kBitValueArray = this.f17451e;
        long j14 = kBitValueArray.f17453b;
        return kBitValueArray.mo8207a(jM2760a, (int) (((jM2760a & SeslTokenColorPrimitives.basic_token_gray_white) * j14) >>> 32), (int) ((((SeslTokenColorPrimitives.basic_token_gray_white & j13) * j14) >>> 32) + j14), (int) ((((j13 >>> 32) * j14) >>> 32) + j14 + j14));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            XorFilter xorFilter = (XorFilter) obj;
            if (this.f17448b == xorFilter.f17448b && this.f17447a == xorFilter.f17447a && Objects.equals(this.f17449c, xorFilter.f17449c) && Objects.equals(this.f17450d, xorFilter.f17450d) && Objects.equals(this.f17451e, xorFilter.f17451e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f17447a, Integer.valueOf(this.f17448b), this.f17449c, this.f17450d, this.f17451e);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return m8206a(obj);
    }

    public final String toString() {
        return "XorFilter{strategy=" + this.f17447a + ", seed=" + this.f17448b + ", hashFunction=" + this.f17449c + ", funnel=" + this.f17450d + ", b=" + this.f17451e + '}';
    }
}
