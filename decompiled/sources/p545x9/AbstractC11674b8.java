package p545x9;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import p040c0.C1308v0;
import p417r7.C8914b;

/* JADX INFO: renamed from: x9.b8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11674b8 {
    /* JADX INFO: renamed from: a */
    public static String m20959a(int i11) throws C8914b {
        if (i11 <= 0) {
            if (i11 == -1) {
                return "Directory[last()]";
            }
            throw new C8914b("Array index must be larger than zero", Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER);
        }
        return "Directory[" + i11 + ']';
    }

    /* JADX INFO: renamed from: b */
    public static String m20960b(String str) throws C8914b {
        if (str.length() == 0) {
            throw new C8914b("Empty f name", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        C1308v0 c1308v0M21222a = AbstractC11867r9.m21222a("http://ns.google.com/photos/1.0/container/item/", str);
        if (c1308v0M21222a.f5413b.size() != 2) {
            throw new C8914b("The field name must be simple", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        return "/" + c1308v0M21222a.m3031d(1).f40131a;
    }
}
