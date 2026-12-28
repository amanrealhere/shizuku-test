package p108e0;

import androidx.compose.foundation.gestures.DraggableElement;
import kotlin.jvm.functions.Function3;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p382q0.C8418m2;

/* JADX INFO: renamed from: e0.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4103d0 {

    /* JADX INFO: renamed from: a */
    public static final C4100c0 f21023a = new C4100c0(3, null, 0);

    /* JADX INFO: renamed from: b */
    public static final C4100c0 f21024b = new C4100c0(3, null, 1);

    /* JADX INFO: renamed from: a */
    public static InterfaceC4519l m11544a(C8418m2 c8418m2, EnumC4118i0 enumC4118i0, boolean z9, C4462i c4462i, boolean z11, Function3 function3, boolean z12, int i11) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        boolean z13 = z9;
        if ((i11 & 8) != 0) {
            c4462i = null;
        }
        return new DraggableElement(c8418m2, enumC4118i0, z13, c4462i, (i11 & 16) != 0 ? false : z11, f21023a, function3, (i11 & 128) != 0 ? false : z12);
    }
}
