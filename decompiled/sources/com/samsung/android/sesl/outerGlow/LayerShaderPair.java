package com.samsung.android.sesl.outerGlow;

import android.graphics.RuntimeShader;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/LayerShaderPair;", "", "data", "Lcom/samsung/android/sesl/outerGlow/ShaderLayer;", "shader", "Landroid/graphics/RuntimeShader;", "(Lcom/samsung/android/sesl/outerGlow/ShaderLayer;Landroid/graphics/RuntimeShader;)V", "getData", "()Lcom/samsung/android/sesl/outerGlow/ShaderLayer;", "getShader", "()Landroid/graphics/RuntimeShader;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class LayerShaderPair {
    private final ShaderLayer data;
    private final RuntimeShader shader;

    public LayerShaderPair(ShaderLayer data, RuntimeShader runtimeShader) {
        AbstractC6405j.m14278f(data, "data");
        this.data = data;
        this.shader = runtimeShader;
    }

    public static /* synthetic */ LayerShaderPair copy$default(LayerShaderPair layerShaderPair, ShaderLayer shaderLayer, RuntimeShader runtimeShader, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            shaderLayer = layerShaderPair.data;
        }
        if ((i11 & 2) != 0) {
            runtimeShader = layerShaderPair.shader;
        }
        return layerShaderPair.copy(shaderLayer, runtimeShader);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShaderLayer getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RuntimeShader getShader() {
        return this.shader;
    }

    public final LayerShaderPair copy(ShaderLayer data, RuntimeShader shader) {
        AbstractC6405j.m14278f(data, "data");
        return new LayerShaderPair(data, shader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayerShaderPair)) {
            return false;
        }
        LayerShaderPair layerShaderPair = (LayerShaderPair) other;
        return AbstractC6405j.m14274b(this.data, layerShaderPair.data) && AbstractC6405j.m14274b(this.shader, layerShaderPair.shader);
    }

    public final ShaderLayer getData() {
        return this.data;
    }

    public final RuntimeShader getShader() {
        return this.shader;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        RuntimeShader runtimeShader = this.shader;
        return iHashCode + (runtimeShader == null ? 0 : runtimeShader.hashCode());
    }

    public String toString() {
        return "LayerShaderPair(data=" + this.data + ", shader=" + this.shader + ")";
    }

    public /* synthetic */ LayerShaderPair(ShaderLayer shaderLayer, RuntimeShader runtimeShader, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(shaderLayer, (i11 & 2) != 0 ? null : runtimeShader);
    }
}
