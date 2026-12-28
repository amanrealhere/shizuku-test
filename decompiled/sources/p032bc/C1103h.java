package p032bc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p474u9.AbstractC10219p;

/* JADX INFO: renamed from: bc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1103h extends AbstractC10219p {

    /* JADX INFO: renamed from: d */
    public long f4927d;

    /* JADX INFO: renamed from: e */
    public long f4928e;

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f4924a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* JADX INFO: renamed from: b */
    public final int f4925b = 16;

    /* JADX INFO: renamed from: c */
    public final int f4926c = 16;

    /* JADX INFO: renamed from: f */
    public int f4929f = 0;

    public C1103h(int i11) {
        long j11 = i11;
        this.f4927d = j11;
        this.f4928e = j11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p474u9.AbstractC10219p
    /* JADX INFO: renamed from: a */
    public final C1097b mo2761a() {
        long unsignedInt;
        long unsignedInt2;
        long unsignedInt3;
        long unsignedInt4;
        long unsignedInt5;
        long unsignedInt6;
        long unsignedInt7;
        m2765d();
        ByteBuffer byteBuffer = this.f4924a;
        byteBuffer.flip();
        if (byteBuffer.remaining() > 0) {
            this.f4929f = byteBuffer.remaining() + this.f4929f;
            long unsignedInt8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    unsignedInt = 0;
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 2:
                    unsignedInt2 = 0;
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 3:
                    unsignedInt3 = 0;
                    unsignedInt2 = unsignedInt3 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16);
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 4:
                    unsignedInt4 = 0;
                    unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                    unsignedInt2 = unsignedInt3 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16);
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 5:
                    unsignedInt5 = 0;
                    unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                    unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                    unsignedInt2 = unsignedInt3 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16);
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 6:
                    unsignedInt6 = 0;
                    unsignedInt5 = (((long) Byte.toUnsignedInt(byteBuffer.get(5))) << 40) ^ unsignedInt6;
                    unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                    unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                    unsignedInt2 = unsignedInt3 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16);
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 7:
                    unsignedInt6 = ((long) Byte.toUnsignedInt(byteBuffer.get(6))) << 48;
                    unsignedInt5 = (((long) Byte.toUnsignedInt(byteBuffer.get(5))) << 40) ^ unsignedInt6;
                    unsignedInt4 = unsignedInt5 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(4))) << 32);
                    unsignedInt3 = unsignedInt4 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(3))) << 24);
                    unsignedInt2 = unsignedInt3 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(2))) << 16);
                    unsignedInt = unsignedInt2 ^ (((long) Byte.toUnsignedInt(byteBuffer.get(1))) << 8);
                    unsignedInt7 = unsignedInt ^ ((long) Byte.toUnsignedInt(byteBuffer.get(0)));
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 8:
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 9:
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 10:
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 11:
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 12:
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 13:
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 14:
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(13))) << 40;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 15:
                    unsignedInt8 = ((long) Byte.toUnsignedInt(byteBuffer.get(14))) << 48;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(13))) << 40;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(12))) << 32;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(11))) << 24;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(10))) << 16;
                    unsignedInt8 ^= ((long) Byte.toUnsignedInt(byteBuffer.get(9))) << 8;
                    unsignedInt8 ^= (long) Byte.toUnsignedInt(byteBuffer.get(8));
                    unsignedInt7 = byteBuffer.getLong();
                    this.f4927d = (Long.rotateLeft(unsignedInt7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
                    this.f4928e ^= Long.rotateLeft(unsignedInt8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
        long j11 = this.f4927d;
        long j12 = this.f4929f;
        long j13 = j11 ^ j12;
        long j14 = j12 ^ this.f4928e;
        long j15 = j13 + j14;
        long j16 = j14 + j15;
        long j17 = (j15 ^ (j15 >>> 33)) * (-49064778989728563L);
        long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
        long j19 = (j16 ^ (j16 >>> 33)) * (-49064778989728563L);
        long j21 = (j19 ^ (j19 >>> 33)) * (-4265267296055464877L);
        long j22 = j21 ^ (j21 >>> 33);
        long j23 = (j18 ^ (j18 >>> 33)) + j22;
        this.f4927d = j23;
        this.f4928e = j22 + j23;
        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f4927d).putLong(this.f4928e).array();
        char[] cArr = AbstractC1098c.f4914a;
        return new C1097b(bArrArray);
    }

    @Override // p474u9.AbstractC10219p
    /* JADX INFO: renamed from: b */
    public final AbstractC10219p mo2762b(int i11, byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, i11).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = this.f4924a;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                m2765d();
            }
            return this;
        }
        int iPosition = this.f4925b - byteBuffer.position();
        for (int i12 = 0; i12 < iPosition; i12++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        m2765d();
        while (byteBufferOrder.remaining() >= this.f4926c) {
            m2766e(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final void m2765d() {
        ByteBuffer byteBuffer = this.f4924a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f4926c) {
            m2766e(byteBuffer);
        }
        byteBuffer.compact();
    }

    /* JADX INFO: renamed from: e */
    public final void m2766e(ByteBuffer byteBuffer) {
        long j11 = byteBuffer.getLong();
        long j12 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f4927d;
        this.f4927d = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j13 = this.f4928e;
        this.f4927d = ((jRotateLeft2 + j13) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j13;
        this.f4928e = jRotateLeft3;
        this.f4928e = ((Long.rotateLeft(jRotateLeft3, 31) + this.f4927d) * 5) + 944331445;
        this.f4929f += 16;
    }
}
