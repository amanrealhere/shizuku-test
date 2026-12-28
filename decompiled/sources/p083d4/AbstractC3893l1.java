package p083d4;

import android.view.WindowInsets;

/* JADX INFO: renamed from: d4.l1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3893l1 {
    /* JADX INFO: renamed from: a */
    public static int m11304a(int i11) {
        int iStatusBars;
        int i12 = 0;
        for (int i13 = 1; i13 <= 512; i13 <<= 1) {
            if ((i11 & i13) != 0) {
                if (i13 == 1) {
                    iStatusBars = WindowInsets.Type.statusBars();
                } else if (i13 == 2) {
                    iStatusBars = WindowInsets.Type.navigationBars();
                } else if (i13 == 4) {
                    iStatusBars = WindowInsets.Type.captionBar();
                } else if (i13 == 8) {
                    iStatusBars = WindowInsets.Type.ime();
                } else if (i13 == 16) {
                    iStatusBars = WindowInsets.Type.systemGestures();
                } else if (i13 == 32) {
                    iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                } else if (i13 == 64) {
                    iStatusBars = WindowInsets.Type.tappableElement();
                } else if (i13 == 128) {
                    iStatusBars = WindowInsets.Type.displayCutout();
                } else if (i13 == 512) {
                    iStatusBars = WindowInsets.Type.systemOverlays();
                }
                i12 |= iStatusBars;
            }
        }
        return i12;
    }
}
