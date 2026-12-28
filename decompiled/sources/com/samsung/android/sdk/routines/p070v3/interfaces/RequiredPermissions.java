package com.samsung.android.sdk.routines.p070v3.interfaces;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class RequiredPermissions {

    /* JADX INFO: renamed from: a */
    public final Set f18015a;

    /* JADX INFO: renamed from: b */
    public final Set f18016b;

    public RequiredPermissions(Set<String> declaredPermissions, Set<String> executionPermissions) {
        this.f18015a = Collections.unmodifiableSet(new LinkedHashSet(declaredPermissions));
        this.f18016b = Collections.unmodifiableSet(new LinkedHashSet(executionPermissions));
    }

    public Set<String> getDeclaredPermissions() {
        return this.f18015a;
    }

    public Set<String> getExecutionPermissions() {
        return this.f18016b;
    }
}
