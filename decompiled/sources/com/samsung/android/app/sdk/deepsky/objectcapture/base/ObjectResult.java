package com.samsung.android.app.sdk.deepsky.objectcapture.base;

import android.graphics.Point;
import android.graphics.RectF;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\nJ\u001e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#J \u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#J\u0006\u0010%\u001a\u00020\u0003J\u0006\u0010&\u001a\u00020\u0000J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003JK\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\nHÖ\u0001J\t\u00100\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00061"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "", "isCaptured", "", "output", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "singleOutput", "objects", "", "errorCode", "", "solutionInfo", "", "<init>", "(ZLcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;Ljava/util/List;ILjava/lang/String;)V", "()Z", "getOutput", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "setOutput", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;)V", "getSingleOutput", "getObjects", "()Ljava/util/List;", "setObjects", "(Ljava/util/List;)V", "getErrorCode", "()I", "getSolutionInfo", "()Ljava/lang/String;", "findObjectIndexByPosition", "x", "y", "getObjectResult", WiggleAnimationConfig.KEY_POSITION, "clippingRect", "Landroid/graphics/RectF;", "getObjectByPositionOrNull", "isSingleObject", "copy", "component1", "component2", "component3", "component4", "component5", "component6", "equals", "other", "hashCode", "toString", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ObjectResult {
    private final int errorCode;
    private final boolean isCaptured;
    private List<ObjectInfo> objects;
    private ObjectInfo output;
    private final ObjectInfo singleOutput;
    private final String solutionInfo;

    public ObjectResult(boolean z9, ObjectInfo output, ObjectInfo singleOutput, List<ObjectInfo> objects, int i11, String solutionInfo) {
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(singleOutput, "singleOutput");
        AbstractC6405j.m14278f(objects, "objects");
        AbstractC6405j.m14278f(solutionInfo, "solutionInfo");
        this.isCaptured = z9;
        this.output = output;
        this.singleOutput = singleOutput;
        this.objects = objects;
        this.errorCode = i11;
        this.solutionInfo = solutionInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ObjectResult copy$default(ObjectResult objectResult, boolean z9, ObjectInfo objectInfo, ObjectInfo objectInfo2, List list, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z9 = objectResult.isCaptured;
        }
        if ((i12 & 2) != 0) {
            objectInfo = objectResult.output;
        }
        if ((i12 & 4) != 0) {
            objectInfo2 = objectResult.singleOutput;
        }
        if ((i12 & 8) != 0) {
            list = objectResult.objects;
        }
        if ((i12 & 16) != 0) {
            i11 = objectResult.errorCode;
        }
        if ((i12 & 32) != 0) {
            str = objectResult.solutionInfo;
        }
        int i13 = i11;
        String str2 = str;
        return objectResult.copy(z9, objectInfo, objectInfo2, list, i13, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCaptured() {
        return this.isCaptured;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ObjectInfo getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ObjectInfo getSingleOutput() {
        return this.singleOutput;
    }

    public final List<ObjectInfo> component4() {
        return this.objects;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSolutionInfo() {
        return this.solutionInfo;
    }

    public final ObjectResult copy(boolean isCaptured, ObjectInfo output, ObjectInfo singleOutput, List<ObjectInfo> objects, int errorCode, String solutionInfo) {
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(singleOutput, "singleOutput");
        AbstractC6405j.m14278f(objects, "objects");
        AbstractC6405j.m14278f(solutionInfo, "solutionInfo");
        return new ObjectResult(isCaptured, output, singleOutput, objects, errorCode, solutionInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObjectResult)) {
            return false;
        }
        ObjectResult objectResult = (ObjectResult) other;
        return this.isCaptured == objectResult.isCaptured && AbstractC6405j.m14274b(this.output, objectResult.output) && AbstractC6405j.m14274b(this.singleOutput, objectResult.singleOutput) && AbstractC6405j.m14274b(this.objects, objectResult.objects) && this.errorCode == objectResult.errorCode && AbstractC6405j.m14274b(this.solutionInfo, objectResult.solutionInfo);
    }

    public final int findObjectIndexByPosition(int x2, int y6) {
        Object next;
        List<ObjectInfo> list = this.objects;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ObjectInfo) obj).getBoundRect().contains(x2, y6)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(((ObjectInfo) next).isNotEmptyPixelOrNull$deepsky_sdk_objectcapture_9_5_9_release(new Point(x2, y6)), Boolean.TRUE));
        ObjectInfo objectInfo = (ObjectInfo) next;
        if (objectInfo != null) {
            return this.objects.indexOf(objectInfo);
        }
        return -1;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final ObjectInfo getObjectByPositionOrNull(int x2, int y6, RectF clippingRect) {
        Object objM20541a;
        AbstractC6405j.m14278f(clippingRect, "clippingRect");
        try {
            objM20541a = (ObjectInfo) this.objects.get(findObjectIndexByPosition(x2, y6, clippingRect));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (ObjectInfo) objM20541a;
    }

    public final ObjectInfo getObjectResult(int position) {
        return position == -1 ? this.output : this.objects.get(position);
    }

    public final List<ObjectInfo> getObjects() {
        return this.objects;
    }

    public final ObjectInfo getOutput() {
        return this.output;
    }

    public final ObjectInfo getSingleOutput() {
        return this.singleOutput;
    }

    public final String getSolutionInfo() {
        return this.solutionInfo;
    }

    public int hashCode() {
        return this.solutionInfo.hashCode() + AbstractC2834b.m8485b(this.errorCode, AbstractC8471a.m17541b((this.singleOutput.hashCode() + ((this.output.hashCode() + (Boolean.hashCode(this.isCaptured) * 31)) * 31)) * 31, 31, this.objects), 31);
    }

    public final boolean isCaptured() {
        return this.isCaptured;
    }

    public final boolean isSingleObject() {
        return this.objects.size() == 1;
    }

    public final void setObjects(List<ObjectInfo> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.objects = list;
    }

    public final void setOutput(ObjectInfo objectInfo) {
        AbstractC6405j.m14278f(objectInfo, "<set-?>");
        this.output = objectInfo;
    }

    public String toString() {
        return "ObjectResult(isCaptured=" + this.isCaptured + ", output=" + this.output + ", singleOutput=" + this.singleOutput + ", objects=" + this.objects + ", errorCode=" + this.errorCode + ", solutionInfo=" + this.solutionInfo + ")";
    }

    public final ObjectResult copy() {
        boolean z9 = this.isCaptured;
        ObjectInfo objectInfoCopy$default = ObjectInfo.copy$default(this.output, null, null, 3, null);
        ObjectInfo objectInfoCopy$default2 = ObjectInfo.copy$default(this.singleOutput, null, null, 3, null);
        List<ObjectInfo> list = this.objects;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ObjectInfo.copy$default((ObjectInfo) it.next(), null, null, 3, null));
        }
        return new ObjectResult(z9, objectInfoCopy$default, objectInfoCopy$default2, arrayList, this.errorCode, this.solutionInfo);
    }

    public /* synthetic */ ObjectResult(boolean z9, ObjectInfo objectInfo, ObjectInfo objectInfo2, List list, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, objectInfo, objectInfo2, list, (i12 & 16) != 0 ? 0 : i11, (i12 & 32) != 0 ? "" : str);
    }

    public final int findObjectIndexByPosition(int x2, int y6, RectF clippingRect) {
        AbstractC6405j.m14278f(clippingRect, "clippingRect");
        int iFindObjectIndexByPosition = findObjectIndexByPosition(x2, y6);
        StringBuilder sbM8502s = AbstractC2834b.m8502s("xy:(", ArcCommonLog.TAG_COMMA, "), [", x2, y6);
        sbM8502s.append(clippingRect);
        sbM8502s.append("] clipping is not considered yet.");
        LibLogger.m5253w("ObjectResult", sbM8502s.toString());
        return iFindObjectIndexByPosition;
    }
}
