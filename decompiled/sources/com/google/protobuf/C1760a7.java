package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.a7 */
/* JADX INFO: loaded from: classes.dex */
public class C1760a7 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f7420a;

    /* JADX INFO: renamed from: a */
    public static C1760a7 m3911a() {
        return new C1760a7("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: b */
    public static C1760a7 m3912b() {
        return new C1760a7("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: c */
    public static C1760a7 m3913c() {
        return new C1760a7("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    public static C2060z6 m3914d() {
        return new C2060z6("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: e */
    public static C1760a7 m3915e() {
        return new C1760a7("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: f */
    public static C1760a7 m3916f() {
        return new C1760a7("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: g */
    public static C1760a7 m3917g() {
        return new C1760a7("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: h */
    public static C1760a7 m3918h() {
        return new C1760a7("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: i */
    public final IOException m3919i() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }
}
