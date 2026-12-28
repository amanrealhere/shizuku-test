package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p559xq.C12077q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Trace;", "", "Lxq/q;", "userManager", "Lxq/q;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class Trace {
    private final C12077q userManager;

    public Trace(C12077q userManager) {
        AbstractC6405j.m14278f(userManager, "userManager");
        this.userManager = userManager;
    }

    /* JADX INFO: renamed from: a */
    public final String m10316a() {
        return this.userManager.m21509a();
    }
}
