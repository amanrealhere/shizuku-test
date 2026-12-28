package p580yb;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import p341ob.C7839c;
import p341ob.C7842f;
import p341ob.C7844h;
import p372pb.C8215c;
import p421rb.C8940a;
import p474u9.C10205n6;
import q00.C8473c;

/* JADX INFO: renamed from: yb.s */
/* JADX INFO: loaded from: classes.dex */
public final class C12791s extends AbstractC12781k {

    /* JADX INFO: renamed from: r2 */
    public final C12790r f47328r2;

    public C12791s(C12767d c12767d) {
        super(c12767d);
        this.f47328r2 = (C12790r) c12767d.f47252H;
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        String strM22291q;
        C12790r c12790r = this.f47328r2;
        EnumC12789q enumC12789q = c12790r.f47323a;
        String str = c12790r.f47325c;
        if (enumC12789q != EnumC12789q.FILE) {
            C8215c c8215cCreate = this.f47292n2.create();
            c8215cCreate.getClass();
            HashMap map = c12790r.f47327e;
            C7839c c7839c = new C7839c(str);
            C7844h c7844h = new C7844h(c8215cCreate);
            c7844h.f32689j = c7839c;
            c7844h.m16594d("GET");
            c7844h.f32694o = new C8473c(AbstractC12764b0.f47207d);
            if (map != null && !map.isEmpty()) {
                C7842f c7842f = new C7842f();
                c7842f.putAll(map);
                c7844h.f32680a = c7842f;
            }
            try {
                strM22291q = m22291q(c7844h.m16592b().m16595a());
            } catch (IOException e2) {
                throw new IOException(AbstractC2834b.m8492i("Error getting subject token from metadata server: ", e2.getMessage()), e2);
            }
        } else {
            if (!Files.exists(Paths.get(str, new String[0]), LinkOption.NOFOLLOW_LINKS)) {
                throw new IOException(AbstractC2834b.m8493j("Invalid credential location. The file at ", str, " does not exist."));
            }
            try {
                strM22291q = m22291q(new FileInputStream(new File(str)));
            } catch (IOException e11) {
                throw new IOException("Error when attempting to read the subject token from the credential file.", e11);
            }
        }
        ArrayList arrayList = null;
        Collection collection = this.f47285Z;
        if (collection != null && !collection.isEmpty()) {
            arrayList = new ArrayList(collection);
        }
        return m22286o(new C10205n6(strM22291q, this.f47281Q, arrayList, this.f47280M));
    }

    @Override // p580yb.AbstractC12787o
    /* JADX INFO: renamed from: k */
    public final AbstractC12787o mo22276k(List list) {
        C12767d c12767d = new C12767d(this);
        c12767d.f47259Z = list;
        return new C12791s(c12767d);
    }

    /* JADX INFO: renamed from: q */
    public final String m22291q(InputStream inputStream) throws IOException {
        C12790r c12790r = this.f47328r2;
        EnumC12788p enumC12788p = c12790r.f47324b;
        String str = c12790r.f47326d;
        if (enumC12788p != EnumC12788p.TEXT) {
            C8940a c8940a = (C8940a) new C8473c(AbstractC12764b0.f47207d).m17586x(inputStream, StandardCharsets.UTF_8, C8940a.class);
            if (c8940a.containsKey(str)) {
                return (String) c8940a.get(str);
            }
            throw new IOException("Invalid subject token field name. No subject token was found.");
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        StringBuilder sb2 = new StringBuilder();
        char[] cArr = new char[SpenSettingSelectionInfo.FIND_TYPE_TABLE];
        while (true) {
            int i11 = bufferedReader.read(cArr);
            if (i11 == -1) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, i11);
        }
    }
}
