package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.protobuf.y9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2051y9 {

    /* JADX INFO: renamed from: a */
    public C2063z9 f8324a = new C2063z9();

    /* JADX INFO: renamed from: a */
    public final C2063z9 m4763a() {
        C2063z9 c2063z9 = new C2063z9();
        if (this.f8324a.f8355a == null) {
            c2063z9.f8355a = Collections.EMPTY_LIST;
        } else {
            c2063z9.f8355a = Collections.unmodifiableList(new ArrayList(this.f8324a.f8355a));
        }
        if (this.f8324a.f8356b == null) {
            c2063z9.f8356b = Collections.EMPTY_LIST;
        } else {
            c2063z9.f8356b = Collections.unmodifiableList(new ArrayList(this.f8324a.f8356b));
        }
        if (this.f8324a.f8357c == null) {
            c2063z9.f8357c = Collections.EMPTY_LIST;
        } else {
            c2063z9.f8357c = Collections.unmodifiableList(new ArrayList(this.f8324a.f8357c));
        }
        if (this.f8324a.f8358d == null) {
            c2063z9.f8358d = Collections.EMPTY_LIST;
        } else {
            c2063z9.f8358d = Collections.unmodifiableList(new ArrayList(this.f8324a.f8358d));
        }
        if (this.f8324a.f8359e == null) {
            c2063z9.f8359e = Collections.EMPTY_LIST;
            return c2063z9;
        }
        c2063z9.f8359e = Collections.unmodifiableList(new ArrayList(this.f8324a.f8359e));
        return c2063z9;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2051y9 clone() {
        C2063z9 c2063z9 = new C2063z9();
        if (this.f8324a.f8355a == null) {
            c2063z9.f8355a = null;
        } else {
            c2063z9.f8355a = new ArrayList(this.f8324a.f8355a);
        }
        if (this.f8324a.f8356b == null) {
            c2063z9.f8356b = null;
        } else {
            c2063z9.f8356b = new ArrayList(this.f8324a.f8356b);
        }
        if (this.f8324a.f8357c == null) {
            c2063z9.f8357c = null;
        } else {
            c2063z9.f8357c = new ArrayList(this.f8324a.f8357c);
        }
        if (this.f8324a.f8358d == null) {
            c2063z9.f8358d = null;
        } else {
            c2063z9.f8358d = new ArrayList(this.f8324a.f8358d);
        }
        if (this.f8324a.f8359e == null) {
            c2063z9.f8359e = null;
        } else {
            c2063z9.f8359e = new ArrayList(this.f8324a.f8359e);
        }
        C2051y9 c2051y9 = new C2051y9();
        c2051y9.f8324a = c2063z9;
        return c2051y9;
    }

    /* JADX INFO: renamed from: c */
    public final void m4765c(C2063z9 c2063z9) {
        if (!c2063z9.f8355a.isEmpty()) {
            C2063z9 c2063z10 = this.f8324a;
            if (c2063z10.f8355a == null) {
                c2063z10.f8355a = new ArrayList();
            }
            this.f8324a.f8355a.addAll(c2063z9.f8355a);
        }
        if (!c2063z9.f8356b.isEmpty()) {
            C2063z9 c2063z11 = this.f8324a;
            if (c2063z11.f8356b == null) {
                c2063z11.f8356b = new ArrayList();
            }
            this.f8324a.f8356b.addAll(c2063z9.f8356b);
        }
        if (!c2063z9.f8357c.isEmpty()) {
            C2063z9 c2063z12 = this.f8324a;
            if (c2063z12.f8357c == null) {
                c2063z12.f8357c = new ArrayList();
            }
            this.f8324a.f8357c.addAll(c2063z9.f8357c);
        }
        if (!c2063z9.f8358d.isEmpty()) {
            C2063z9 c2063z13 = this.f8324a;
            if (c2063z13.f8358d == null) {
                c2063z13.f8358d = new ArrayList();
            }
            this.f8324a.f8358d.addAll(c2063z9.f8358d);
        }
        if (c2063z9.f8359e.isEmpty()) {
            return;
        }
        C2063z9 c2063z14 = this.f8324a;
        if (c2063z14.f8359e == null) {
            c2063z14.f8359e = new ArrayList();
        }
        this.f8324a.f8359e.addAll(c2063z9.f8359e);
    }
}
