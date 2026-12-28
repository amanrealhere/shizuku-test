package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C0354e0 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f1629a;

    /* JADX INFO: renamed from: a */
    public static C0354e0 m918a() {
        return new C0354e0("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static C0351d0 m919b() {
        return new C0351d0("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static C0354e0 m920c() {
        return new C0354e0("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C0354e0 m921d() {
        return new C0354e0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static C0354e0 m922e() {
        return new C0354e0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
