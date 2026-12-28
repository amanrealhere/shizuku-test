package androidx.compose.p017ui.graphics;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p135f1.InterfaceC4519l;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7058k0;
import p299m1.AbstractC7070v;
import p299m1.InterfaceC7052h0;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0299a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4519l m780a(InterfaceC4519l interfaceC4519l, float f11, float f12, InterfaceC7052h0 interfaceC7052h0, boolean z9, int i11) {
        float f13 = (i11 & 32) != 0 ? 0.0f : f11;
        float f14 = (i11 & 256) != 0 ? 0.0f : f12;
        long j11 = AbstractC7058k0.f30200a;
        InterfaceC7052h0 interfaceC7052h1 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? AbstractC7044d0.f30154a : interfaceC7052h0;
        boolean z11 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? false : z9;
        long j12 = AbstractC7070v.f30218a;
        return interfaceC4519l.mo11932d(new GraphicsLayerElement(1.0f, f13, f14, j11, interfaceC7052h1, z11, j12, j12));
    }
}
