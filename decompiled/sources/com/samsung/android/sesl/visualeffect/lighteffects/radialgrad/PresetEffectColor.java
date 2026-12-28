package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PointF;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sesl.visualeffect.C3090R;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p015ak.C0270e;
import p200hv.C5478g;
import p200hv.C5479h;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u0003234B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0010J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0019J\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\b\b\u0001\u0010 \u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010#\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000fJ\u0018\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\tj\b\u0012\u0004\u0012\u00020\u000f`\u000bH\u0002J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0003J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0(H\u0002J\u0014\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120*H\u0002J\u0014\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100*H\u0002J\u0016\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020\u0019R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00065"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor;", "", "initialState", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;", "<init>", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;)V", "control", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradControl;", "colorAnims", "Ljava/util/ArrayList;", "Landroid/animation/ValueAnimator;", "Lkotlin/collections/ArrayList;", "state", "currentSpotScales", "", "", "", "currentSpotPositions", "Landroid/graphics/PointF;", "currentSpotColors", "value", "", "isRunning", "()Z", "setSpotScale", "", "spotIndex", WiggleAnimationConfig.KEY_SCALE, "setSpotPosition", WiggleAnimationConfig.KEY_POSITION, "resetSpotConfigs", "setSpotColor", WiggleAnimationConfig.KEY_COLORINT, "getSpotColor", "getSpotScale", "getSpotPosition", "getCurrentColors", "startAnimationByState", "newState", "getColorsInRenderOrder", "", "getPositionsInRenderOrder", "", "getScalesInRenderOrder", "build", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "lightConfig", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;", "destroy", "Companion", "SpotState", "State", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class PresetEffectColor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Bitmap radialMap;
    private ArrayList<ValueAnimator> colorAnims;
    private RadialGradControl control;
    private Map<Integer, Integer> currentSpotColors;
    private Map<Integer, PointF> currentSpotPositions;
    private Map<Integer, Float> currentSpotScales;
    private boolean isRunning;
    private State state;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$Companion;", "", "<init>", "()V", "radialMap", "Landroid/graphics/Bitmap;", "getRadialMap$sesl_visualeffect_INTERNAL_2_1_10_release", "()Landroid/graphics/Bitmap;", "setRadialMap$sesl_visualeffect_INTERNAL_2_1_10_release", "(Landroid/graphics/Bitmap;)V", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bitmap getRadialMap$sesl_visualeffect_INTERNAL_2_1_10_release() {
            return PresetEffectColor.radialMap;
        }

        public final void setRadialMap$sesl_visualeffect_INTERNAL_2_1_10_release(Bitmap bitmap) {
            PresetEffectColor.radialMap = bitmap;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$SpotState;", "", WiggleAnimationConfig.KEY_COLORINT, "", WiggleAnimationConfig.KEY_SCALE, "", WiggleAnimationConfig.KEY_POSITION, "Landroid/graphics/PointF;", "<init>", "(IFLandroid/graphics/PointF;)V", "getColor", "()I", "getScale", "()F", "getPosition", "()Landroid/graphics/PointF;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SpotState {
        private final int color;
        private final PointF position;
        private final float scale;

        public SpotState(int i11, float f11, PointF position) {
            AbstractC6405j.m14278f(position, "position");
            this.color = i11;
            this.scale = f11;
            this.position = position;
        }

        public static /* synthetic */ SpotState copy$default(SpotState spotState, int i11, float f11, PointF pointF, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = spotState.color;
            }
            if ((i12 & 2) != 0) {
                f11 = spotState.scale;
            }
            if ((i12 & 4) != 0) {
                pointF = spotState.position;
            }
            return spotState.copy(i11, f11, pointF);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PointF getPosition() {
            return this.position;
        }

        public final SpotState copy(int color, float scale, PointF position) {
            AbstractC6405j.m14278f(position, "position");
            return new SpotState(color, scale, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpotState)) {
                return false;
            }
            SpotState spotState = (SpotState) other;
            return this.color == spotState.color && Float.compare(this.scale, spotState.scale) == 0 && AbstractC6405j.m14274b(this.position, spotState.position);
        }

        public final int getColor() {
            return this.color;
        }

        public final PointF getPosition() {
            return this.position;
        }

        public final float getScale() {
            return this.scale;
        }

        public int hashCode() {
            return this.position.hashCode() + AbstractC0073a.m149a(this.scale, Integer.hashCode(this.color) * 31, 31);
        }

        public String toString() {
            return "SpotState(color=" + this.color + ", scale=" + this.scale + ", position=" + this.position + ")";
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Common' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;", "", "spots", "", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$SpotState;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getSpots", "()Ljava/util/List;", "Common", "Input", "Processing", "Mono", "Button", "Action", "Result", "Processing85", "Nudge", "NudgeAutomation", "colors", "", "getColors", "scales", "", "getScales", "positions", "Landroid/graphics/PointF;", "getPositions", "toString", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State Action;
        public static final State Button;
        public static final State Common;
        public static final State Input;
        public static final State Mono;
        public static final State Nudge;
        public static final State NudgeAutomation;
        public static final State Processing;
        public static final State Processing85;
        public static final State Result;
        private final List<SpotState> spots;

        private static final /* synthetic */ State[] $values() {
            return new State[]{Common, Input, Processing, Mono, Button, Action, Result, Processing85, Nudge, NudgeAutomation};
        }

        static {
            Constants constants = Constants.INSTANCE;
            int color_blue = constants.getCOLOR_BLUE();
            Constants.SpotPositions spotPositions = Constants.SpotPositions.INSTANCE;
            Common = new State("Common", 0, AbstractC7333p.m15780j(new SpotState(color_blue, 2.5f, spotPositions.getPOS_SPOT1()), new SpotState(constants.getCOLOR_LIGHT_BLUE(), 2.25f, spotPositions.getPOS_SPOT2()), new SpotState(constants.getCOLOR_BLUE(), 0.95f, spotPositions.getPOS_SPOT3()), new SpotState(constants.getCOLOR_GREEN(), 2.25f, spotPositions.getPOS_SPOT4())));
            Input = new State("Input", 1, AbstractC7333p.m15780j(new SpotState(constants.getCOLOR_BLUE(), 2.5f, spotPositions.getPOS_SPOT1()), new SpotState(constants.getCOLOR_LIGHT_BLUE(), 2.25f, spotPositions.getPOS_SPOT2()), new SpotState(constants.getCOLOR_PURPLE(), 0.95f, spotPositions.getPOS_SPOT3()), new SpotState(constants.getCOLOR_GREEN(), 2.25f, spotPositions.getPOS_SPOT4())));
            Processing = new State("Processing", 2, AbstractC7333p.m15780j(new SpotState(constants.getCOLOR_BLUE(), 2.5f, spotPositions.getPOS_SPOT1()), new SpotState(constants.getCOLOR_LIGHT_BLUE(), 2.25f, spotPositions.getPOS_SPOT2()), new SpotState(constants.getCOLOR_LIGHT_BLUE(), 0.95f, spotPositions.getPOS_SPOT3()), new SpotState(constants.getCOLOR_YELLOW(), 2.25f, spotPositions.getPOS_SPOT4())));
            Mono = new State("Mono", 3, AbstractC7333p.m15780j(new SpotState(constants.getCOLOR_WHITE(), 2.5f, spotPositions.getPOS_SPOT1()), new SpotState(constants.getCOLOR_WHITE(), 2.25f, spotPositions.getPOS_SPOT2()), new SpotState(constants.getCOLOR_WHITE(), 0.95f, spotPositions.getPOS_SPOT3()), new SpotState(constants.getCOLOR_WHITE(), 2.25f, spotPositions.getPOS_SPOT4())));
            Button = new State("Button", 4, AbstractC7333p.m15780j(new SpotState(Color.parseColor("#C2B2FF"), 2.71f, new PointF(0.08f, 0.6f)), new SpotState(Color.parseColor("#8BE6CA"), 2.3f, new PointF(1.29f, -0.02f)), new SpotState(Color.parseColor("#8BBDFF"), 1.75f, new PointF(0.49f, 0.01f)), new SpotState(Color.parseColor("#F0F488"), 1.86f, new PointF(1.26f, 1.2f))));
            Action = new State("Action", 5, AbstractC7333p.m15780j(new SpotState(Color.parseColor("#C2B2FF"), 3.7f, new PointF(0.5f, 0.8f)), new SpotState(Color.parseColor("#88E6E3"), 3.31f, new PointF(1.34f, -0.22f)), new SpotState(Color.parseColor("#8BBDFF"), 2.29f, new PointF(0.1f, -0.14f)), new SpotState(Color.parseColor("#F0F488"), 2.4f, new PointF(1.44f, 0.62f))));
            Result = new State("Result", 6, AbstractC7333p.m15780j(new SpotState(Color.parseColor("#C2B2FF"), 3.7f, new PointF(0.5f, 0.45f)), new SpotState(Color.parseColor("#BF88E6E3"), 3.15f, new PointF(1.34f, -0.52f)), new SpotState(Color.parseColor("#BF8BBDFF"), 2.24f, new PointF(0.1f, -0.34f)), new SpotState(Color.parseColor("#F0F488"), 2.7f, new PointF(1.54f, 0.72f))));
            Processing85 = new State("Processing85", 7, AbstractC7333p.m15780j(new SpotState(constants.getCOLOR_LAVENDER_PURPLE(), 3.0f, spotPositions.getPROCESSING_POS_SPOT1()), new SpotState(constants.getCOLOR_LIGHT_BLUE(), 3.31f, spotPositions.getPROCESSING_POS_SPOT2()), new SpotState(constants.getCOLOR_SKY_BLUE(), 2.2f, spotPositions.getPROCESSING_POS_SPOT3()), new SpotState(constants.getCOLOR_SOFT_YELLOW(), 1.7f, spotPositions.getPROCESSING_POS_SPOT4())));
            Nudge = new State("Nudge", 8, AbstractC7333p.m15780j(new SpotState(Color.parseColor("#C2B2FF"), 1.87f, new PointF(0.08f, 0.62f)), new SpotState(Color.parseColor("#F0F488"), 2.15f, new PointF(1.7f, 1.0f)), new SpotState(Color.parseColor("#8BBDFF"), 1.48f, new PointF(0.55f, 0.65f)), new SpotState(Color.parseColor("#88E6E3"), 1.32f, new PointF(1.17f, 0.49f))));
            NudgeAutomation = new State("NudgeAutomation", 9, AbstractC7333p.m15780j(new SpotState(Color.parseColor("#C2B2FF"), 3.0f, new PointF(0.93f, 0.62f)), new SpotState(Color.parseColor("#FF8D7A"), 2.64f, new PointF(-0.25f, -0.16f)), new SpotState(Color.parseColor("#8BBDFF"), 3.28f, new PointF(0.55f, 0.3f)), new SpotState(Color.parseColor("#88E6E3"), 1.32f, new PointF(1.07f, 0.97f))));
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = AbstractC11664aa.m20951a(stateArr$values);
        }

        private State(String str, int i11, List list) {
            super(str, i11);
            this.spots = list;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final List<Integer> getColors() {
            List<SpotState> list = this.spots;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((SpotState) it.next()).getColor()));
            }
            return arrayList;
        }

        public final List<PointF> getPositions() {
            List<SpotState> list = this.spots;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((SpotState) it.next()).getPosition());
            }
            return arrayList;
        }

        public final List<Float> getScales() {
            List<SpotState> list = this.spots;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(((SpotState) it.next()).getScale()));
            }
            return arrayList;
        }

        public final List<SpotState> getSpots() {
            return this.spots;
        }

        @Override // java.lang.Enum
        public String toString() {
            List<SpotState> list = this.spots;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                SpotState spotState = (SpotState) obj;
                String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(spotState.getColor())}, 1));
                float scale = spotState.getScale();
                float f11 = spotState.getPosition().x;
                float f12 = spotState.getPosition().y;
                StringBuilder sbM8499p = AbstractC2834b.m8499p("Spot", i11, "[Color=", str, ", Scale=");
                AbstractC2834b.m8481B(sbM8499p, scale, ", Position=(", f11, ArcCommonLog.TAG_COMMA);
                sbM8499p.append(f12);
                sbM8499p.append(")]");
                arrayList.add(sbM8499p.toString());
                i11 = i12;
            }
            String strM15727O = AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, null, null, null, 62);
            return name() + "(" + strM15727O + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PresetEffectColor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final List<Integer> getColorsInRenderOrder() {
        C5479h c5479h = new C5479h(0, 3, 1);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        Iterator it = c5479h.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(getSpotColor(((C5478g) it).nextInt())));
        }
        return SpotIndexManager.INSTANCE.convertToRenderOrder(arrayList);
    }

    private final ArrayList<Integer> getCurrentColors() {
        RadialGradRenderEffect renderEffect;
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < 4; i11++) {
            int iUserToRenderIndex = SpotIndexManager.INSTANCE.userToRenderIndex(i11);
            RadialGradControl radialGradControl = this.control;
            Integer numValueOf = (radialGradControl == null || (renderEffect = radialGradControl.getRenderEffect()) == null) ? null : Integer.valueOf(renderEffect.getSpotColor(iUserToRenderIndex));
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        return arrayList;
    }

    private final Map<Integer, PointF> getPositionsInRenderOrder() {
        C5479h c5479h = new C5479h(0, 3, 1);
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c5479h, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : c5479h) {
            int iIntValue = ((Number) obj).intValue();
            PointF pointFCopy = this.currentSpotPositions.get(Integer.valueOf(iIntValue));
            if (pointFCopy == null) {
                pointFCopy = PresetEffectColorKt.copy(this.state.getSpots().get(iIntValue).getPosition());
            }
            linkedHashMap.put(obj, pointFCopy);
        }
        return SpotIndexManager.INSTANCE.convertToRenderOrderMap(linkedHashMap);
    }

    private final Map<Integer, Float> getScalesInRenderOrder() {
        C5479h c5479h = new C5479h(0, 3, 1);
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c5479h, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : c5479h) {
            int iIntValue = ((Number) obj).intValue();
            Float f11 = this.currentSpotScales.get(Integer.valueOf(iIntValue));
            linkedHashMap.put(obj, Float.valueOf(f11 != null ? f11.floatValue() : this.state.getSpots().get(iIntValue).getScale()));
        }
        return SpotIndexManager.INSTANCE.convertToRenderOrderMap(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimationByState$lambda$10$lambda$8(PresetEffectColor presetEffectColor, State state) {
        presetEffectColor.state = state;
        presetEffectColor.resetSpotConfigs();
        return Unit.f28134a;
    }

    public final RadialGradControl build(Context appContext, GuidingLightConfig lightConfig) {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(lightConfig, "lightConfig");
        if (radialMap == null) {
            radialMap = BitmapFactory.decodeResource(appContext.getResources(), C3090R.drawable.lightmap);
        }
        RadialGradControl radialGradControl = new RadialGradControl(new RadialGradConfig(lightConfig.getLightBaseColor().toArgb(), radialMap, Constants.INSTANCE.getBUFFER_SIZE(), 0, 0.0f, AnimationHelper.INSTANCE.buildSpotConfigs(getColorsInRenderOrder(), lightConfig.getFrameRate(), lightConfig.getLightMovementInterval(), getPositionsInRenderOrder(), getScalesInRenderOrder()), 24, null));
        this.control = radialGradControl;
        radialGradControl.getAnimators$sesl_visualeffect_INTERNAL_2_1_10_release().addAll(this.colorAnims);
        return radialGradControl;
    }

    public final void destroy() {
        Iterator<T> it = this.colorAnims.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        this.colorAnims.clear();
        Bitmap bitmap = radialMap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        radialMap = null;
    }

    public final int getSpotColor(int spotIndex) {
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        Integer num = this.currentSpotColors.get(Integer.valueOf(spotIndex));
        return num != null ? num.intValue() : this.state.getSpots().get(spotIndex).getColor();
    }

    public final PointF getSpotPosition(int spotIndex) {
        PointF pointFCopy;
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        PointF pointF = this.currentSpotPositions.get(Integer.valueOf(spotIndex));
        return (pointF == null || (pointFCopy = PresetEffectColorKt.copy(pointF)) == null) ? PresetEffectColorKt.copy(this.state.getSpots().get(spotIndex).getPosition()) : pointFCopy;
    }

    public final float getSpotScale(int spotIndex) {
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        Float f11 = this.currentSpotScales.get(Integer.valueOf(spotIndex));
        return f11 != null ? f11.floatValue() : this.state.getSpots().get(spotIndex).getScale();
    }

    public final boolean isRunning() {
        if (this.colorAnims.size() > 0) {
            return this.colorAnims.get(0).isRunning();
        }
        return false;
    }

    public final void resetSpotConfigs() {
        int i11 = 0;
        for (Object obj : this.state.getSpots()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            SpotState spotState = (SpotState) obj;
            this.currentSpotScales.put(Integer.valueOf(i11), Float.valueOf(spotState.getScale()));
            this.currentSpotPositions.put(Integer.valueOf(i11), PresetEffectColorKt.copy(spotState.getPosition()));
            this.currentSpotColors.put(Integer.valueOf(i11), Integer.valueOf(spotState.getColor()));
            i11 = i12;
        }
    }

    public final void setSpotColor(int spotIndex, int color) {
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        this.currentSpotColors.put(Integer.valueOf(spotIndex), Integer.valueOf(color));
    }

    public final void setSpotPosition(int spotIndex, PointF position) {
        AbstractC6405j.m14278f(position, "position");
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        this.currentSpotPositions.put(Integer.valueOf(spotIndex), PresetEffectColorKt.copy(position));
    }

    public final void setSpotScale(int spotIndex, float scale) {
        if (spotIndex < 0 || spotIndex >= 4) {
            throw new IllegalArgumentException("Spot index must be between 0 and 3");
        }
        this.currentSpotScales.put(Integer.valueOf(spotIndex), Float.valueOf(scale));
    }

    public final void startAnimationByState(State newState) {
        RadialGradRenderEffect renderEffect;
        AbstractC6405j.m14278f(newState, "newState");
        RadialGradControl radialGradControl = this.control;
        if (radialGradControl == null || (renderEffect = radialGradControl.getRenderEffect()) == null) {
            return;
        }
        Iterator<T> it = this.colorAnims.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        this.colorAnims.clear();
        ArrayList<Integer> currentColors = getCurrentColors();
        State state = State.Processing;
        this.colorAnims.addAll(AnimationHelper.INSTANCE.buildColorAnimation(currentColors, SpotIndexManager.INSTANCE.convertToRenderOrder(newState.getColors()), renderEffect, newState == state ? 800L : 1200L, newState == state ? Constants.INSTANCE.getSTATE_CHANGE_INTERPOLATOR_PROCESSING() : Constants.INSTANCE.getSTATE_CHANGE_INTERPOLATOR(), new C0270e(4, this, newState)));
        Iterator<T> it2 = this.colorAnims.iterator();
        while (it2.hasNext()) {
            ((ValueAnimator) it2.next()).start();
        }
    }

    public PresetEffectColor(State initialState) {
        AbstractC6405j.m14278f(initialState, "initialState");
        this.colorAnims = new ArrayList<>();
        this.state = initialState;
        this.currentSpotScales = new LinkedHashMap();
        this.currentSpotPositions = new LinkedHashMap();
        this.currentSpotColors = new LinkedHashMap();
        resetSpotConfigs();
    }

    public /* synthetic */ PresetEffectColor(State state, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? State.Common : state);
    }
}
