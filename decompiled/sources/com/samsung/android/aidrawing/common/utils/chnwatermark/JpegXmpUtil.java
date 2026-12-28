package com.samsung.android.aidrawing.common.utils.chnwatermark;

import aq.C0726b0;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9420g;
import p442s7.C9419f;
import p472u7.C10051e;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/chnwatermark/JpegXmpUtil;", "", "<init>", "()V", "Section", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class JpegXmpUtil {

    /* JADX INFO: renamed from: a */
    public static final JpegXmpUtil f8749a = new JpegXmpUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8750b;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/chnwatermark/JpegXmpUtil$Section;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Section {

        /* JADX INFO: renamed from: a */
        public int f8751a;

        /* JADX INFO: renamed from: b */
        public int f8752b;

        /* JADX INFO: renamed from: c */
        public byte[] f8753c;

        /* JADX INFO: renamed from: a */
        public final byte[] m4912a() {
            byte[] bArr = this.f8753c;
            if (bArr != null) {
                return bArr;
            }
            AbstractC6405j.m14283k("data");
            throw null;
        }
    }

    static {
        Logger.f8663a.getClass();
        f8750b = Logger.Companion.m4849a("JpegXmpUtil");
    }

    private JpegXmpUtil() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static C9419f m4906a(FileInputStream fileInputStream) {
        int length;
        ArrayList<Section> arrayListM4909d = m4909d(fileInputStream, true);
        if (arrayListM4909d != null) {
            for (Section section : arrayListM4909d) {
                if (m4907b(section.m4912a())) {
                    byte[] bArrM4912a = section.m4912a();
                    int length2 = bArrM4912a.length - 1;
                    while (true) {
                        if (length2 <= 0) {
                            length = bArrM4912a.length;
                            break;
                        }
                        if (bArrM4912a[length2] == 62 && bArrM4912a[length2 - 1] != 63) {
                            length = length2 + 1;
                            break;
                        }
                        length2--;
                    }
                    int i11 = length - 29;
                    ?? r1 = new byte[i11];
                    System.arraycopy(section.m4912a(), 29, r1, 0, i11);
                    try {
                        C0726b0 c0726b0 = AbstractC8915c.f37108a;
                        return AbstractC9420g.m18547b(r1);
                    } catch (C8914b e2) {
                        e2.printStackTrace();
                        break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4907b(byte[] bArr) {
        if (bArr.length >= 29) {
            try {
                byte[] bArr2 = new byte[29];
                System.arraycopy(bArr, 0, bArr2, 0, 29);
                Charset charsetForName = Charset.forName("UTF-8");
                AbstractC6405j.m14277e(charsetForName, "forName(...)");
                if (new String(bArr2, charsetForName).equals(Constants.XMP_HEADER)) {
                    return true;
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static List m4908c(ArrayList arrayList, C9419f c9419f) {
        if (arrayList != null) {
            if (arrayList.size() > 1) {
                try {
                    C10051e c10051e = new C10051e();
                    c10051e.m19319h();
                    c10051e.m19318g();
                    byte[] bArrM18186a = AbstractC8915c.m18186a(c9419f, c10051e);
                    AbstractC6405j.m14277e(bArrM18186a, "serializeToBuffer(...)");
                    if (bArrM18186a.length <= 65502) {
                        int length = bArrM18186a.length;
                        byte[] bArr = new byte[length + 29];
                        byte[] bytes = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
                        AbstractC6405j.m14277e(bytes, "getBytes(...)");
                        System.arraycopy(bytes, 0, bArr, 0, 29);
                        System.arraycopy(bArrM18186a, 0, bArr, 29, bArrM18186a.length);
                        Section section = new Section();
                        section.f8751a = 225;
                        section.f8752b = length + 31;
                        section.f8753c = bArr;
                        int size = arrayList.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            if (((Section) arrayList.get(i11)).f8751a == 225 && m4907b(((Section) arrayList.get(i11)).m4912a())) {
                                arrayList.set(i11, section);
                                return arrayList;
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int i12 = ((Section) arrayList.get(0)).f8751a != 225 ? 0 : 1;
                        arrayList2.addAll(arrayList.subList(0, i12));
                        arrayList2.add(section);
                        arrayList2.addAll(arrayList.subList(i12, arrayList.size()));
                        return arrayList2;
                    }
                } catch (C8914b e2) {
                    e2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m4909d(FileInputStream fileInputStream, boolean z9) {
        int i11;
        try {
            try {
                if (fileInputStream.read() == 255 && fileInputStream.read() == 216) {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i12 = fileInputStream.read();
                        if (i12 == -1) {
                            return arrayList;
                        }
                        if (i12 != 255) {
                            return null;
                        }
                        do {
                            i11 = fileInputStream.read();
                        } while (i11 == 255);
                        if (i11 == -1) {
                            return null;
                        }
                        if (i11 == 218) {
                            if (!z9) {
                                Section section = new Section();
                                section.f8751a = i11;
                                section.f8752b = -1;
                                section.f8753c = new byte[fileInputStream.available()];
                                fileInputStream.read(section.m4912a(), 0, section.m4912a().length);
                                arrayList.add(section);
                            }
                            return arrayList;
                        }
                        int i13 = fileInputStream.read();
                        int i14 = fileInputStream.read();
                        if (i13 != -1 && i14 != -1) {
                            int i15 = (i13 << 8) | i14;
                            if (!z9 || i11 == 225) {
                                Section section2 = new Section();
                                section2.f8751a = i11;
                                section2.f8752b = i15;
                                int i16 = i15 - 2;
                                section2.f8753c = new byte[i16];
                                fileInputStream.read(section2.m4912a(), 0, i16);
                                arrayList.add(section2);
                            } else {
                                fileInputStream.skip(i15 - 2);
                            }
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        } catch (IOException e2) {
            f8750b.m4852c("Could not parse file.", new Object[0]);
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4910e(FileOutputStream fileOutputStream, List list) throws IOException {
        fileOutputStream.write(ScoverState.TYPE_NFC_SMART_COVER);
        fileOutputStream.write(216);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Section section = (Section) it.next();
            fileOutputStream.write(ScoverState.TYPE_NFC_SMART_COVER);
            fileOutputStream.write(section.f8751a);
            int i11 = section.f8752b;
            if (i11 > 0) {
                int i12 = i11 >> 8;
                int i13 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
                fileOutputStream.write(i12);
                fileOutputStream.write(i13);
            }
            fileOutputStream.write(section.m4912a());
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m4911f(String str, C9419f c9419f) {
        LoggerBase loggerBase = f8750b;
        try {
            List listM4908c = m4908c(m4909d(new FileInputStream(str), false), c9419f);
            if (listM4908c == null) {
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        m4910e(fileOutputStream2, listM4908c);
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused) {
                        }
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        loggerBase.m4852c("Write file failed: ".concat(str), new Object[0]);
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e12) {
            loggerBase.m4852c("Could not read file: ".concat(str), new Object[0]);
            e12.printStackTrace();
        }
    }
}
