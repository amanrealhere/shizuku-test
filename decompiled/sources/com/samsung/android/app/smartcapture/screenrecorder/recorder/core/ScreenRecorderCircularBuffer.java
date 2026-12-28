package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderCircularBuffer {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer[] f14392a;

    /* JADX INFO: renamed from: b */
    public ByteOrder f14393b;

    /* JADX INFO: renamed from: c */
    public final int f14394c;

    /* JADX INFO: renamed from: d */
    public final int f14395d;

    /* JADX INFO: renamed from: e */
    public final int[] f14396e;

    /* JADX INFO: renamed from: f */
    public final long[] f14397f;

    /* JADX INFO: renamed from: g */
    public final int[] f14398g;

    /* JADX INFO: renamed from: h */
    public final int[] f14399h;

    /* JADX INFO: renamed from: i */
    public final int f14400i;

    /* JADX INFO: renamed from: j */
    public int f14401j;

    /* JADX INFO: renamed from: k */
    public int f14402k;

    public ScreenRecorderCircularBuffer(MediaFormat mediaFormat) {
        double integer;
        this.f14392a = new ByteBuffer[]{byteBufferAllocateDirect};
        int integer2 = mediaFormat.getInteger("bitrate");
        int i11 = (int) ((((long) integer2) * ((long) 7000)) / 8000);
        this.f14394c = i11;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11);
        int iCapacity = byteBufferAllocateDirect.capacity();
        this.f14394c = iCapacity;
        this.f14395d = iCapacity;
        String string = mediaFormat.getString("mime");
        if (string.contains("video")) {
            integer = mediaFormat.getInteger("frame-rate");
        } else {
            if (!string.contains("audio")) {
                throw new RuntimeException("unsupported Media format");
            }
            integer = ((double) mediaFormat.getInteger("sample-rate")) / 1024.0d;
        }
        int i12 = ((int) ((((double) iCapacity) / ((((double) integer2) / integer) / 8.0d)) + 1.0d)) * 2;
        this.f14400i = i12;
        this.f14396e = new int[i12];
        this.f14397f = new long[i12];
        this.f14398g = new int[i12];
        this.f14399h = new int[i12];
        StringBuilder sbM8502s = AbstractC2834b.m8502s("BitRate=", " buffer size=", " length=", integer2, iCapacity);
        sbM8502s.append(i12);
        Log.m7175a("ScreenRecorderCircularBuffer", sbM8502s.toString());
    }

    /* JADX INFO: renamed from: a */
    public final int m7154a() {
        int i11;
        if (m7156c()) {
            return 0;
        }
        if (m7156c()) {
            i11 = -1;
        } else {
            int i12 = this.f14401j;
            int i13 = this.f14400i;
            i11 = ((i12 + i13) - 1) % i13;
        }
        return (this.f14398g[i11] + this.f14399h[i11]) % this.f14395d;
    }

    /* JADX INFO: renamed from: b */
    public final ByteBuffer m7155b(MediaCodec.BufferInfo bufferInfo) {
        int i11 = m7156c() ? -1 : this.f14402k;
        if (m7156c()) {
            throw new RuntimeException("Can't return chunk of empty buffer");
        }
        int i12 = this.f14398g[i11];
        int i13 = this.f14394c;
        bufferInfo.flags = this.f14396e[i11];
        bufferInfo.presentationTimeUs = this.f14397f[i11];
        bufferInfo.offset = i12 % i13;
        bufferInfo.size = this.f14399h[i11];
        ByteBuffer byteBufferDuplicate = this.f14392a[i12 / i13].duplicate();
        byteBufferDuplicate.order(this.f14393b);
        byteBufferDuplicate.limit(bufferInfo.offset + bufferInfo.size);
        byteBufferDuplicate.position(bufferInfo.offset);
        return byteBufferDuplicate;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7156c() {
        return this.f14401j == this.f14402k;
    }

    /* JADX INFO: renamed from: d */
    public final void m7157d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteOrder byteOrder = this.f14393b;
        ByteBuffer[] byteBufferArr = this.f14392a;
        if (byteOrder == null) {
            this.f14393b = byteBuffer.order();
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                byteBuffer2.order(this.f14393b);
            }
        }
        if (this.f14393b != byteBuffer.order()) {
            throw new RuntimeException("Byte ordering changed");
        }
        int i11 = bufferInfo.size;
        boolean zM7156c = m7156c();
        int[] iArr = this.f14398g;
        int i12 = this.f14395d;
        int i13 = this.f14394c;
        int i14 = this.f14400i;
        if (!zM7156c) {
            if ((this.f14401j + 1) % i14 == this.f14402k) {
                return;
            }
            int iM7154a = m7154a();
            if (i11 > (m7156c() ? i12 : ((iArr[this.f14402k] + i12) - iM7154a) % i12)) {
                return;
            }
            int iM150b = AbstractC0073a.m150b(iM7154a, i13, i13, i13);
            if ((iM7154a + i11) - 1 > iM150b - 1) {
                if (i11 > (m7156c() ? i12 : ((iArr[this.f14402k] + i12) - (iM150b % i12)) % i12)) {
                    return;
                }
            }
        }
        int iM7154a2 = m7154a();
        int iM150b2 = AbstractC0073a.m150b(iM7154a2, i13, i13, i13);
        int i15 = iM150b2 - 1;
        int i16 = bufferInfo.size;
        if ((iM7154a2 + i16) - 1 > i15) {
            iM7154a2 = iM150b2 % i12;
        }
        int i17 = iM7154a2 % i13;
        int i18 = iM7154a2 / i13;
        byteBuffer.limit(bufferInfo.offset + i16);
        byteBuffer.position(bufferInfo.offset);
        byteBufferArr[i18].limit(bufferInfo.size + i17);
        byteBufferArr[i18].position(i17);
        byteBufferArr[i18].put(byteBuffer);
        int i19 = this.f14401j;
        iArr[i19] = iM7154a2;
        this.f14396e[i19] = bufferInfo.flags;
        this.f14397f[i19] = bufferInfo.presentationTimeUs;
        this.f14399h[i19] = bufferInfo.size;
        this.f14401j = (i19 + 1) % i14;
    }
}
