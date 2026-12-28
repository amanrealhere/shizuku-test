package p310n;

import android.content.Context;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p385q3.AbstractC8502c;
import p385q3.EnumC8501b;
import p522w9.AbstractC11411yc;
import p522w9.AbstractC11432zf;
import p545x9.AbstractC11662a8;
import p545x9.AbstractC11782k8;

/* JADX INFO: renamed from: n.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7424a extends AbstractC11432zf {

    /* JADX INFO: renamed from: a */
    public final C7427d f31061a;

    /* JADX INFO: renamed from: b */
    public final C7427d f31062b;

    public C7424a(C7427d c7427d, C7427d c7427d2) {
        this.f31061a = c7427d;
        this.f31062b = c7427d2;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m15949a(Context context) {
        boolean zM20949a;
        AbstractC6405j.m14278f(context, "context");
        EnumC8501b version = EnumC8501b.ONEUI_8_0;
        int i11 = AbstractC8502c.f36017a;
        AbstractC6405j.m14278f(version, "version");
        if (AbstractC8502c.f36017a >= version.m17610a()) {
            zM20949a = (AbstractC11411yc.m20681b(context).getFlags() & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0;
        } else {
            zM20949a = AbstractC11662a8.m20949a(context.getResources().getConfiguration());
        }
        return Integer.valueOf((zM20949a || !AbstractC11782k8.m21092d(context)) ? this.f31061a.mo15950a(context).intValue() : this.f31062b.mo15950a(context).intValue());
    }
}
