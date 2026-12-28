package p404qs;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import io.ktor.utils.p222io.internal.C5761f;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: qs.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8693g {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7650g f36515a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        f36515a = property != null ? Boolean.parseBoolean(property) : false ? new C5761f(1) : new C8692f(SpenSettingSelectionInfo.FIND_TYPE_WEB);
    }
}
