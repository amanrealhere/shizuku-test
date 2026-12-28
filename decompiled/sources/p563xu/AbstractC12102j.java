package p563xu;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import g10.C5019d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p534wx.C11561i;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12399fd;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12435hd;
import p578y9.AbstractC12453id;

/* JADX INFO: renamed from: xu.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12102j extends AbstractC12435hd {
    /* JADX INFO: renamed from: a */
    public static void m21531a(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new C12093a(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new C12093a(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C0374l(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC12399fd.m21914a(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(fileInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21532b(File file) {
        AbstractC6405j.m14278f(file, "<this>");
        EnumC12101i direction = EnumC12101i.BOTTOM_UP;
        AbstractC6405j.m14278f(direction, "direction");
        C12099g c12099g = new C12099g(new C11561i(file, direction));
        while (true) {
            boolean z9 = true;
            while (c12099g.hasNext()) {
                File file2 = (File) c12099g.next();
                if (file2.delete() || !file2.exists()) {
                    if (z9) {
                    }
                }
                z9 = false;
            }
            return z9;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m21533c(File file) {
        AbstractC6405j.m14278f(file, "<this>");
        String name = file.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        return AbstractC12165o.m21665T('.', name, "");
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m21534d(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i11 = (int) length;
            byte[] bArrCopyOf = new byte[i11];
            int i12 = i11;
            int i13 = 0;
            while (i12 > 0) {
                int i14 = fileInputStream.read(bArrCopyOf, i13, i12);
                if (i14 < 0) {
                    break;
                }
                i12 -= i14;
                i13 += i14;
            }
            if (i12 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i13);
                AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
            } else {
                int i15 = fileInputStream.read();
                if (i15 != -1) {
                    C5019d c5019d = new C5019d(8193);
                    c5019d.write(i15);
                    AbstractC12399fd.m21914a(fileInputStream, c5019d);
                    int size = c5019d.size() + i11;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM12445j = c5019d.m12445j();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
                    AbstractC7329l.m15693j(bArrM12445j, i11, 0, bArrCopyOf, c5019d.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m21535e(File file) throws IOException {
        Charset charset = AbstractC12151a.f46090a;
        AbstractC6405j.m14278f(file, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM21966a = AbstractC12453id.m21966a(inputStreamReader);
            inputStreamReader.close();
            return strM21966a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m21536f(File file, byte[] array) throws IOException {
        AbstractC6405j.m14278f(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m21537g(File file, String str) throws IOException {
        Charset charset = AbstractC12151a.f46090a;
        AbstractC6405j.m14278f(file, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m21538h(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m21538h(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        AbstractC6405j.m14275c(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(SpenSettingSelectionInfo.FIND_TYPE_PAINTING * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        AbstractC6405j.m14277e(byteBufferAllocate, "allocate(...)");
        int i11 = 0;
        int i12 = 0;
        while (i11 < str.length()) {
            int iMin = Math.min(8192 - i12, str.length() - i11);
            int i13 = i11 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            AbstractC6405j.m14277e(cArrArray, "array(...)");
            str.getChars(i11, i13, cArrArray, i12);
            charBufferAllocate.limit(iMin + i12);
            i12 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i13 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i12 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i11 = i13;
        }
    }
}
