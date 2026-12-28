package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ChoreographerFrameCallbackC3094b;
import java.util.Collections;
import java.util.List;
import p235j6.InterfaceC6106b;
import p321nd.C7539a;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC6106b {
    @Override // p235j6.InterfaceC6106b
    /* JADX INFO: renamed from: a */
    public final List mo1244a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p235j6.InterfaceC6106b
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC3094b(this, context.getApplicationContext()));
        return new C7539a(12);
    }
}
