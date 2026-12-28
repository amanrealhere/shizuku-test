package p545x9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import p410qz.C8738b;
import p417r7.C8914b;
import p442s7.C9419f;
import p442s7.C9425l;
import p472u7.C10051e;

/* JADX INFO: renamed from: x9.t8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11890t8 {
    /* JADX INFO: renamed from: a */
    public static void m21288a(C9419f c9419f, ByteArrayOutputStream byteArrayOutputStream, C10051e c10051e) {
        if (c10051e.m19313c(SpenSettingSelectionInfo.FIND_TYPE_PAINTING)) {
            c9419f.f38794a.m18568s();
        }
        C9425l c9425l = new C9425l();
        c9425l.f38819e = 1;
        try {
            c9425l.f38816b = new C8738b(byteArrayOutputStream);
            c9425l.f38817c = new OutputStreamWriter(c9425l.f38816b, c10051e.m19317f());
            c9425l.f38815a = c9419f;
            c9425l.f38818d = c10051e;
            c9425l.f38820f = c10051e.f41091b;
            c9425l.f38817c = new OutputStreamWriter(c9425l.f38816b, c10051e.m19317f());
            c9425l.m18575d();
            String strM18579h = c9425l.m18579h();
            c9425l.f38817c.flush();
            c9425l.m18573a(strM18579h.length());
            c9425l.m18584m(strM18579h);
            c9425l.f38817c.flush();
            c9425l.f38816b.close();
        } catch (IOException unused) {
            throw new C8914b("Error writing to the OutputStream", 0);
        }
    }
}
