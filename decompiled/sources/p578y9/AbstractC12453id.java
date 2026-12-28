package p578y9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.id */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12453id {
    /* JADX INFO: renamed from: a */
    public static final String m21966a(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        int i11 = reader.read(cArr);
        while (i11 >= 0) {
            stringWriter.write(cArr, 0, i11);
            i11 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
