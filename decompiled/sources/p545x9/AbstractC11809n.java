package p545x9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import p366p4.C8120b;

/* JADX INFO: renamed from: x9.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11809n {
    /* JADX INFO: renamed from: a */
    public static C8120b m21116a(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j11;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i11 = byteBufferDuplicate.getShort() & 65535;
        if (i11 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                j11 = -1;
                break;
            }
            int i13 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j11 = ((long) byteBufferDuplicate.getInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i13) {
                break;
            }
            i12++;
        }
        if (j11 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j11 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j12 = ((long) byteBufferDuplicate.getInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
            for (int i14 = 0; i14 < j12; i14++) {
                int i15 = byteBufferDuplicate.getInt();
                long j13 = ((long) byteBufferDuplicate.getInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
                byteBufferDuplicate.getInt();
                if (1164798569 == i15 || 1701669481 == i15) {
                    byteBufferDuplicate.position((int) (j13 + j11));
                    C8120b c8120b = new C8120b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    c8120b.f20443d = byteBufferDuplicate;
                    c8120b.f20440a = iPosition;
                    int i16 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    c8120b.f20441b = i16;
                    c8120b.f20442c = ((ByteBuffer) c8120b.f20443d).getShort(i16);
                    return c8120b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
