package com.samsung.android.vexfwk.sdk.unifiedDetector;

import af.C0244b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkOrientation;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorMode;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorResult;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorSupportedTagsPerMode;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorTagInfo;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0003\u0016\u0017\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u000bJ)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u0002H\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorMode;", "detectImpl", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$Result;", "T", "buffer", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)Lcom/google/common/util/concurrent/ListenableFuture;", "detect", "image", "Landroid/graphics/Bitmap;", "Companion", "TagInfo", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkUnifiedDetector extends VexFwkHelperBase<VexFwkUnifiedDetector> {
    private static final int STREAM_ID_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkUnifiedDetector";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C0244b(19));
    private static final Lazy supportedModes$delegate = AbstractC11248pe.m20529b(new C0244b(20));
    private static final Lazy supportedTagsPerMode$delegate = AbstractC11248pe.m20529b(new C0244b(21));

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\n\u001a\u00020\u000b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\rR'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015R3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00110\u00188FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "supportedModes", "Ljava/util/SortedSet;", "Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorMode;", "getSupportedModes$annotations", "getSupportedModes", "()Ljava/util/SortedSet;", "supportedModes$delegate", "supportedTagsPerMode", "Ljava/util/SortedMap;", "getSupportedTagsPerMode$annotations", "getSupportedTagsPerMode", "()Ljava/util/SortedMap;", "supportedTagsPerMode$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSupportedModes$annotations() {
        }

        public static /* synthetic */ void getSupportedTagsPerMode$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final SortedSet<VexFwkUnifiedDetectorMode> getSupportedModes() {
            return (SortedSet) VexFwkUnifiedDetector.supportedModes$delegate.getValue();
        }

        public final SortedMap<VexFwkUnifiedDetectorMode, SortedSet<String>> getSupportedTagsPerMode() {
            return (SortedMap) VexFwkUnifiedDetector.supportedTagsPerMode$delegate.getValue();
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkUnifiedDetector.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$Result;", "", "tagInfos", "", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo;", "<init>", "(Ljava/util/List;)V", "getTagInfos", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Result {
        private final List<TagInfo> tagInfos;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(List<? extends TagInfo> tagInfos) {
            AbstractC6405j.m14278f(tagInfos, "tagInfos");
            this.tagInfos = tagInfos;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = result.tagInfos;
            }
            return result.copy(list);
        }

        public final List<TagInfo> component1() {
            return this.tagInfos;
        }

        public final Result copy(List<? extends TagInfo> tagInfos) {
            AbstractC6405j.m14278f(tagInfos, "tagInfos");
            return new Result(tagInfos);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && AbstractC6405j.m14274b(this.tagInfos, ((Result) other).tagInfos);
        }

        public final List<TagInfo> getTagInfos() {
            return this.tagInfos;
        }

        public int hashCode() {
            return this.tagInfos.hashCode();
        }

        public String toString() {
            return AbstractC8471a.m17549j("Result(tagInfos=", ")", this.tagInfos);
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo;", "", "tag", "", "getTag", "()Ljava/lang/String;", "score", "", "getScore", "()F", "Object", "Scene", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo$Object;", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo$Scene;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface TagInfo {

        @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo$Object;", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo;", "tag", "", "score", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "<init>", "(Ljava/lang/String;FLandroid/graphics/Rect;)V", "getTag", "()Ljava/lang/String;", "getScore", "()F", "getRect", "()Landroid/graphics/Rect;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Object implements TagInfo {
            private final Rect rect;
            private final float score;
            private final String tag;

            public Object(String tag, float f11, Rect rect) {
                AbstractC6405j.m14278f(tag, "tag");
                AbstractC6405j.m14278f(rect, "rect");
                this.tag = tag;
                this.score = f11;
                this.rect = rect;
            }

            public static /* synthetic */ Object copy$default(Object object, String str, float f11, Rect rect, int i11, java.lang.Object obj) {
                if ((i11 & 1) != 0) {
                    str = object.tag;
                }
                if ((i11 & 2) != 0) {
                    f11 = object.score;
                }
                if ((i11 & 4) != 0) {
                    rect = object.rect;
                }
                return object.copy(str, f11, rect);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTag() {
                return this.tag;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getScore() {
                return this.score;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Rect getRect() {
                return this.rect;
            }

            public final Object copy(String tag, float score, Rect rect) {
                AbstractC6405j.m14278f(tag, "tag");
                AbstractC6405j.m14278f(rect, "rect");
                return new Object(tag, score, rect);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Object)) {
                    return false;
                }
                Object object = (Object) other;
                return AbstractC6405j.m14274b(this.tag, object.tag) && Float.compare(this.score, object.score) == 0 && AbstractC6405j.m14274b(this.rect, object.rect);
            }

            public final Rect getRect() {
                return this.rect;
            }

            @Override // com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector.TagInfo
            public float getScore() {
                return this.score;
            }

            @Override // com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector.TagInfo
            public String getTag() {
                return this.tag;
            }

            public int hashCode() {
                return this.rect.hashCode() + AbstractC0073a.m149a(this.score, this.tag.hashCode() * 31, 31);
            }

            public String toString() {
                return "Object(tag=" + this.tag + ", score=" + this.score + ", rect=" + this.rect + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo$Scene;", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$TagInfo;", "tag", "", "score", "", "<init>", "(Ljava/lang/String;F)V", "getTag", "()Ljava/lang/String;", "getScore", "()F", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Scene implements TagInfo {
            private final float score;
            private final String tag;

            public Scene(String tag, float f11) {
                AbstractC6405j.m14278f(tag, "tag");
                this.tag = tag;
                this.score = f11;
            }

            public static /* synthetic */ Scene copy$default(Scene scene, String str, float f11, int i11, java.lang.Object obj) {
                if ((i11 & 1) != 0) {
                    str = scene.tag;
                }
                if ((i11 & 2) != 0) {
                    f11 = scene.score;
                }
                return scene.copy(str, f11);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTag() {
                return this.tag;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getScore() {
                return this.score;
            }

            public final Scene copy(String tag, float score) {
                AbstractC6405j.m14278f(tag, "tag");
                return new Scene(tag, score);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Scene)) {
                    return false;
                }
                Scene scene = (Scene) other;
                return AbstractC6405j.m14274b(this.tag, scene.tag) && Float.compare(this.score, scene.score) == 0;
            }

            @Override // com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector.TagInfo
            public float getScore() {
                return this.score;
            }

            @Override // com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector.TagInfo
            public String getTag() {
                return this.tag;
            }

            public int hashCode() {
                return Float.hashCode(this.score) + (this.tag.hashCode() * 31);
            }

            public String toString() {
                return "Scene(tag=" + this.tag + ", score=" + this.score + ")";
            }
        }

        float getScore();

        String getTag();
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32801 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexFwkUnifiedDetectorMode $mode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ VexFwkUnifiedDetectorMode $mode;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2$1, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2$1", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
                final /* synthetic */ VexFwkUnifiedDetectorMode $mode;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorMode, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$mode = vexFwkUnifiedDetectorMode;
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mode, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkMetadataNative vexFwkMetadataNative, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(vexFwkMetadataNative, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkMetadataNative) this.L$0).set(VexFwkMetadataKey.UNIFIED_DETECTOR_MODE.INSTANCE, new Integer(this.$mode.getValue()));
                    return Unit.f28134a;
                }
            }

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2$2, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$configure$1$2$2", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132512 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132512(Continuation<? super C132512> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132512 c132512 = new C132512(continuation);
                    c132512.L$0 = obj;
                    return c132512;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132512) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkHelperConfiguration.BufferStream bufferStream = (VexFwkHelperConfiguration.BufferStream) this.L$0;
                    bufferStream.setId(new Integer(0));
                    bufferStream.setType(VexFwkStreamType.BUFFER);
                    bufferStream.setUsage(VexFwkStreamUsage.IMAGE);
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorMode, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$mode = vexFwkUnifiedDetectorMode;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mode, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperConfiguration.Session session, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(session, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperConfiguration.Session session = (VexFwkHelperConfiguration.Session) this.L$0;
                session.setUsecase(VexFwkUsecase.UNIFIED_DETECTOR);
                session.setConfigMetadata(new AnonymousClass1(this.$mode, null));
                session.setInputBufferStream(new C132512(null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32801(VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorMode, Continuation<? super C32801> continuation) {
            super(2, continuation);
            this.$mode = vexFwkUnifiedDetectorMode;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32801 c32801 = new C32801(this.$mode, continuation);
            c32801.L$0 = obj;
            return c32801;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32801) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperConfiguration vexFwkHelperConfiguration = (VexFwkHelperConfiguration) this.L$0;
            Companion companion = VexFwkUnifiedDetector.INSTANCE;
            boolean zContains = companion.getSupportedModes().contains(this.$mode);
            VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorMode = this.$mode;
            if (zContains) {
                vexFwkHelperConfiguration.setSession(new AnonymousClass2(vexFwkUnifiedDetectorMode, null));
                return Unit.f28134a;
            }
            throw new IllegalStateException(("Unsupported mode " + vexFwkUnifiedDetectorMode + ", supported types are " + companion.getSupportedModes()).toString());
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32811 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        final /* synthetic */ VexFwkOrientation $imageOrientation;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$1", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            final /* synthetic */ VexFwkOrientation $imageOrientation;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$1$1", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132521 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                final /* synthetic */ VexFwkOrientation $imageOrientation;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132521(VexFwkOrientation vexFwkOrientation, T t5, Continuation<? super C132521> continuation) {
                    super(3, continuation);
                    this.$imageOrientation = vexFwkOrientation;
                    this.$buffer = t5;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(VexFwkOrientation vexFwkOrientation, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.ROTATION_DEGREE.INSTANCE, Integer.valueOf(vexFwkOrientation.getValue()));
                    return Unit.f28134a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$1(Object obj, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, obj);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132521 c132521 = new C132521(this.$imageOrientation, this.$buffer, continuation);
                    c132521.L$0 = vexFwkSessionRequest2;
                    return c132521.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    final VexFwkOrientation vexFwkOrientation = this.$imageOrientation;
                    final int i11 = 0;
                    vexFwkSessionRequest.setSettingMetadata(new Function1() { // from class: com.samsung.android.vexfwk.sdk.unifiedDetector.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i12 = i11;
                            Object obj3 = vexFwkOrientation;
                            switch (i12) {
                                case 0:
                                    return VexFwkUnifiedDetector.C32811.AnonymousClass1.C132521.invokeSuspend$lambda$0((VexFwkOrientation) obj3, (VexFwkMetadataNative) obj2);
                                default:
                                    return VexFwkUnifiedDetector.C32811.AnonymousClass1.C132521.invokeSuspend$lambda$1(obj3, (VexFwkSessionRequest.BufferSetter) obj2);
                            }
                        }
                    });
                    final T t5 = this.$buffer;
                    final int i12 = 1;
                    vexFwkSessionRequest.setInputBuffer(new Function1() { // from class: com.samsung.android.vexfwk.sdk.unifiedDetector.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i13 = i12;
                            Object obj3 = t5;
                            switch (i13) {
                                case 0:
                                    return VexFwkUnifiedDetector.C32811.AnonymousClass1.C132521.invokeSuspend$lambda$0((VexFwkOrientation) obj3, (VexFwkMetadataNative) obj2);
                                default:
                                    return VexFwkUnifiedDetector.C32811.AnonymousClass1.C132521.invokeSuspend$lambda$1(obj3, (VexFwkSessionRequest.BufferSetter) obj2);
                            }
                        }
                    });
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VexFwkOrientation vexFwkOrientation, T t5, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$imageOrientation = vexFwkOrientation;
                this.$buffer = t5;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$imageOrientation, this.$buffer, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.UNIFIED_DETECTOR);
                request.setOnRequestSetup(new C132521(this.$imageOrientation, this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32811(VexFwkOrientation vexFwkOrientation, T t5, Continuation<? super C32811> continuation) {
            super(2, continuation);
            this.$imageOrientation = vexFwkOrientation;
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32811 c32811 = new C32811(this.$imageOrientation, this.$buffer, continuation);
            c32811.L$0 = obj;
            return c32811;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32811) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.d(VexFwkUnifiedDetector.TAG, "detectImpl E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$imageOrientation, this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            Log.d(VexFwkUnifiedDetector.TAG, "detectImpl X");
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/unifiedDetector/VexFwkUnifiedDetector$Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector$detectImpl$1$2", m18691f = "VexFwkUnifiedDetector.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                List arrayList;
                TagInfo scene;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                AbstractC11267qe.m20542b(obj2);
                VexFwkUnifiedDetectorResult vexFwkUnifiedDetectorResult = (VexFwkUnifiedDetectorResult) ((VexFwkSessionTotalResult) obj2).getResultMetadata().get(VexFwkMetadataKey.UNIFIED_DETECTOR_RESULT.INSTANCE);
                if (vexFwkUnifiedDetectorResult != null) {
                    List<VexFwkUnifiedDetectorTagInfo> tags = vexFwkUnifiedDetectorResult.getTags();
                    arrayList = new ArrayList();
                    for (VexFwkUnifiedDetectorTagInfo vexFwkUnifiedDetectorTagInfo : tags) {
                        if (vexFwkUnifiedDetectorTagInfo.isObjectCategory()) {
                            scene = new TagInfo.Object(vexFwkUnifiedDetectorTagInfo.getTag(), vexFwkUnifiedDetectorTagInfo.getScore(), vexFwkUnifiedDetectorTagInfo.getRect());
                        } else if (vexFwkUnifiedDetectorTagInfo.isSceneCategory()) {
                            scene = new TagInfo.Scene(vexFwkUnifiedDetectorTagInfo.getTag(), vexFwkUnifiedDetectorTagInfo.getScore());
                        } else {
                            String str = VexFwkUnifiedDetector.TAG;
                            int tagCategory = vexFwkUnifiedDetectorTagInfo.getTagCategory();
                            String tag = vexFwkUnifiedDetectorTagInfo.getTag();
                            float score = vexFwkUnifiedDetectorTagInfo.getScore();
                            StringBuilder sbM8499p = AbstractC2834b.m8499p("Unknown category ", tagCategory, " for tag ", tag, " with score ");
                            sbM8499p.append(score);
                            Log.e(str, sbM8499p.toString());
                            scene = null;
                        }
                        if (scene != null) {
                            arrayList.add(scene);
                        }
                    }
                } else {
                    arrayList = C7339v.f30921a;
                }
                return new Result(arrayList);
            }

            public final Object invoke(Object obj, Continuation<? super Result> continuation) {
                return ((AnonymousClass2) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkUnifiedDetector(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    public static /* synthetic */ ListenableFuture detect$default(VexFwkUnifiedDetector vexFwkUnifiedDetector, Bitmap bitmap, VexFwkOrientation vexFwkOrientation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            vexFwkOrientation = VexFwkOrientation.ORIENTATION_ROTATE_0;
        }
        return vexFwkUnifiedDetector.detect(bitmap, vexFwkOrientation);
    }

    private final <T> ListenableFuture detectImpl(T buffer, VexFwkOrientation imageOrientation) {
        return supplyAsyncProcess(new C32811(imageOrientation, buffer, null));
    }

    public static final SortedSet<VexFwkUnifiedDetectorMode> getSupportedModes() {
        return INSTANCE.getSupportedModes();
    }

    public static final SortedMap<VexFwkUnifiedDetectorMode, SortedSet<String>> getSupportedTagsPerMode() {
        return INSTANCE.getSupportedTagsPerMode();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$0() {
        return VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.UNIFIED_DETECTOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SortedSet supportedModes_delegate$lambda$3() {
        SortedSet<Integer> sortedSet = (SortedSet) VexFwkHelperBase.INSTANCE.getProperties(VexFwkUsecase.UNIFIED_DETECTOR, VexFwkMetadataKey.PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES.INSTANCE);
        if (sortedSet == null) {
            TreeSet treeSet = new TreeSet();
            AbstractC7329l.m15679M(new VexFwkUnifiedDetectorMode[0], treeSet);
            return treeSet;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : sortedSet) {
            VexFwkUnifiedDetectorMode.Companion companion = VexFwkUnifiedDetectorMode.INSTANCE;
            AbstractC6405j.m14275c(num);
            VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorModeFromInt = companion.fromInt(num.intValue());
            if (vexFwkUnifiedDetectorModeFromInt != null) {
                arrayList.add(vexFwkUnifiedDetectorModeFromInt);
            }
        }
        TreeSet treeSet2 = new TreeSet();
        AbstractC7332o.m15757s0(arrayList, treeSet2);
        return treeSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SortedMap supportedTagsPerMode_delegate$lambda$7() {
        VexFwkUnifiedDetectorSupportedTagsPerMode vexFwkUnifiedDetectorSupportedTagsPerMode = (VexFwkUnifiedDetectorSupportedTagsPerMode) VexFwkHelperBase.INSTANCE.getProperties(VexFwkUsecase.UNIFIED_DETECTOR, VexFwkMetadataKey.PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE.INSTANCE);
        if (vexFwkUnifiedDetectorSupportedTagsPerMode == null) {
            TreeMap treeMap = new TreeMap();
            AbstractC7313b0.m15642i(treeMap, new Pair[0]);
            return treeMap;
        }
        SortedMap<Integer, SortedSet<String>> value = vexFwkUnifiedDetectorSupportedTagsPerMode.getValue();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, SortedSet<String>> entry : value.entrySet()) {
            VexFwkUnifiedDetectorMode.Companion companion = VexFwkUnifiedDetectorMode.INSTANCE;
            Integer key = entry.getKey();
            AbstractC6405j.m14277e(key, "<get-key>(...)");
            VexFwkUnifiedDetectorMode vexFwkUnifiedDetectorModeFromInt = companion.fromInt(key.intValue());
            Pair pair = vexFwkUnifiedDetectorModeFromInt != null ? new Pair(vexFwkUnifiedDetectorModeFromInt, entry.getValue()) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new TreeMap(AbstractC7313b0.m15645l(arrayList));
    }

    public final ListenableFuture configure(VexFwkUnifiedDetectorMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        return supplyAsyncConfiguration(new C32801(mode, null));
    }

    public final ListenableFuture detect(Bitmap image, VexFwkOrientation imageOrientation) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
        return detectImpl(image, imageOrientation);
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }
}
