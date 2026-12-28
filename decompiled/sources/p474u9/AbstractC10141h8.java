package p474u9;

import android.view.View;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p079d0.C3640f;
import p081d2.C3814x1;
import p138f4.C4562a;
import p534wx.AbstractC11565m;
import p534wx.C11563k;

/* JADX INFO: renamed from: u9.h8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10141h8 {
    /* JADX INFO: renamed from: a */
    public static final void m19387a(View view) {
        AbstractC6405j.m14278f(view, "<this>");
        C11563k c11563kM20820a = AbstractC11565m.m20820a(new C3640f(view, null, 1));
        while (c11563kM20820a.hasNext()) {
            ArrayList arrayList = m19388b((View) c11563kM20820a.next()).f22457a;
            for (int iM15778h = AbstractC7333p.m15778h(arrayList); -1 < iM15778h; iM15778h--) {
                ((C3814x1) arrayList.get(iM15778h)).f20296a.m11009c();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C4562a m19388b(View view) {
        C4562a c4562a = (C4562a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c4562a != null) {
            return c4562a;
        }
        C4562a c4562a2 = new C4562a();
        view.setTag(R.id.pooling_container_listener_holder_tag, c4562a2);
        return c4562a2;
    }
}
