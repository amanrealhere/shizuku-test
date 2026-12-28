package com.sec.spac.core.domain.model;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/TGSResponse;", "", "", "totalRequested", "I", "getTotalRequested", "()I", "totalIssued", "getTotalIssued", "", "Lkotlin/Pair;", "Lcom/sec/spac/core/domain/model/Token;", "", "ottList", "Ljava/util/List;", "a", "()Ljava/util/List;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TGSResponse {
    private final List<Pair> ottList;
    private final int totalIssued;
    private final int totalRequested;

    public TGSResponse(ArrayList arrayList, int i11, int i12) {
        this.totalRequested = i11;
        this.totalIssued = i12;
        this.ottList = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOttList() {
        return this.ottList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TGSResponse)) {
            return false;
        }
        TGSResponse tGSResponse = (TGSResponse) obj;
        return this.totalRequested == tGSResponse.totalRequested && this.totalIssued == tGSResponse.totalIssued && AbstractC6405j.m14274b(this.ottList, tGSResponse.ottList);
    }

    public final int hashCode() {
        return this.ottList.hashCode() + AbstractC2834b.m8485b(this.totalIssued, Integer.hashCode(this.totalRequested) * 31, 31);
    }

    public final String toString() {
        int i11 = this.totalRequested;
        int i12 = this.totalIssued;
        List<Pair> list = this.ottList;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("TGSResponse(totalRequested=", ", totalIssued=", ", ottList=", i11, i12);
        sbM8502s.append(list);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
