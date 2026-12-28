package com.samsung.android.spen.pen.recogengine;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.SpenObjectStroke;
import com.samsung.android.spen.pen.plugin.interfaces.SpenRecognizerResultContainerInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\rJ\u0010\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u001a\u0010\u0016\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010\u001c\u001a\u00020\fJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0016\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!J\u000e\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010-J\u0010\u0010.\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010-J\r\u0010/\u001a\u00020\u0003H\u0000¢\u0006\u0002\b0J\u0006\u00101\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u00063"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenRecognizer;", "", "coreImpl", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;", "<init>", "(Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;)V", "context", "Landroid/content/Context;", "createPluginObject", "", "(Landroid/content/Context;Z)V", "bridgeMarker", "", "(Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;Lkotlin/Unit;)V", "resourceProviderImpl", "Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider;", "value", "resourceProvider", "getResourceProvider", "()Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider;", "setResourceProvider", "(Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider;)V", "addStroke", "stroke", "Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "xdata", "", "ydata", "clearStrokes", "recognize", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultContainerInterface;", "setDisplayMetrics", "xDpi", "", "yDpi", "setRecognizerType", "type", "Lcom/samsung/android/spen/pen/recogengine/SpenRecognizer$RecognizerType;", "createResourceProvider", ImageConst.ImageUpscaleConst.KEY_ENGINE_TYPE, "Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$EngineType;", "resourceType", "Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$ResourceType;", "setAnalyzerData", "data", "", "setLineSplitterData", "getCoreRecognizer", "getCoreRecognizer$SPenApi_release", ExtensionConst.VALUE_SCS_OP_CLOSE, "RecognizerType", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenRecognizer {
    private final ICoreSpenRecognizer coreImpl;
    private SpenResourceProvider resourceProviderImpl;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenRecognizer$RecognizerType;", "", "<init>", "(Ljava/lang/String;I)V", "DOCUMENT", "SHAPE", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RecognizerType {
        DOCUMENT,
        SHAPE;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public SpenRecognizer(Context context) {
        this(context, false, 2, (DefaultConstructorMarker) null);
    }

    private final void setResourceProvider(SpenResourceProvider spenResourceProvider) {
        this.resourceProviderImpl = spenResourceProvider;
    }

    public final void addStroke(SpenObjectStroke stroke) {
        this.coreImpl.addStroke(stroke);
    }

    public final void clearStrokes() {
        this.coreImpl.clearStrokes();
    }

    public final void close() {
        this.coreImpl.close();
        setResourceProvider(null);
    }

    public final void createResourceProvider(SpenResourceProvider.EngineType engineType, SpenResourceProvider.ResourceType resourceType) {
        AbstractC6405j.m14278f(engineType, "engineType");
        AbstractC6405j.m14278f(resourceType, "resourceType");
        this.coreImpl.createResourceProvider(engineType, resourceType);
        ICoreSpenResourceProvider resourceProvider = this.coreImpl.getResourceProvider();
        setResourceProvider(resourceProvider != null ? new SpenResourceProvider(resourceProvider) : null);
    }

    /* JADX INFO: renamed from: getCoreRecognizer$SPenApi_release, reason: from getter */
    public final ICoreSpenRecognizer getCoreImpl() {
        return this.coreImpl;
    }

    public final SpenResourceProvider getResourceProvider() {
        SpenResourceProvider spenResourceProvider = this.resourceProviderImpl;
        if (spenResourceProvider != null) {
            return spenResourceProvider;
        }
        ICoreSpenResourceProvider resourceProvider = this.coreImpl.getResourceProvider();
        if (resourceProvider == null) {
            return null;
        }
        SpenResourceProvider spenResourceProvider2 = new SpenResourceProvider(resourceProvider);
        this.resourceProviderImpl = spenResourceProvider2;
        return spenResourceProvider2;
    }

    public final SpenRecognizerResultContainerInterface recognize() {
        return this.coreImpl.recognize();
    }

    public final void setAnalyzerData(byte[] data) {
        this.coreImpl.setAnalyzerData(data);
    }

    public final void setDisplayMetrics(float xDpi, float yDpi) {
        this.coreImpl.setDisplayMetrics(xDpi, yDpi);
    }

    public final void setLineSplitterData(byte[] data) {
        this.coreImpl.setLineSplitterData(data);
    }

    public final void setRecognizerType(RecognizerType type) {
        AbstractC6405j.m14278f(type, "type");
        this.coreImpl.setRecognizerType(type);
    }

    private SpenRecognizer(ICoreSpenRecognizer iCoreSpenRecognizer) {
        this.coreImpl = iCoreSpenRecognizer;
    }

    public final void addStroke(float[] xdata, float[] ydata) {
        this.coreImpl.addStroke(xdata, ydata);
    }

    public /* synthetic */ SpenRecognizer(Context context, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? false : z9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenRecognizer(Context context, boolean z9) {
        if (context != null) {
            ICoreSpenRecognizer iCoreSpenRecognizerCreateSpenRecognizer = SpenLoader.INSTANCE.createSpenRecognizer(context, z9);
            if (iCoreSpenRecognizerCreateSpenRecognizer != null) {
                this(iCoreSpenRecognizerCreateSpenRecognizer);
                return;
            }
            throw new IllegalStateException("Recognizer core is not available");
        }
        throw new IllegalArgumentException("context is null");
    }

    public /* synthetic */ SpenRecognizer(ICoreSpenRecognizer iCoreSpenRecognizer, Unit unit, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iCoreSpenRecognizer, (i11 & 2) != 0 ? Unit.f28134a : unit);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenRecognizer(ICoreSpenRecognizer coreImpl, Unit bridgeMarker) {
        this(coreImpl);
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        AbstractC6405j.m14278f(bridgeMarker, "bridgeMarker");
    }
}
