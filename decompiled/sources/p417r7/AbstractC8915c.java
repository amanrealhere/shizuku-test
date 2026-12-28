package p417r7;

import aq.C0726b0;
import com.adobe.internal.xmp.XMPMeta;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.regex.Pattern;
import l00.C6501n0;
import p442s7.C9419f;
import p472u7.C10051e;
import p545x9.AbstractC11890t8;

/* JADX INFO: renamed from: r7.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8915c {

    /* JADX INFO: renamed from: a */
    public static final C0726b0 f37108a;

    /* JADX INFO: renamed from: b */
    public static C6501n0 f37109b;

    static {
        C0726b0 c0726b0 = new C0726b0(28);
        c0726b0.f3519b = new HashMap();
        c0726b0.f3520c = new HashMap();
        c0726b0.f3521d = new HashMap();
        c0726b0.f3522e = Pattern.compile("[/*?\\[\\]]");
        try {
            c0726b0.m2255h0();
            c0726b0.m2253g0();
            f37108a = c0726b0;
            f37109b = null;
        } catch (C8914b unused) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18186a(XMPMeta xMPMeta, C10051e c10051e) {
        if (!(xMPMeta instanceof C9419f)) {
            throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
        AbstractC11890t8.m21288a((C9419f) xMPMeta, byteArrayOutputStream, c10051e);
        return byteArrayOutputStream.toByteArray();
    }
}
