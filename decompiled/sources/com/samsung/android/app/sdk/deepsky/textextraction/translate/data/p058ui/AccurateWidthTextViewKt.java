package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import android.text.Layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, m14256d2 = {"getExplicitAlignment", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/ExplicitLayoutAlignment;", "Landroid/text/Layout;", "getLineExplicitAlignment", "line", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class AccurateWidthTextViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ExplicitLayoutAlignment getExplicitAlignment(Layout layout) {
        if (layout.getLineCount() == 0) {
            return ExplicitLayoutAlignment.LEFT;
        }
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList();
        Iterator it = c5479hM20600g.iterator();
        while (it.hasNext()) {
            ExplicitLayoutAlignment lineExplicitAlignment = getLineExplicitAlignment(layout, ((C5478g) it).nextInt());
            if (lineExplicitAlignment != null) {
                arrayList.add(lineExplicitAlignment);
            }
        }
        List listM15712B = AbstractC7332o.m15712B(arrayList);
        if (listM15712B.size() > 1) {
            return ExplicitLayoutAlignment.MIXED;
        }
        ExplicitLayoutAlignment explicitLayoutAlignment = (ExplicitLayoutAlignment) AbstractC7332o.m15722J(listM15712B);
        return explicitLayoutAlignment == null ? ExplicitLayoutAlignment.LEFT : explicitLayoutAlignment;
    }

    private static final ExplicitLayoutAlignment getLineExplicitAlignment(Layout layout, int i11) {
        if (i11 < 0 || i11 >= layout.getLineCount()) {
            return null;
        }
        boolean z9 = layout.getParagraphDirection(i11) == 1;
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i11);
        if (AbstractC6405j.m14274b(paragraphAlignment.name(), "ALIGN_RIGHT")) {
            return ExplicitLayoutAlignment.RIGHT;
        }
        if (AbstractC6405j.m14274b(paragraphAlignment.name(), "ALIGN_LEFT")) {
            return ExplicitLayoutAlignment.LEFT;
        }
        if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
            return ExplicitLayoutAlignment.CENTER;
        }
        if (z9 && paragraphAlignment == Layout.Alignment.ALIGN_NORMAL) {
            return ExplicitLayoutAlignment.LEFT;
        }
        if ((!z9 || paragraphAlignment != Layout.Alignment.ALIGN_OPPOSITE) && paragraphAlignment != Layout.Alignment.ALIGN_NORMAL) {
            return ExplicitLayoutAlignment.LEFT;
        }
        return ExplicitLayoutAlignment.RIGHT;
    }
}
