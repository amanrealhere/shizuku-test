package com.samsung.android.vexfwk.sdk.common;

import android.view.Surface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R9\u0010\t\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u009c\u0001\u0010\u0012\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052B\u0010\r\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;", "", "<init>", "()V", "", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;", "Lkotlin/coroutines/Continuation;", "", "sessions", "Ljava/util/List;", "getSessions", "()Ljava/util/List;", "value", "getSession", "()Lkotlin/jvm/functions/Function2;", "setSession", "(Lkotlin/jvm/functions/Function2;)V", "session", "BufferStream", "SurfaceStream", "Session", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperConfiguration {
    private final List<Function2> sessions = new ArrayList();

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;", "", "id", "", "type", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "usage", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "<init>", "(Ljava/lang/Integer;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "setType", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamType;)V", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "setUsage", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;", "equals", "", "other", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BufferStream {
        private Integer id;
        private VexFwkStreamType type;
        private VexFwkStreamUsage usage;

        public BufferStream() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ BufferStream copy$default(BufferStream bufferStream, Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                num = bufferStream.id;
            }
            if ((i11 & 2) != 0) {
                vexFwkStreamType = bufferStream.type;
            }
            if ((i11 & 4) != 0) {
                vexFwkStreamUsage = bufferStream.usage;
            }
            return bufferStream.copy(num, vexFwkStreamType, vexFwkStreamUsage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VexFwkStreamType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        public final BufferStream copy(Integer id2, VexFwkStreamType type, VexFwkStreamUsage usage) {
            return new BufferStream(id2, type, usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BufferStream)) {
                return false;
            }
            BufferStream bufferStream = (BufferStream) other;
            return AbstractC6405j.m14274b(this.id, bufferStream.id) && this.type == bufferStream.type && this.usage == bufferStream.usage;
        }

        public final Integer getId() {
            return this.id;
        }

        public final VexFwkStreamType getType() {
            return this.type;
        }

        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            VexFwkStreamType vexFwkStreamType = this.type;
            int iHashCode2 = (iHashCode + (vexFwkStreamType == null ? 0 : vexFwkStreamType.hashCode())) * 31;
            VexFwkStreamUsage vexFwkStreamUsage = this.usage;
            return iHashCode2 + (vexFwkStreamUsage != null ? vexFwkStreamUsage.hashCode() : 0);
        }

        public final void setId(Integer num) {
            this.id = num;
        }

        public final void setType(VexFwkStreamType vexFwkStreamType) {
            this.type = vexFwkStreamType;
        }

        public final void setUsage(VexFwkStreamUsage vexFwkStreamUsage) {
            this.usage = vexFwkStreamUsage;
        }

        public String toString() {
            return "BufferStream(id=" + this.id + ", type=" + this.type + ", usage=" + this.usage + ")";
        }

        public BufferStream(Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage) {
            this.id = num;
            this.type = vexFwkStreamType;
            this.usage = vexFwkStreamUsage;
        }

        public /* synthetic */ BufferStream(Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : vexFwkStreamType, (i11 & 4) != 0 ? null : vexFwkStreamUsage);
        }
    }

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012H\b\u0002\u0010\b\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fRb\u0010\b\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R9\u0010\u0017\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR9\u0010\u001c\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR9\u0010\u001e\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR9\u0010 \u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001aR\u009c\u0001\u0010%\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042B\u0010\"\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u009c\u0001\u0010(\u001a>\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042B\u0010\"\u001a>\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u0014R\u009c\u0001\u0010+\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042B\u0010\"\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014R\u009c\u0001\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042B\u0010\"\u001a>\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;", "", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "usecase", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "Lkotlin/coroutines/Continuation;", "", "configMetadata", "<init>", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/jvm/functions/Function2;)V", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "getUsecase", "()Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "setUsecase", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;)V", "Lkotlin/jvm/functions/Function2;", "getConfigMetadata", "()Lkotlin/jvm/functions/Function2;", "setConfigMetadata", "(Lkotlin/jvm/functions/Function2;)V", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;", "inputBufferStreams", "Ljava/util/List;", "getInputBufferStreams", "()Ljava/util/List;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$SurfaceStream;", "inputSurfaceStreams", "getInputSurfaceStreams", "outputBufferStreams", "getOutputBufferStreams", "outputSurfaceStreams", "getOutputSurfaceStreams", "value", "getInputBufferStream", "setInputBufferStream", "inputBufferStream", "getInputSurfaceStream", "setInputSurfaceStream", "inputSurfaceStream", "getOutputBufferStream", "setOutputBufferStream", "outputBufferStream", "getOutputSurfaceStream", "setOutputSurfaceStream", "outputSurfaceStream", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Session {
        private Function2 configMetadata;
        private final List<Function2> inputBufferStreams;
        private final List<Function2> inputSurfaceStreams;
        private final List<Function2> outputBufferStreams;
        private final List<Function2> outputSurfaceStreams;
        private VexFwkUsecase usecase;

        /* JADX WARN: Multi-variable type inference failed */
        public Session() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public final Function2 getConfigMetadata() {
            return this.configMetadata;
        }

        public final Function2 getInputBufferStream() {
            return (Function2) AbstractC7332o.m15729Q(this.inputBufferStreams);
        }

        public final List<Function2> getInputBufferStreams() {
            return this.inputBufferStreams;
        }

        public final Function2 getInputSurfaceStream() {
            return (Function2) AbstractC7332o.m15729Q(this.inputSurfaceStreams);
        }

        public final List<Function2> getInputSurfaceStreams() {
            return this.inputSurfaceStreams;
        }

        public final Function2 getOutputBufferStream() {
            return (Function2) AbstractC7332o.m15729Q(this.outputBufferStreams);
        }

        public final List<Function2> getOutputBufferStreams() {
            return this.outputBufferStreams;
        }

        public final Function2 getOutputSurfaceStream() {
            return (Function2) AbstractC7332o.m15729Q(this.outputSurfaceStreams);
        }

        public final List<Function2> getOutputSurfaceStreams() {
            return this.outputSurfaceStreams;
        }

        public final VexFwkUsecase getUsecase() {
            return this.usecase;
        }

        public final void setConfigMetadata(Function2 function2) {
            this.configMetadata = function2;
        }

        public final void setInputBufferStream(Function2 value) {
            AbstractC6405j.m14278f(value, "value");
            this.inputBufferStreams.add(value);
        }

        public final void setInputSurfaceStream(Function2 value) {
            AbstractC6405j.m14278f(value, "value");
            this.inputSurfaceStreams.add(value);
        }

        public final void setOutputBufferStream(Function2 value) {
            AbstractC6405j.m14278f(value, "value");
            this.outputBufferStreams.add(value);
        }

        public final void setOutputSurfaceStream(Function2 value) {
            AbstractC6405j.m14278f(value, "value");
            this.outputSurfaceStreams.add(value);
        }

        public final void setUsecase(VexFwkUsecase vexFwkUsecase) {
            this.usecase = vexFwkUsecase;
        }

        public Session(VexFwkUsecase vexFwkUsecase, Function2 function2) {
            this.usecase = vexFwkUsecase;
            this.configMetadata = function2;
            this.inputBufferStreams = new ArrayList();
            this.inputSurfaceStreams = new ArrayList();
            this.outputBufferStreams = new ArrayList();
            this.outputSurfaceStreams = new ArrayList();
        }

        public /* synthetic */ Session(VexFwkUsecase vexFwkUsecase, Function2 function2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : vexFwkUsecase, (i11 & 2) != 0 ? null : function2);
        }
    }

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003Jb\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00065"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$SurfaceStream;", "", "id", "", "type", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "usage", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "format", "surface", "Landroid/view/Surface;", "<init>", "(Ljava/lang/Integer;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/view/Surface;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "setType", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamType;)V", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "setUsage", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)V", "getWidth", "setWidth", "getHeight", "setHeight", "getFormat", "setFormat", "getSurface", "()Landroid/view/Surface;", "setSurface", "(Landroid/view/Surface;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/view/Surface;)Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$SurfaceStream;", "equals", "", "other", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SurfaceStream {
        private Integer format;
        private Integer height;
        private Integer id;
        private Surface surface;
        private VexFwkStreamType type;
        private VexFwkStreamUsage usage;
        private Integer width;

        public SurfaceStream() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public static /* synthetic */ SurfaceStream copy$default(SurfaceStream surfaceStream, Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, Integer num2, Integer num3, Integer num4, Surface surface, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                num = surfaceStream.id;
            }
            if ((i11 & 2) != 0) {
                vexFwkStreamType = surfaceStream.type;
            }
            if ((i11 & 4) != 0) {
                vexFwkStreamUsage = surfaceStream.usage;
            }
            if ((i11 & 8) != 0) {
                num2 = surfaceStream.width;
            }
            if ((i11 & 16) != 0) {
                num3 = surfaceStream.height;
            }
            if ((i11 & 32) != 0) {
                num4 = surfaceStream.format;
            }
            if ((i11 & 64) != 0) {
                surface = surfaceStream.surface;
            }
            Integer num5 = num4;
            Surface surface2 = surface;
            Integer num6 = num3;
            VexFwkStreamUsage vexFwkStreamUsage2 = vexFwkStreamUsage;
            return surfaceStream.copy(num, vexFwkStreamType, vexFwkStreamUsage2, num2, num6, num5, surface2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VexFwkStreamType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Surface getSurface() {
            return this.surface;
        }

        public final SurfaceStream copy(Integer id2, VexFwkStreamType type, VexFwkStreamUsage usage, Integer width, Integer height, Integer format, Surface surface) {
            return new SurfaceStream(id2, type, usage, width, height, format, surface);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SurfaceStream)) {
                return false;
            }
            SurfaceStream surfaceStream = (SurfaceStream) other;
            return AbstractC6405j.m14274b(this.id, surfaceStream.id) && this.type == surfaceStream.type && this.usage == surfaceStream.usage && AbstractC6405j.m14274b(this.width, surfaceStream.width) && AbstractC6405j.m14274b(this.height, surfaceStream.height) && AbstractC6405j.m14274b(this.format, surfaceStream.format) && AbstractC6405j.m14274b(this.surface, surfaceStream.surface);
        }

        public final Integer getFormat() {
            return this.format;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final Integer getId() {
            return this.id;
        }

        public final Surface getSurface() {
            return this.surface;
        }

        public final VexFwkStreamType getType() {
            return this.type;
        }

        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            VexFwkStreamType vexFwkStreamType = this.type;
            int iHashCode2 = (iHashCode + (vexFwkStreamType == null ? 0 : vexFwkStreamType.hashCode())) * 31;
            VexFwkStreamUsage vexFwkStreamUsage = this.usage;
            int iHashCode3 = (iHashCode2 + (vexFwkStreamUsage == null ? 0 : vexFwkStreamUsage.hashCode())) * 31;
            Integer num2 = this.width;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.height;
            int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.format;
            int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Surface surface = this.surface;
            return iHashCode6 + (surface != null ? surface.hashCode() : 0);
        }

        public final void setFormat(Integer num) {
            this.format = num;
        }

        public final void setHeight(Integer num) {
            this.height = num;
        }

        public final void setId(Integer num) {
            this.id = num;
        }

        public final void setSurface(Surface surface) {
            this.surface = surface;
        }

        public final void setType(VexFwkStreamType vexFwkStreamType) {
            this.type = vexFwkStreamType;
        }

        public final void setUsage(VexFwkStreamUsage vexFwkStreamUsage) {
            this.usage = vexFwkStreamUsage;
        }

        public final void setWidth(Integer num) {
            this.width = num;
        }

        public String toString() {
            return "SurfaceStream(id=" + this.id + ", type=" + this.type + ", usage=" + this.usage + ", width=" + this.width + ", height=" + this.height + ", format=" + this.format + ", surface=" + this.surface + ")";
        }

        public SurfaceStream(Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, Integer num2, Integer num3, Integer num4, Surface surface) {
            this.id = num;
            this.type = vexFwkStreamType;
            this.usage = vexFwkStreamUsage;
            this.width = num2;
            this.height = num3;
            this.format = num4;
            this.surface = surface;
        }

        public /* synthetic */ SurfaceStream(Integer num, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, Integer num2, Integer num3, Integer num4, Surface surface, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : vexFwkStreamType, (i11 & 4) != 0 ? null : vexFwkStreamUsage, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : num3, (i11 & 32) != 0 ? null : num4, (i11 & 64) != 0 ? null : surface);
        }
    }

    public final Function2 getSession() {
        return (Function2) AbstractC7332o.m15729Q(this.sessions);
    }

    public final List<Function2> getSessions() {
        return this.sessions;
    }

    public final void setSession(Function2 value) {
        AbstractC6405j.m14278f(value, "value");
        this.sessions.add(value);
    }
}
