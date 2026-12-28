package com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline;

import com.samsung.android.ocr.MOCRResult;
import java.util.Comparator;
import kotlin.Metadata;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MocrTableDetector$clusterRows$lambda$3$$inlined$sortedBy$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC11726g0.m21021b(Float.valueOf(MocrTableDetector.m8249b(((MOCRResult.TableCell) obj).cellRect)), Float.valueOf(MocrTableDetector.m8249b(((MOCRResult.TableCell) obj2).cellRect)));
    }
}
