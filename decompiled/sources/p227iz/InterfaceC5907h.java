package p227iz;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: iz.h */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5907h extends InterfaceC5922w, WritableByteChannel {
    /* JADX INFO: renamed from: A */
    InterfaceC5907h mo13504A(C5909j c5909j);

    /* JADX INFO: renamed from: C */
    InterfaceC5907h mo13505C(String str);

    /* JADX INFO: renamed from: G */
    InterfaceC5907h mo13508G(long j11);

    /* JADX INFO: renamed from: Z */
    InterfaceC5907h mo13522Z(long j11);

    /* JADX INFO: renamed from: b */
    C5906g mo13525b();

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    void flush();

    InterfaceC5907h write(byte[] bArr);

    InterfaceC5907h writeByte(int i11);

    InterfaceC5907h writeInt(int i11);

    InterfaceC5907h writeShort(int i11);

    /* JADX INFO: renamed from: z */
    InterfaceC5907h mo13542z(int i11, byte[] bArr);
}
