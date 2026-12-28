package p561xs;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import io.ktor.network.util.AbstractC5734a;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import p326nt.C7646c;
import p522w9.AbstractC11078ge;
import p522w9.AbstractC11134je;
import p522w9.AbstractC11153ke;

/* JADX INFO: renamed from: xs.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12088d {

    /* JADX INFO: renamed from: a */
    public static final C7646c f46008a = new C7646c(128, SpenSettingSelectionInfo.FIND_TYPE_LINK);

    /* JADX INFO: renamed from: a */
    public static final C6846d m21528a(C6846d c6846d, Cipher cipher, Function1 function1) {
        AbstractC6405j.m14278f(c6846d, "<this>");
        AbstractC6405j.m14278f(cipher, "cipher");
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC5734a.f26009a.mo13350k();
        C7646c c7646c = f46008a;
        Object objMo13350k = c7646c.mo13350k();
        boolean z9 = true;
        try {
            C6845c c6845c = new C6845c();
            try {
                byteBuffer.clear();
                function1.invoke(c6845c);
                while (true) {
                    int iM20390a = byteBuffer.hasRemaining() ? AbstractC11078ge.m20390a(c6846d, byteBuffer) : 0;
                    byteBuffer.flip();
                    if (!byteBuffer.hasRemaining() && (iM20390a == -1 || c6846d.m15044h())) {
                        break;
                    }
                    ((ByteBuffer) objMo13350k).clear();
                    if (cipher.getOutputSize(byteBuffer.remaining()) > ((ByteBuffer) objMo13350k).remaining()) {
                        if (z9) {
                            c7646c.mo13349R(objMo13350k);
                        }
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(byteBuffer.remaining()));
                        AbstractC6405j.m14277e(byteBufferAllocate, "allocate(cipher.getOutpu…e(srcBuffer.remaining()))");
                        objMo13350k = byteBufferAllocate;
                        z9 = false;
                    }
                    cipher.update(byteBuffer, (ByteBuffer) objMo13350k);
                    ((ByteBuffer) objMo13350k).flip();
                    AbstractC11134je.m20431a(c6845c, (ByteBuffer) objMo13350k);
                    byteBuffer.compact();
                }
                byteBuffer.hasRemaining();
                ((ByteBuffer) objMo13350k).hasRemaining();
                int outputSize = cipher.getOutputSize(0);
                if (outputSize != 0) {
                    if (outputSize > ((ByteBuffer) objMo13350k).capacity()) {
                        byte[] bArrDoFinal = cipher.doFinal();
                        AbstractC6405j.m14277e(bArrDoFinal, "cipher.doFinal()");
                        AbstractC11153ke.m20446a(c6845c, bArrDoFinal, 0, bArrDoFinal.length);
                    } else {
                        ((ByteBuffer) objMo13350k).clear();
                        cipher.doFinal(AbstractC12086b.f46006a, (ByteBuffer) objMo13350k);
                        ((ByteBuffer) objMo13350k).flip();
                        if (((ByteBuffer) objMo13350k).hasRemaining()) {
                            AbstractC11134je.m20431a(c6845c, (ByteBuffer) objMo13350k);
                        } else {
                            byte[] bArrDoFinal2 = cipher.doFinal();
                            AbstractC6405j.m14277e(bArrDoFinal2, "cipher.doFinal()");
                            AbstractC11153ke.m20446a(c6845c, bArrDoFinal2, 0, bArrDoFinal2.length);
                        }
                    }
                }
                C6846d c6846dM15032r = c6845c.m15032r();
                AbstractC5734a.f26009a.mo13349R(byteBuffer);
                if (z9) {
                    c7646c.mo13349R(objMo13350k);
                }
                return c6846dM15032r;
            } catch (Throwable th2) {
                c6845c.close();
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC5734a.f26009a.mo13349R(byteBuffer);
            if (z9) {
                c7646c.mo13349R(objMo13350k);
            }
            throw th3;
        }
    }
}
