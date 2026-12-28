package p275l2;

import android.text.Layout;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: l2.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6542s {

    /* JADX INFO: renamed from: a */
    public static final Layout.Alignment f28650a;

    /* JADX INFO: renamed from: b */
    public static final Layout.Alignment f28651b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (AbstractC6405j.m14274b(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (AbstractC6405j.m14274b(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f28650a = alignment;
        f28651b = alignment2;
    }
}
