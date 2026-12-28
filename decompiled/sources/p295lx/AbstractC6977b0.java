package p295lx;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.Iterator;
import mu.AbstractC7332o;
import p360ox.InterfaceC8064f;
import p360ox.InterfaceC8065g;
import p533ww.C11539k;
import sv.InterfaceC9536b;

/* JADX INFO: renamed from: lx.b0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6977b0 extends AbstractC6978b1 implements InterfaceC8064f, InterfaceC8065g {
    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6977b0 mo14021u0(boolean z9);

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6977b0 mo14016A0(C6993i0 c6993i0);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", C11539k.f44597e.m20798x((InterfaceC9536b) it.next(), null), "] "};
            for (int i11 = 0; i11 < 3; i11++) {
                sb2.append(strArr[i11]);
            }
        }
        sb2.append(mo15168i0());
        if (!mo15166R().isEmpty()) {
            AbstractC7332o.m15726N(mo15166R(), sb2, ArcCommonLog.TAG_COMMA, "<", ">", null, 112);
        }
        if (mo15124k0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
