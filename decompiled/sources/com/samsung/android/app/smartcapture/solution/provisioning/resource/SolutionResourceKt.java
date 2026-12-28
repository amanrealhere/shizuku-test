package com.samsung.android.app.smartcapture.solution.provisioning.resource;

import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control.ScspRequest;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"solution_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class SolutionResourceKt {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m8022a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SolutionResource solutionResource = (SolutionResource) it.next();
            arrayList2.add(new ScspRequest(solutionResource.m8021g(), solutionResource.m8016a(), solutionResource.m8020f(), solutionResource.m8018d(), solutionResource.m8019e(), solutionResource.getFileName()));
        }
        return arrayList2;
    }
}
