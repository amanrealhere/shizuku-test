package com.sec.spac.shaded.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.s0 */
/* JADX INFO: loaded from: classes2.dex */
public class C3499s0 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f19275a;

    /* JADX INFO: renamed from: a */
    public static C3499s0 m10731a() {
        return new C3499s0("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: b */
    public static C3499s0 m10732b() {
        return new C3499s0("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: c */
    public static C3495r0 m10733c() {
        return new C3495r0("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: d */
    public static C3499s0 m10734d() {
        return new C3499s0("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static C3499s0 m10735e() {
        return new C3499s0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static C3499s0 m10736f() {
        return new C3499s0("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: g */
    public static C3499s0 m10737g() {
        return new C3499s0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
