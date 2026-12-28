package a20;

import com.samsung.android.sdk.cover.ScoverState;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import p233j4.C6095z;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: a20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0071b extends FilterOutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f156a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f157b;

    /* JADX INFO: renamed from: c */
    public Object f158c;

    public C0071b(DataOutputStream dataOutputStream, Cipher cipher) {
        super(dataOutputStream);
        this.f158c = new byte[1];
        this.f157b = cipher;
    }

    /* JADX INFO: renamed from: a */
    public void m139a(int i11) throws IOException {
        ((OutputStream) this.f157b).write(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOException iOException;
        IOException iOException2;
        switch (this.f156a) {
            case 0:
                try {
                    byte[] bArrDoFinal = ((Cipher) this.f157b).doFinal();
                    if (bArrDoFinal != null) {
                        ((FilterOutputStream) this).out.write(bArrDoFinal);
                    }
                    iOException2 = null;
                    break;
                } catch (GeneralSecurityException e2) {
                    iOException = new C6095z(2, e2, "Error during cipher finalisation");
                    iOException2 = iOException;
                } catch (Exception e11) {
                    iOException = new IOException(AbstractC10177l0.m19440f(e11, "Error closing stream: "));
                    iOException2 = iOException;
                }
                try {
                    flush();
                    ((FilterOutputStream) this).out.close();
                    break;
                } catch (IOException e12) {
                    if (iOException2 == null) {
                        iOException2 = e12;
                    }
                }
                if (iOException2 != null) {
                    throw iOException2;
                }
                return;
            default:
                super.close();
                return;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m140d(int i11) throws IOException {
        OutputStream outputStream = (OutputStream) this.f157b;
        ByteOrder byteOrder = (ByteOrder) this.f158c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            outputStream.write(i11 & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write(i11 & ScoverState.TYPE_NFC_SMART_COVER);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m141e(short s5) throws IOException {
        OutputStream outputStream = (OutputStream) this.f157b;
        ByteOrder byteOrder = (ByteOrder) this.f158c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            outputStream.write(s5 & 255);
            outputStream.write((s5 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s5 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            outputStream.write(s5 & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f156a) {
            case 0:
                ((FilterOutputStream) this).out.flush();
                break;
            default:
                super.flush();
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i11) throws IOException {
        switch (this.f156a) {
            case 0:
                byte[] bArr = (byte[]) this.f158c;
                bArr[0] = (byte) i11;
                write(bArr, 0, 1);
                break;
            default:
                super.write(i11);
                break;
        }
    }

    public C0071b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f157b = outputStream;
        this.f158c = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f156a) {
            case 1:
                ((OutputStream) this.f157b).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        switch (this.f156a) {
            case 0:
                byte[] bArrUpdate = ((Cipher) this.f157b).update(bArr, i11, i12);
                if (bArrUpdate != null) {
                    ((FilterOutputStream) this).out.write(bArrUpdate);
                }
                break;
            default:
                ((OutputStream) this.f157b).write(bArr, i11, i12);
                break;
        }
    }
}
