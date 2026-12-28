package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import android.os.Parcelable;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p200hv.C5475d;
import p200hv.C5479h;
import p200hv.InterfaceC5476e;
import p474u9.AbstractC10177l0;
import p484uq.C10397c;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u000eJ9\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0017J)\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0019\u0010\u001bJ9\u0010#\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$JA\u0010#\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010%\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010&J9\u0010#\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00162\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010'JA\u0010#\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010%\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010(J)\u0010*\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b*\u0010\u001aJ1\u0010*\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b*\u0010+J;\u0010*\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b*\u0010,J)\u0010.\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b.\u0010\u001aJ1\u0010.\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b.\u0010+J;\u0010.\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b.\u0010,J)\u00100\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b0\u0010\u001aJ1\u00100\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b0\u0010+J;\u00100\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b0\u0010,J?\u00103\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b3\u0010,JG\u00103\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b3\u00104J)\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b6\u0010\u001aJ1\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b6\u0010+JA\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u0012072\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b6\u00108J\u0097\u0001\u0010G\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010:2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010?\u001a\u00020>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010C\u001a\u00020B2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bG\u0010HJ\u0081\u0001\u0010L\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010;\u001a\u00020I2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010?\u001a\u00020>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010C\u001a\u00020B2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bL\u0010MJ\u008b\u0001\u0010P\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00122\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010;\u001a\u00020I2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010I2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010C\u001a\u00020B2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bP\u0010QJ\u008b\u0001\u0010P\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010;\u001a\u00020I2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010I2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010C\u001a\u00020B2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bP\u0010RJ1\u0010T\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bT\u0010UJ5\u0010T\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bT\u0010VJ1\u0010W\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bW\u0010UJ5\u0010W\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bW\u0010VJQ\u0010]\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010Y\u001a\u00020X2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^JQ\u0010]\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010Y\u001a\u00020X2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010_JG\u0010c\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00122\b\b\u0002\u0010b\u001a\u00020a2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bc\u0010dJG\u0010c\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00162\b\b\u0002\u0010b\u001a\u00020a2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bc\u0010eJE\u0010c\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00122\u0006\u0010b\u001a\u00020f2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bc\u0010gJE\u0010c\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00162\u0006\u0010b\u001a\u00020f2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010K2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bc\u0010hJ1\u0010i\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bi\u0010UJ1\u0010i\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bi\u0010VJM\u0010i\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\b\b\u0002\u0010k\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010l\u001a\u00020!¢\u0006\u0004\bi\u0010mJM\u0010i\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\u0006\u0010j\u001a\u00020\u00122\b\b\u0002\u0010k\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010l\u001a\u00020!¢\u0006\u0004\bi\u0010nJ[\u0010t\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00122\u0006\u0010p\u001a\u00020o2\b\b\u0002\u0010Y\u001a\u00020q2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bt\u0010uJ[\u0010t\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\u0006\u0010p\u001a\u00020o2\b\b\u0002\u0010Y\u001a\u00020q2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bt\u0010vJK\u0010z\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010x\u001a\u00020w2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010y2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bz\u0010{JG\u0010z\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010x\u001a\u00020w2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010y2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\bz\u0010|JE\u0010}\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010x\u001a\u00020w2\u0006\u0010N\u001a\u00020\u00122\n\b\u0002\u0010%\u001a\u0004\u0018\u00010y2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b}\u0010~JI\u0010}\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010x\u001a\u00020w2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010y2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b}\u0010\u007fJQ\u0010\u0083\u0001\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u000b\b\u0002\u0010%\u001a\u0005\u0018\u00010\u0082\u00012\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JM\u0010\u0083\u0001\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u000b\b\u0002\u0010%\u001a\u0005\u0018\u00010\u0082\u00012\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0006\b\u0083\u0001\u0010\u0085\u0001J`\u0010\u008c\u0001\u001a\u00020\u000b2\u0007\u0010\u0086\u0001\u001a\u00020\u00122\u0007\u0010\u0087\u0001\u001a\u00020\u00122\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\f\b\u0002\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0082\u00012\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\b\u0002\u0010\u008a\u0001\u001a\u00020!2\t\b\u0002\u0010\u008b\u0001\u001a\u00020!¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J/\u0010\u008f\u0001\u001a\u00020\u000b2\u0007\u0010\u0086\u0001\u001a\u00020\u00122\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0005\u0012\u00030\u008e\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0005\b\u008f\u0001\u0010\u001aJ?\u0010\u0091\u0001\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00122\u0011\b\u0002\u0010%\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u0001072\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J>\u0010\u009d\u0001\u001a\u00030\u009a\u00012\u0007\u0010 \u001a\u00030\u0093\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\n\b\u0002\u0010\u0097\u0001\u001a\u00030\u0096\u00012\n\b\u0002\u0010\u0099\u0001\u001a\u00030\u0098\u0001H\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J&\u0010£\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u0001j\n\u0012\u0005\u0012\u00030\u009f\u0001` \u0001H\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001¨\u0006¤\u0001"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateScope;", "", "Lcom/samsung/android/sdk/routines/v3/template/ConfigNodeIds;", "nodeIds", "Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;", "inheritedActivation", "<init>", "(Lcom/samsung/android/sdk/routines/v3/template/ConfigNodeIds;Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;)V", "Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "expression", "Lkotlin/Function1;", "", "block", "visibleWhen", "(Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;Lkotlin/jvm/functions/Function1;)V", "enabledWhen", "activated", "(Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;Lkotlin/jvm/functions/Function1;)V", "", "text", "description", "(Ljava/lang/String;)V", "Lcom/samsung/android/sdk/routines/v3/template/UiText;", "(Lcom/samsung/android/sdk/routines/v3/template/UiText;)V", "subtitle", "group", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "(Lcom/samsung/android/sdk/routines/v3/template/UiText;Lkotlin/jvm/functions/Function1;)V", "key", "onLabel", "offLabel", "Lcom/samsung/android/sdk/routines/v3/template/BooleanPresentation;", "presentation", "", "primary", "booleanSelect", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/BooleanPresentation;Z)V", "default", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/samsung/android/sdk/routines/v3/template/BooleanPresentation;Z)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/BooleanPresentation;Z)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/UiText;ZLcom/samsung/android/sdk/routines/v3/template/BooleanPresentation;Z)V", "Lcom/samsung/android/sdk/routines/v3/template/RadioGroupScope;", "radioGroup", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "Lcom/samsung/android/sdk/routines/v3/template/HorizontalRadioGroupScope;", "horizontalRadioGroup", "Lcom/samsung/android/sdk/routines/v3/template/CapsuleSelectScope;", "capsuleSelect", "required", "Lcom/samsung/android/sdk/routines/v3/template/DiscreteSliderScope;", "discreteSlider", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;)V", "Lcom/samsung/android/sdk/routines/v3/template/CheckboxGroupScope;", "checkboxGroup", "", "(Ljava/lang/String;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;)V", "Lhv/e;", "", "range", "title", "unitSuffix", "Lcom/samsung/android/sdk/routines/v3/template/NumericSemantic;", "semantic", "Lcom/samsung/android/sdk/routines/v3/template/DurationUnit;", "durationUnit", "Lcom/samsung/android/sdk/routines/v3/template/NumericFormat;", "format", "suffix", "Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;", "adornment", "numberField", "(Ljava/lang/String;Lhv/e;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/UiText;Ljava/lang/Float;ZZLcom/samsung/android/sdk/routines/v3/template/NumericSemantic;Lcom/samsung/android/sdk/routines/v3/template/DurationUnit;Lcom/samsung/android/sdk/routines/v3/template/NumericFormat;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;)V", "Lhv/h;", "unitLabel", "", "numberWheel", "(Ljava/lang/String;Lhv/h;Lcom/samsung/android/sdk/routines/v3/template/UiText;Ljava/lang/Integer;ZZLcom/samsung/android/sdk/routines/v3/template/NumericSemantic;Lcom/samsung/android/sdk/routines/v3/template/DurationUnit;Lcom/samsung/android/sdk/routines/v3/template/NumericFormat;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;)V", AlarmParameter.FIELD_LABEL, "dangerRange", "continuousSlider", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/NumericSemantic;Lhv/h;Lhv/h;Ljava/lang/Integer;ZZLcom/samsung/android/sdk/routines/v3/template/DurationUnit;Lcom/samsung/android/sdk/routines/v3/template/NumericFormat;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/NumericSemantic;Lhv/h;Lhv/h;Ljava/lang/Integer;ZZLcom/samsung/android/sdk/routines/v3/template/DurationUnit;Lcom/samsung/android/sdk/routines/v3/template/NumericFormat;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;)V", "placeholder", "textField", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;ZZ)V", "textArea", "Lcom/samsung/android/sdk/routines/v3/template/AppPickerCardinality;", "cardinality", "maxCount", "Lcom/samsung/android/sdk/routines/v3/template/AppFilter;", "filter", "appPicker", "(Ljava/lang/String;Ljava/lang/String;ZLcom/samsung/android/sdk/routines/v3/template/AppPickerCardinality;Ljava/lang/Integer;ZLcom/samsung/android/sdk/routines/v3/template/AppFilter;)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;ZLcom/samsung/android/sdk/routines/v3/template/AppPickerCardinality;Ljava/lang/Integer;ZLcom/samsung/android/sdk/routines/v3/template/AppFilter;)V", "addLabel", "Lcom/samsung/android/sdk/routines/v3/template/ChipCollectionSource;", TextConst.KEY_PARAM_SOURCE, "chipCollection", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/ChipCollectionSource;Ljava/lang/Integer;ZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/ChipCollectionSource;Ljava/lang/Integer;ZZ)V", "Lcom/samsung/android/sdk/routines/v3/template/ValueSource;", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/ValueSource;Ljava/lang/Integer;ZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/ValueSource;Ljava/lang/Integer;ZZ)V", "locationPicker", "radiusKey", "radiusRequired", "radiusPrimary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Ljava/lang/String;ZZZZ)V", "Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceType;", "entityType", "Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceCardinality;", "emptyText", "dialogTitle", "entityReference", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceType;Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceCardinality;Ljava/lang/String;ZZLjava/lang/String;)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceType;Lcom/samsung/android/sdk/routines/v3/template/EntityReferenceCardinality;Lcom/samsung/android/sdk/routines/v3/template/UiText;ZZLcom/samsung/android/sdk/routines/v3/template/UiText;)V", "Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;", "mode", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;", "dateTimePicker", "(Ljava/lang/String;Ljava/lang/String;ZLcom/samsung/android/sdk/routines/v3/template/TemporalMode;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;Z)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;ZLcom/samsung/android/sdk/routines/v3/template/TemporalMode;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;Z)V", "inlineDateTimePicker", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;ZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;ZZ)V", "Lcom/samsung/android/sdk/routines/v3/template/TimeOfDayPrecision;", "precision", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;", DateTimeParameter.FIELD_TIME_OF_DAY, "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/TimeOfDayPrecision;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;ZZ)V", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/UiText;Lcom/samsung/android/sdk/routines/v3/template/TimeOfDayPrecision;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;ZZ)V", "startKey", "endKey", "startDefault", "endDefault", "startPrimary", "endPrimary", "timeOfDayRange", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/TimeOfDayPrecision;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;ZZ)V", "Lcom/samsung/android/sdk/routines/v3/template/DateTimeRangeScope;", "dateTimeRange", "Ljava/time/DayOfWeek;", "dayOfWeekSelect", "(Ljava/lang/String;Ljava/util/Set;ZZ)V", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplatePresentation;", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateLifecycle;", "lifecycle", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateDisplay;", "display", "Lcom/samsung/android/sdk/routines/v3/template/ParameterRepresentationMode;", "parameterRepresentationMode", "Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplate;", "build$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplatePresentation;Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateLifecycle;Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplateDisplay;Lcom/samsung/android/sdk/routines/v3/template/ParameterRepresentationMode;)Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplate;", "build", "Ljava/util/ArrayList;", "Landroid/os/Bundle;", "Lkotlin/collections/ArrayList;", "childNodes$routine_plugin_sdk_4_0_27_release", "()Ljava/util/ArrayList;", "childNodes", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConfigTemplateScope {

    /* JADX INFO: renamed from: a */
    public final ConfigNodeIds f18184a;

    /* JADX INFO: renamed from: b */
    public final ActivationRules f18185b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f18186c;

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigTemplateScope() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public static final Unit m8670a(DateTimeRangeScope dateTimeRangeScope) {
        AbstractC6405j.m14278f(dateTimeRangeScope, "<this>");
        return Unit.f28134a;
    }

    public static /* synthetic */ void activated$default(ConfigTemplateScope configTemplateScope, ActivationExpression activationExpression, ActivationExpression activationExpression2, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activationExpression = null;
        }
        if ((i11 & 2) != 0) {
            activationExpression2 = null;
        }
        configTemplateScope.activated(activationExpression, activationExpression2, function1);
    }

    public static /* synthetic */ void appPicker$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, AppPickerCardinality appPickerCardinality, Integer num, boolean z11, AppFilter appFilter, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 8) != 0) {
            appPickerCardinality = AppPickerCardinality.SINGLE;
        }
        AppPickerCardinality appPickerCardinality2 = appPickerCardinality;
        if ((i11 & 16) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.appPicker(str, str2, z12, appPickerCardinality2, num2, z11, (i11 & 64) != 0 ? AppFilter.LAUNCHABLE_APPS : appFilter);
    }

    public static /* synthetic */ void booleanSelect$default(ConfigTemplateScope configTemplateScope, String str, String str2, String str3, BooleanPresentation booleanPresentation, boolean z9, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            booleanPresentation = BooleanPresentation.RADIO;
        }
        BooleanPresentation booleanPresentation2 = booleanPresentation;
        if ((i11 & 16) != 0) {
            z9 = false;
        }
        configTemplateScope.booleanSelect(str, str2, str3, booleanPresentation2, z9);
    }

    public static /* synthetic */ ConfigTemplate build$routine_plugin_sdk_4_0_27_release$default(ConfigTemplateScope configTemplateScope, ConfigTemplatePresentation configTemplatePresentation, ConfigTemplateLifecycle configTemplateLifecycle, ConfigTemplateDisplay configTemplateDisplay, ParameterRepresentationMode parameterRepresentationMode, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            configTemplateDisplay = new ConfigTemplateDisplay(null, null, null, null, null, 31, null);
        }
        if ((i11 & 8) != 0) {
            parameterRepresentationMode = ParameterRepresentationMode.MANUAL;
        }
        return configTemplateScope.build$routine_plugin_sdk_4_0_27_release(configTemplatePresentation, configTemplateLifecycle, configTemplateDisplay, parameterRepresentationMode);
    }

    public static /* synthetic */ void capsuleSelect$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        configTemplateScope.capsuleSelect(str, str2, z9, function1);
    }

    public static /* synthetic */ void checkboxGroup$default(ConfigTemplateScope configTemplateScope, String str, Set set, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        configTemplateScope.checkboxGroup(str, set, z9, function1);
    }

    public static /* synthetic */ void chipCollection$default(ConfigTemplateScope configTemplateScope, String str, String str2, ChipCollectionSource chipCollectionSource, Integer num, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            chipCollectionSource = ChipCollectionSource.MANUAL_INPUT;
        }
        ChipCollectionSource chipCollectionSource2 = chipCollectionSource;
        if ((i11 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.chipCollection(str, str2, chipCollectionSource2, num2, z12, z11);
    }

    public static /* synthetic */ void dateTimePicker$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, TemporalMode temporalMode, TemporalDefault temporalDefault, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            temporalMode = TemporalMode.DATE_TIME;
        }
        if ((i11 & 16) != 0) {
            temporalDefault = null;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.dateTimePicker(str, str2, z9, temporalMode, temporalDefault, z11);
    }

    public static /* synthetic */ void dateTimeRange$default(ConfigTemplateScope configTemplateScope, String str, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = new C10397c(7);
        }
        configTemplateScope.dateTimeRange(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dayOfWeekSelect$default(ConfigTemplateScope configTemplateScope, String str, Set set, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            set = null;
        }
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.dayOfWeekSelect(str, set, z9, z11);
    }

    public static /* synthetic */ void discreteSlider$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        configTemplateScope.discreteSlider(str, str2, z9, function1);
    }

    public static /* synthetic */ void entityReference$default(ConfigTemplateScope configTemplateScope, String str, String str2, EntityReferenceType entityReferenceType, EntityReferenceCardinality entityReferenceCardinality, String str3, boolean z9, boolean z11, String str4, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            entityReferenceCardinality = EntityReferenceCardinality.SINGLE;
        }
        configTemplateScope.entityReference(str, str2, entityReferenceType, entityReferenceCardinality, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? null : str4);
    }

    public static /* synthetic */ void group$default(ConfigTemplateScope configTemplateScope, UiText uiText, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uiText = null;
        }
        configTemplateScope.group(uiText, function1);
    }

    public static /* synthetic */ void horizontalRadioGroup$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        configTemplateScope.horizontalRadioGroup(str, str2, z9, function1);
    }

    public static /* synthetic */ void inlineDateTimePicker$default(ConfigTemplateScope configTemplateScope, String str, TemporalMode temporalMode, String str2, TemporalDefault temporalDefault, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            temporalDefault = null;
        }
        TemporalDefault temporalDefault2 = temporalDefault;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.inlineDateTimePicker(str, temporalMode, str2, temporalDefault2, z12, z11);
    }

    public static /* synthetic */ void locationPicker$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.locationPicker(str, str2, z9, z11);
    }

    public static /* synthetic */ void numberField$default(ConfigTemplateScope configTemplateScope, String str, InterfaceC5476e interfaceC5476e, UiText uiText, UiText uiText2, Float f11, boolean z9, boolean z11, NumericSemantic numericSemantic, DurationUnit durationUnit, NumericFormat numericFormat, UiText uiText3, NumericAdornment numericAdornment, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC5476e = null;
        }
        configTemplateScope.numberField(str, interfaceC5476e, (i11 & 4) != 0 ? null : uiText, (i11 & 8) != 0 ? null : uiText2, (i11 & 16) != 0 ? null : f11, (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? NumericSemantic.NUMBER : numericSemantic, (i11 & 256) != 0 ? null : durationUnit, (i11 & 512) != 0 ? new NumericFormat(0, null, 3, null) : numericFormat, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? null : uiText3, (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? null : numericAdornment);
    }

    public static /* synthetic */ void numberWheel$default(ConfigTemplateScope configTemplateScope, String str, C5479h c5479h, UiText uiText, Integer num, boolean z9, boolean z11, NumericSemantic numericSemantic, DurationUnit durationUnit, NumericFormat numericFormat, UiText uiText2, NumericAdornment numericAdornment, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            uiText = null;
        }
        if ((i11 & 8) != 0) {
            num = null;
        }
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        if ((i11 & 64) != 0) {
            numericSemantic = NumericSemantic.NUMBER;
        }
        if ((i11 & 128) != 0) {
            durationUnit = null;
        }
        if ((i11 & 256) != 0) {
            numericFormat = new NumericFormat(0, null, 3, null);
        }
        if ((i11 & 512) != 0) {
            uiText2 = null;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            numericAdornment = null;
        }
        configTemplateScope.numberWheel(str, c5479h, uiText, num, z9, z11, numericSemantic, durationUnit, numericFormat, uiText2, numericAdornment);
    }

    public static /* synthetic */ void radioGroup$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        configTemplateScope.radioGroup(str, str2, z9, function1);
    }

    public static /* synthetic */ void textArea$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.textArea(str, str2, z9, z11);
    }

    public static /* synthetic */ void textField$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.textField(str, str2, z9, z11);
    }

    public static /* synthetic */ void timeOfDay$default(ConfigTemplateScope configTemplateScope, String str, String str2, TimeOfDayPrecision timeOfDayPrecision, TemporalDefault.Time time, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            timeOfDayPrecision = TimeOfDayPrecision.MINUTE;
        }
        if ((i11 & 8) != 0) {
            time = null;
        }
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.timeOfDay(str, str2, timeOfDayPrecision, time, z9, z11);
    }

    public static /* synthetic */ void timeOfDayRange$default(ConfigTemplateScope configTemplateScope, String str, String str2, TimeOfDayPrecision timeOfDayPrecision, TemporalDefault.Time time, TemporalDefault.Time time2, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            timeOfDayPrecision = TimeOfDayPrecision.MINUTE;
        }
        configTemplateScope.timeOfDayRange(str, str2, timeOfDayPrecision, (i11 & 8) != 0 ? null : time, (i11 & 16) != 0 ? null : time2, (i11 & 32) != 0 ? false : z9, (i11 & 64) != 0 ? false : z11);
    }

    public final void activated(ActivationExpression visibleWhen, ActivationExpression enabledWhen, Function1 block) {
        AbstractC6405j.m14278f(block, "block");
        if (visibleWhen == null && enabledWhen == null) {
            throw new IllegalArgumentException("activated requires visibleWhen or enabledWhen");
        }
        ArrayList arrayList = this.f18186c;
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, ActivationDslKt.merge(this.f18185b, new ActivationRules(visibleWhen, enabledWhen)));
        block.invoke(configTemplateScope);
        AbstractC7337t.m15788r(arrayList, configTemplateScope.f18186c);
    }

    public final void appPicker(String key, String label, boolean required, AppPickerCardinality cardinality, Integer maxCount, boolean primary, AppFilter filter) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(cardinality, "cardinality");
        AbstractC6405j.m14278f(filter, "filter");
        appPicker(key, new UiText.Literal(label, null, 2, null), required, cardinality, maxCount, primary, filter);
    }

    public final void booleanSelect(String key, String onLabel, String offLabel, BooleanPresentation presentation, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(onLabel, "onLabel");
        AbstractC6405j.m14278f(offLabel, "offLabel");
        AbstractC6405j.m14278f(presentation, "presentation");
        booleanSelect(key, new UiText.Literal(onLabel, null, 2, null), new UiText.Literal(offLabel, null, 2, null), presentation, primary);
    }

    public final ConfigTemplate build$routine_plugin_sdk_4_0_27_release(ConfigTemplatePresentation presentation, ConfigTemplateLifecycle lifecycle, ConfigTemplateDisplay display, ParameterRepresentationMode parameterRepresentationMode) {
        AbstractC6405j.m14278f(presentation, "presentation");
        AbstractC6405j.m14278f(lifecycle, "lifecycle");
        AbstractC6405j.m14278f(display, "display");
        AbstractC6405j.m14278f(parameterRepresentationMode, "parameterRepresentationMode");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m8676a(linkedHashSet, this.f18186c);
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(AbstractC7332o.m15744f0(AbstractC7332o.m15744f0(display.getOrder(), display.getLabels().keySet()), display.getHiddenKeys()), AbstractC7333p.m15781k(display.getPrimarySummaryKey()));
        if (!arrayListM15744f0.isEmpty()) {
            Iterator it = arrayListM15744f0.iterator();
            while (it.hasNext()) {
                if (!linkedHashSet.contains((String) it.next())) {
                    throw new IllegalArgumentException("display declarations must reference declared parameter keys");
                }
            }
        }
        Bundle bundle = new Bundle();
        ConfigTemplate.Companion companion = ConfigTemplate.INSTANCE;
        bundle.putInt(companion.getSCHEMA_VERSION_KEY$routine_plugin_sdk_4_0_27_release(), companion.getSCHEMA_VERSION_1$routine_plugin_sdk_4_0_27_release());
        bundle.putString(companion.getPRESENTATION_KEY$routine_plugin_sdk_4_0_27_release(), presentation.getWireId());
        if (parameterRepresentationMode == ParameterRepresentationMode.AUTO) {
            bundle.putString(companion.m8667x12e04cc2(), parameterRepresentationMode.getWireId());
        }
        bundle.putString(companion.getCACHE_CLASS_KEY$routine_plugin_sdk_4_0_27_release(), lifecycle.getEffectiveCacheClass$routine_plugin_sdk_4_0_27_release().getWireId());
        if (lifecycle.getEffectiveCacheClass$routine_plugin_sdk_4_0_27_release() != ConfigTemplateCacheClass.DYNAMIC) {
            bundle.putString(companion.getREVISION_KEY$routine_plugin_sdk_4_0_27_release(), lifecycle.getRevision());
            bundle.putParcelableArrayList(companion.getDEPENDENCY_SNAPSHOT_KEY$routine_plugin_sdk_4_0_27_release(), lifecycle.getDependencySnapshot().toWireBundles$routine_plugin_sdk_4_0_27_release());
        }
        if (!display.equals(new ConfigTemplateDisplay(null, null, null, null, null, 31, null))) {
            bundle.putBundle(companion.getDISPLAY_KEY$routine_plugin_sdk_4_0_27_release(), display.toWireBundle$routine_plugin_sdk_4_0_27_release());
        }
        bundle.putParcelableArrayList(companion.getNODES_KEY$routine_plugin_sdk_4_0_27_release(), this.f18186c);
        return new ConfigTemplate(bundle);
    }

    public final void capsuleSelect(String key, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        capsuleSelect(key, false, block);
    }

    public final void checkboxGroup(String key, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        checkboxGroup(key, false, block);
    }

    public final ArrayList<Bundle> childNodes$routine_plugin_sdk_4_0_27_release() {
        return this.f18186c;
    }

    public final void chipCollection(String key, String addLabel, ChipCollectionSource source, Integer maxCount, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(addLabel, "addLabel");
        AbstractC6405j.m14278f(source, "source");
        chipCollection(key, new UiText.Literal(addLabel, null, 2, null), source, maxCount, required, primary);
    }

    public final void continuousSlider(String key, String label, NumericSemantic semantic, C5479h range, C5479h dangerRange, Integer num, boolean required, boolean primary, DurationUnit durationUnit, NumericFormat format, UiText suffix, NumericAdornment adornment) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(semantic, "semantic");
        AbstractC6405j.m14278f(range, "range");
        AbstractC6405j.m14278f(format, "format");
        continuousSlider(key, new UiText.Literal(label, null, 2, null), semantic, range, dangerRange, num, required, primary, durationUnit, format, suffix, adornment);
    }

    public final void dateTimePicker(String key, String label, boolean required, TemporalMode mode, TemporalDefault temporalDefault, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(mode, "mode");
        dateTimePicker(key, label != null ? new UiText.Literal(label, null, 2, null) : new UiText.Literal(key, null, 2, null), required, mode, temporalDefault, primary);
    }

    public final void dateTimeRange(String startKey, Function1 block) {
        AbstractC6405j.m14278f(startKey, "startKey");
        AbstractC6405j.m14278f(block, "block");
        if (AbstractC12165o.m21648C(startKey)) {
            throw new IllegalArgumentException("dateTimeRange startKey must not be blank");
        }
        DateTimeRangeScope dateTimeRangeScope = new DateTimeRangeScope();
        block.invoke(dateTimeRangeScope);
        ArrayList arrayListM15704u = AbstractC7329l.m15704u(new String[]{startKey, dateTimeRangeScope.getEndKey(), dateTimeRangeScope.getAllDayKey()});
        if (arrayListM15704u.size() != AbstractC7332o.m15712B(arrayListM15704u).size()) {
            throw new IllegalArgumentException("dateTimeRange parameter keys must be unique");
        }
        if (dateTimeRangeScope.getEndDefault() != null && dateTimeRangeScope.getEndKey() == null) {
            throw new IllegalArgumentException("endDefault requires endKey");
        }
        if (dateTimeRangeScope.getAllDayDefault() != null && dateTimeRangeScope.getAllDayKey() == null) {
            throw new IllegalArgumentException("allDayDefault requires allDayKey");
        }
        boolean startPrimary = dateTimeRangeScope.getStartPrimary();
        TemporalDefault.DateTime startDefault = dateTimeRangeScope.getStartDefault();
        Bundle bundle = null;
        ArrayList<? extends Parcelable> arrayListM15771a = AbstractC7333p.m15771a(m8669a("start", startKey, "date_time", "sdk_parameter", true, startPrimary, startDefault != null ? startDefault.toWireBundle$routine_plugin_sdk_4_0_27_release() : null));
        String endKey = dateTimeRangeScope.getEndKey();
        if (endKey != null) {
            boolean endPrimary = dateTimeRangeScope.getEndPrimary();
            TemporalDefault.DateTime endDefault = dateTimeRangeScope.getEndDefault();
            arrayListM15771a.add(m8669a("end", endKey, "date_time", "sdk_parameter", false, endPrimary, endDefault != null ? endDefault.toWireBundle$routine_plugin_sdk_4_0_27_release() : null));
        }
        String allDayKey = dateTimeRangeScope.getAllDayKey();
        if (allDayKey != null) {
            boolean allDayPrimary = dateTimeRangeScope.getAllDayPrimary();
            Boolean allDayDefault = dateTimeRangeScope.getAllDayDefault();
            if (allDayDefault != null) {
                boolean zBooleanValue = allDayDefault.booleanValue();
                bundle = new Bundle();
                bundle.putString("kind", "boolean");
                bundle.putBoolean("boolean_value", zBooleanValue);
            }
            arrayListM15771a.add(m8669a("all_day", allDayKey, "boolean", "boolean", false, allDayPrimary, bundle));
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundleM8677a = m8677a("date-time-range", new Bundle(), new ArrayList());
        bundleM8677a.putParcelableArrayList("bindings", arrayListM15771a);
        arrayList.add(bundleM8677a);
    }

    public final void dayOfWeekSelect(String key, Set<? extends DayOfWeek> set, boolean required, boolean primary) {
        ArrayList arrayList;
        AbstractC6405j.m14278f(key, "key");
        if (set != null && set.isEmpty()) {
            throw new IllegalArgumentException("dayOfWeekSelect default must not be empty");
        }
        Bundle bundle = null;
        if (set != null) {
            List listM15754p0 = AbstractC7332o.m15754p0(set, new Comparator() { // from class: com.samsung.android.sdk.routines.v3.template.ConfigTemplateScope$dayOfWeekSelect$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t5, T t8) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((DayOfWeek) t5).getValue()), Integer.valueOf(((DayOfWeek) t8).getValue()));
                }
            });
            arrayList = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
            Iterator it = listM15754p0.iterator();
            while (it.hasNext()) {
                arrayList.add(ConfigTemplateDslKt.access$getWireId((DayOfWeek) it.next()));
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = this.f18186c;
        Bundle bundle2 = new Bundle();
        if (arrayList != null) {
            bundle = new Bundle();
            bundle.putString("kind", "list");
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                Bundle bundle3 = new Bundle();
                bundle3.putString("kind", "enum");
                bundle3.putString("string_value", (String) obj);
                arrayList3.add(bundle3);
            }
            bundle.putParcelableArrayList(StateHandler.VALUES, new ArrayList<>(arrayList3));
        }
        arrayList2.add(m8668a(this, "day-of-week-select", key, "day_of_week", "string_array", required, primary, bundle2, "list", bundle, null, LvmCommonValues.INPUT_MAJOR_LENGTH));
    }

    public final void description(String text) {
        AbstractC6405j.m14278f(text, "text");
        description(new UiText.Literal(text, null, 2, null));
    }

    public final void discreteSlider(String key, String str, boolean required, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        discreteSlider(key, str, required, false, block);
    }

    public final void enabledWhen(ActivationExpression expression, Function1 block) {
        AbstractC6405j.m14278f(expression, "expression");
        AbstractC6405j.m14278f(block, "block");
        ArrayList arrayList = this.f18186c;
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, ActivationDslKt.merge(this.f18185b, new ActivationRules(null, expression, 1, null)));
        block.invoke(configTemplateScope);
        AbstractC7337t.m15788r(arrayList, configTemplateScope.f18186c);
    }

    public final void entityReference(String key, String label, EntityReferenceType entityType, EntityReferenceCardinality cardinality, String emptyText, boolean required, boolean primary, String dialogTitle) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(cardinality, "cardinality");
        entityReference(key, new UiText.Literal(label, null, 2, null), entityType, cardinality, emptyText != null ? new UiText.Literal(emptyText, null, 2, null) : null, required, primary, dialogTitle != null ? new UiText.Literal(dialogTitle, null, 2, null) : null);
    }

    public final void group(String subtitle, Function1 block) {
        AbstractC6405j.m14278f(subtitle, "subtitle");
        AbstractC6405j.m14278f(block, "block");
        group(new UiText.Literal(subtitle, null, 2, null), block);
    }

    public final void horizontalRadioGroup(String key, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        horizontalRadioGroup(key, false, block);
    }

    public final void inlineDateTimePicker(String key, TemporalMode mode, String label, TemporalDefault temporalDefault, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(label, "label");
        inlineDateTimePicker(key, mode, new UiText.Literal(label, null, 2, null), temporalDefault, required, primary);
    }

    public final void locationPicker(String key, String label, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        locationPicker(key, new UiText.Literal(label, null, 2, null), required, primary);
    }

    public final void numberField(String key, InterfaceC5476e range, UiText title, UiText unitSuffix, Float f11, boolean required, boolean primary, NumericSemantic semantic, DurationUnit durationUnit, NumericFormat format, UiText suffix, NumericAdornment adornment) {
        Bundle bundle;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(semantic, "semantic");
        AbstractC6405j.m14278f(format, "format");
        if (range != null) {
            C5475d c5475d = (C5475d) range;
            float f12 = c5475d.f25221b;
            float f13 = c5475d.f25220a;
            if (Math.abs(Float.valueOf(f13).floatValue()) > Float.MAX_VALUE || Math.abs(Float.valueOf(f12).floatValue()) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("numberField range values must be finite");
            }
            if (Float.valueOf(f13).floatValue() > Float.valueOf(f12).floatValue()) {
                throw new IllegalArgumentException("numberField range must not be empty");
            }
        }
        m8673a(semantic, durationUnit, format);
        if (f11 != null) {
            float fFloatValue = f11.floatValue();
            if (Math.abs(fFloatValue) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("numberField default must be finite");
            }
            if (range != null) {
                C5475d c5475d2 = (C5475d) range;
                if (fFloatValue < Float.valueOf(c5475d2.f25220a).floatValue() || fFloatValue > Float.valueOf(c5475d2.f25221b).floatValue()) {
                    throw new IllegalArgumentException("numberField default must be within range");
                }
            }
        }
        ArrayList arrayList = this.f18186c;
        String wireId = semantic.getWireId();
        Bundle bundle2 = new Bundle();
        if (range != null) {
            C5475d c5475d3 = (C5475d) range;
            float fFloatValue2 = Float.valueOf(c5475d3.f25220a).floatValue();
            float fFloatValue3 = Float.valueOf(c5475d3.f25221b).floatValue();
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("min_value", fFloatValue2);
            bundle3.putFloat("max_value", fFloatValue3);
            bundle2.putBundle("range", bundle3);
        }
        if (title != null) {
            bundle2.putBundle("title", UiTextKt.toWireBundle(title));
        }
        if (unitSuffix != null) {
            bundle2.putBundle("unit_suffix", UiTextKt.toWireBundle(unitSuffix));
        }
        m8672a(bundle2, durationUnit, format, suffix, adornment);
        if (f11 != null) {
            float fFloatValue4 = f11.floatValue();
            bundle = new Bundle();
            bundle.putString("kind", TextConst.KEY_PARAM_NUMBER);
            bundle.putFloat("number_value", fFloatValue4);
        } else {
            bundle = null;
        }
        arrayList.add(m8668a(this, "number-field", key, wireId, "float", required, primary, bundle2, null, bundle, null, 1664));
    }

    public final void numberWheel(String key, C5479h range, UiText unitLabel, Integer num, boolean required, boolean primary, NumericSemantic semantic, DurationUnit durationUnit, NumericFormat format, UiText suffix, NumericAdornment adornment) {
        Bundle bundle;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(range, "range");
        int i11 = range.f25223b;
        int i12 = range.f25222a;
        AbstractC6405j.m14278f(semantic, "semantic");
        AbstractC6405j.m14278f(format, "format");
        m8675a(range, "numberWheel range");
        m8673a(semantic, durationUnit, format);
        if (num != null) {
            int iIntValue = num.intValue();
            m8671a(iIntValue, "numberWheel default");
            if (iIntValue > i11 || i12 > iIntValue) {
                throw new IllegalArgumentException("numberWheel default must be within range");
            }
        }
        ArrayList arrayList = this.f18186c;
        String wireId = semantic.getWireId();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        bundle3.putFloat("min_value", i12);
        bundle3.putFloat("max_value", i11);
        bundle2.putBundle("range", bundle3);
        if (unitLabel != null) {
            bundle2.putBundle("unit_label", UiTextKt.toWireBundle(unitLabel));
        }
        m8672a(bundle2, durationUnit, format, suffix, adornment);
        if (num != null) {
            float fIntValue = num.intValue();
            bundle = new Bundle();
            bundle.putString("kind", TextConst.KEY_PARAM_NUMBER);
            bundle.putFloat("number_value", fIntValue);
        } else {
            bundle = null;
        }
        arrayList.add(m8668a(this, "number-wheel", key, wireId, "float", required, primary, bundle2, null, bundle, null, 1664));
    }

    public final void radioGroup(String key, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        radioGroup(key, false, block);
    }

    public final void textArea(String key, String placeholder, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(placeholder, "placeholder");
        textArea(key, new UiText.Literal(placeholder, null, 2, null), required, primary);
    }

    public final void textField(String key, String placeholder, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(placeholder, "placeholder");
        textField(key, new UiText.Literal(placeholder, null, 2, null), required, primary);
    }

    public final void timeOfDay(String key, String label, TimeOfDayPrecision precision, TemporalDefault.Time time, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(precision, "precision");
        this.f18186c.add(m8678a(key, label != null ? new UiText.Literal(label, null, 2, null) : null, precision, time, required, primary));
    }

    public final void timeOfDayRange(String startKey, String endKey, TimeOfDayPrecision precision, TemporalDefault.Time startDefault, TemporalDefault.Time endDefault, boolean startPrimary, boolean endPrimary) {
        AbstractC6405j.m14278f(startKey, "startKey");
        AbstractC6405j.m14278f(endKey, "endKey");
        AbstractC6405j.m14278f(precision, "precision");
        if (AbstractC12165o.m21648C(startKey)) {
            throw new IllegalArgumentException("timeOfDayRange startKey must not be blank");
        }
        if (AbstractC12165o.m21648C(endKey)) {
            throw new IllegalArgumentException("timeOfDayRange endKey must not be blank");
        }
        if (startKey.equals(endKey)) {
            throw new IllegalArgumentException("timeOfDayRange parameter keys must be unique");
        }
        m8674a(startDefault, precision, "timeOfDayRange startDefault");
        m8674a(endDefault, precision, "timeOfDayRange endDefault");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putString("precision", precision.getWireId());
        Bundle bundleM8677a = m8677a("time-of-day-range", bundle, new ArrayList());
        bundleM8677a.putParcelableArrayList("bindings", AbstractC7333p.m15771a(m8669a("start", startKey, "time_of_day", "sdk_parameter", true, startPrimary, startDefault != null ? startDefault.toWireBundle$routine_plugin_sdk_4_0_27_release() : null), m8669a("end", endKey, "time_of_day", "sdk_parameter", true, endPrimary, endDefault != null ? endDefault.toWireBundle$routine_plugin_sdk_4_0_27_release() : null)));
        arrayList.add(bundleM8677a);
    }

    public final void visibleWhen(ActivationExpression expression, Function1 block) {
        AbstractC6405j.m14278f(expression, "expression");
        AbstractC6405j.m14278f(block, "block");
        ArrayList arrayList = this.f18186c;
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, ActivationDslKt.merge(this.f18185b, new ActivationRules(expression, null, 2, null)));
        block.invoke(configTemplateScope);
        AbstractC7337t.m15788r(arrayList, configTemplateScope.f18186c);
    }

    public ConfigTemplateScope(ConfigNodeIds nodeIds, ActivationRules activationRules) {
        AbstractC6405j.m14278f(nodeIds, "nodeIds");
        this.f18184a = nodeIds;
        this.f18185b = activationRules;
        this.f18186c = new ArrayList();
    }

    public static /* synthetic */ void discreteSlider$default(ConfigTemplateScope configTemplateScope, String str, String str2, boolean z9, boolean z11, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        configTemplateScope.discreteSlider(str, str3, z9, z11, function1);
    }

    public static /* synthetic */ void inlineDateTimePicker$default(ConfigTemplateScope configTemplateScope, String str, TemporalMode temporalMode, UiText uiText, TemporalDefault temporalDefault, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            uiText = null;
        }
        if ((i11 & 8) != 0) {
            temporalDefault = null;
        }
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.inlineDateTimePicker(str, temporalMode, uiText, temporalDefault, z9, z11);
    }

    public static /* synthetic */ void locationPicker$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.locationPicker(str, uiText, z9, z11);
    }

    public static /* synthetic */ void textArea$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            uiText = null;
        }
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.textArea(str, uiText, z9, z11);
    }

    public static /* synthetic */ void textField$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            uiText = null;
        }
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        configTemplateScope.textField(str, uiText, z9, z11);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m8679a(String str, String str2, TemporalMode temporalMode, UiText uiText, boolean z9, boolean z11, TemporalDefault temporalDefault) {
        if (temporalDefault != null && temporalDefault.getMode() != temporalMode) {
            throw new IllegalArgumentException("temporal default must match picker mode");
        }
        String semanticType = temporalMode.getSemanticType();
        Bundle bundle = new Bundle();
        bundle.putString("mode", temporalMode.getWireId());
        if (uiText != null) {
            bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(uiText));
        }
        return m8668a(this, str, str2, semanticType, "sdk_parameter", z9, z11, bundle, null, temporalDefault != null ? temporalDefault.toWireBundle$routine_plugin_sdk_4_0_27_release() : null, null, 1664);
    }

    public final void appPicker(String key, UiText label, boolean required, AppPickerCardinality cardinality, Integer maxCount, boolean primary, AppFilter filter) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(cardinality, "cardinality");
        AbstractC6405j.m14278f(filter, "filter");
        if (maxCount != null && maxCount.intValue() <= 0) {
            throw new IllegalArgumentException("appPicker maxCount must be positive");
        }
        if (cardinality != AppPickerCardinality.LIST && maxCount != null) {
            throw new IllegalArgumentException("appPicker maxCount requires list cardinality");
        }
        ArrayList arrayList = this.f18186c;
        String storageType = cardinality.getStorageType();
        String wireId = cardinality.getWireId();
        Bundle bundle = new Bundle();
        bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        if (maxCount != null) {
            bundle.putInt("max_count", maxCount.intValue());
        }
        bundle.putString("filter", filter.getWireId$routine_plugin_sdk_4_0_27_release());
        arrayList.add(m8668a(this, "app-picker", key, "app", storageType, required, primary, bundle, wireId, null, null, 1792));
    }

    public final void booleanSelect(String key, String onLabel, String offLabel, boolean z9, BooleanPresentation presentation, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(onLabel, "onLabel");
        AbstractC6405j.m14278f(offLabel, "offLabel");
        AbstractC6405j.m14278f(presentation, "presentation");
        booleanSelect(key, new UiText.Literal(onLabel, null, 2, null), new UiText.Literal(offLabel, null, 2, null), z9, presentation, primary);
    }

    public final void capsuleSelect(String key, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        CapsuleSelectScope capsuleSelectScope = new CapsuleSelectScope();
        block.invoke(capsuleSelectScope);
        if (capsuleSelectScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            throw new IllegalArgumentException("capsuleSelect requires at least one option");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("options", capsuleSelectScope.getOptions$routine_plugin_sdk_4_0_27_release());
        arrayList.add(m8668a(this, "capsule-select", key, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle, null, null, null, 1920));
    }

    public final void checkboxGroup(String key, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, this.f18185b);
        CheckboxGroupScope checkboxGroupScope = new CheckboxGroupScope(key, configTemplateScope);
        block.invoke(checkboxGroupScope);
        if (checkboxGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            throw new IllegalArgumentException("checkboxGroup requires at least one option");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("options", checkboxGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
        arrayList.add(m8668a(this, "checkbox-group", key, "enum", "string_array", true, primary, bundle, "list", null, configTemplateScope.childNodes$routine_plugin_sdk_4_0_27_release(), 768));
    }

    public final void chipCollection(String key, UiText addLabel, ChipCollectionSource source, Integer maxCount, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(addLabel, "addLabel");
        AbstractC6405j.m14278f(source, "source");
        if (maxCount != null && maxCount.intValue() <= 0) {
            throw new IllegalArgumentException("chipCollection maxCount must be positive");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle("add_label", UiTextKt.toWireBundle(addLabel));
        bundle.putString(TextConst.KEY_PARAM_SOURCE, source.getWireId$routine_plugin_sdk_4_0_27_release());
        if (maxCount != null) {
            bundle.putInt("max_count", maxCount.intValue());
        }
        arrayList.add(m8668a(this, "chip-collection", key, TextConst.KEY_PARAM_STRING, "string_array", required, primary, bundle, "list", null, null, 1792));
    }

    public final void dateTimePicker(String key, UiText label, boolean required, TemporalMode mode, TemporalDefault temporalDefault, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(mode, "mode");
        this.f18186c.add(m8679a("date-time-picker", key, mode, label, required, primary, temporalDefault));
    }

    public final void description(UiText text) {
        AbstractC6405j.m14278f(text, "text");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle("text", UiTextKt.toWireBundle(text));
        arrayList.add(m8677a("description", bundle, new ArrayList()));
    }

    public final void discreteSlider(String key, String str, boolean required, boolean primary, Function1 block) {
        Bundle bundle;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        DiscreteSliderScope discreteSliderScope = new DiscreteSliderScope();
        block.invoke(discreteSliderScope);
        if (discreteSliderScope.getSteps$routine_plugin_sdk_4_0_27_release().size() < 2) {
            throw new IllegalArgumentException("discreteSlider requires at least two steps");
        }
        if (str != null && !discreteSliderScope.getValues$routine_plugin_sdk_4_0_27_release().contains(str)) {
            throw new IllegalArgumentException("default must match a discreteSlider step");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelableArrayList("steps", discreteSliderScope.getSteps$routine_plugin_sdk_4_0_27_release());
        if (str != null) {
            bundle = new Bundle();
            bundle.putString("kind", "enum");
            bundle.putString("string_value", str);
        } else {
            bundle = null;
        }
        arrayList.add(m8668a(this, "discrete-slider", key, "enum", TextConst.KEY_PARAM_STRING, required, primary, bundle2, null, bundle, null, 1664));
    }

    public final void group(UiText subtitle, Function1 block) {
        AbstractC6405j.m14278f(block, "block");
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, this.f18185b);
        block.invoke(configTemplateScope);
        Bundle bundle = new Bundle();
        if (subtitle != null) {
            bundle.putBundle("subtitle", UiTextKt.toWireBundle(subtitle));
        }
        this.f18186c.add(m8677a("group", bundle, configTemplateScope.f18186c));
    }

    public final void horizontalRadioGroup(String key, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        HorizontalRadioGroupScope horizontalRadioGroupScope = new HorizontalRadioGroupScope();
        block.invoke(horizontalRadioGroupScope);
        if (horizontalRadioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            throw new IllegalArgumentException("horizontalRadioGroup requires at least one option");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("options", horizontalRadioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
        arrayList.add(m8668a(this, "horizontal-radio-group", key, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle, null, null, null, 1920));
    }

    public final void inlineDateTimePicker(String key, TemporalMode mode, UiText label, TemporalDefault temporalDefault, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(mode, "mode");
        this.f18186c.add(m8679a("inline-date-time-picker", key, mode, label, required, primary, temporalDefault));
    }

    public final void locationPicker(String key, UiText label, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        arrayList.add(m8668a(this, "location-picker", key, "location", "sdk_parameter", required, primary, bundle, null, null, null, 1920));
    }

    public final void radioGroup(String key, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(block, "block");
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, this.f18185b);
        RadioGroupScope radioGroupScope = new RadioGroupScope(key, configTemplateScope);
        block.invoke(radioGroupScope);
        if (radioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            throw new IllegalArgumentException("radioGroup requires at least one option");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("options", radioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
        arrayList.add(m8668a(this, "radio-group", key, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle, null, null, configTemplateScope.childNodes$routine_plugin_sdk_4_0_27_release(), 896));
    }

    public final void textArea(String key, UiText placeholder, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        if (placeholder != null) {
            bundle.putBundle("placeholder", UiTextKt.toWireBundle(placeholder));
        }
        arrayList.add(m8668a(this, "text-area", key, TextConst.KEY_PARAM_STRING, TextConst.KEY_PARAM_STRING, required, primary, bundle, null, null, null, 1920));
    }

    public final void textField(String key, UiText placeholder, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        if (placeholder != null) {
            bundle.putBundle("placeholder", UiTextKt.toWireBundle(placeholder));
        }
        arrayList.add(m8668a(this, "text-field", key, TextConst.KEY_PARAM_STRING, TextConst.KEY_PARAM_STRING, required, primary, bundle, null, null, null, 1920));
    }

    public final void timeOfDay(String key, UiText label, TimeOfDayPrecision precision, TemporalDefault.Time time, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(precision, "precision");
        this.f18186c.add(m8678a(key, label, precision, time, required, primary));
    }

    public static /* synthetic */ void booleanSelect$default(ConfigTemplateScope configTemplateScope, String str, String str2, String str3, boolean z9, BooleanPresentation booleanPresentation, boolean z11, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            booleanPresentation = BooleanPresentation.RADIO;
        }
        BooleanPresentation booleanPresentation2 = booleanPresentation;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.booleanSelect(str, str2, str3, z9, booleanPresentation2, z11);
    }

    public static /* synthetic */ void chipCollection$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, ChipCollectionSource chipCollectionSource, Integer num, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            chipCollectionSource = ChipCollectionSource.MANUAL_INPUT;
        }
        ChipCollectionSource chipCollectionSource2 = chipCollectionSource;
        if ((i11 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.chipCollection(str, uiText, chipCollectionSource2, num2, z12, z11);
    }

    public static /* synthetic */ void dateTimePicker$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, boolean z9, TemporalMode temporalMode, TemporalDefault temporalDefault, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 8) != 0) {
            temporalMode = TemporalMode.DATE_TIME;
        }
        TemporalMode temporalMode2 = temporalMode;
        if ((i11 & 16) != 0) {
            temporalDefault = null;
        }
        TemporalDefault temporalDefault2 = temporalDefault;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.dateTimePicker(str, uiText, z12, temporalMode2, temporalDefault2, z11);
    }

    public static /* synthetic */ void entityReference$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, EntityReferenceType entityReferenceType, EntityReferenceCardinality entityReferenceCardinality, UiText uiText2, boolean z9, boolean z11, UiText uiText3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            entityReferenceCardinality = EntityReferenceCardinality.SINGLE;
        }
        configTemplateScope.entityReference(str, uiText, entityReferenceType, entityReferenceCardinality, (i11 & 16) != 0 ? null : uiText2, (i11 & 32) != 0 ? true : z9, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? null : uiText3);
    }

    public static /* synthetic */ void locationPicker$default(ConfigTemplateScope configTemplateScope, String str, String str2, String str3, boolean z9, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = true;
        }
        if ((i11 & 32) != 0) {
            z12 = false;
        }
        if ((i11 & 64) != 0) {
            z13 = false;
        }
        configTemplateScope.locationPicker(str, str2, str3, z9, z11, z12, z13);
    }

    public static /* synthetic */ void timeOfDay$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, TimeOfDayPrecision timeOfDayPrecision, TemporalDefault.Time time, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            timeOfDayPrecision = TimeOfDayPrecision.MINUTE;
        }
        TimeOfDayPrecision timeOfDayPrecision2 = timeOfDayPrecision;
        if ((i11 & 8) != 0) {
            time = null;
        }
        TemporalDefault.Time time2 = time;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.timeOfDay(str, uiText, timeOfDayPrecision2, time2, z12, z11);
    }

    public final void booleanSelect(String key, UiText onLabel, UiText offLabel, BooleanPresentation presentation, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(onLabel, "onLabel");
        AbstractC6405j.m14278f(offLabel, "offLabel");
        AbstractC6405j.m14278f(presentation, "presentation");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle("on_label", UiTextKt.toWireBundle(onLabel));
        bundle.putBundle("off_label", UiTextKt.toWireBundle(offLabel));
        bundle.putString("presentation", presentation.getWireId());
        arrayList.add(m8668a(this, "boolean-select", key, "boolean", "boolean", true, primary, bundle, null, null, null, 1920));
    }

    public final void continuousSlider(String key, UiText label, NumericSemantic semantic, C5479h range, C5479h dangerRange, Integer num, boolean required, boolean primary, DurationUnit durationUnit, NumericFormat format, UiText suffix, NumericAdornment adornment) {
        Bundle bundle;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(semantic, "semantic");
        AbstractC6405j.m14278f(range, "range");
        int i11 = range.f25223b;
        int i12 = range.f25222a;
        AbstractC6405j.m14278f(format, "format");
        m8675a(range, "continuousSlider range");
        m8673a(semantic, durationUnit, format);
        if (dangerRange != null) {
            m8675a(dangerRange, "continuousSlider dangerRange");
            if (dangerRange.f25222a < i12 || dangerRange.f25223b > i11) {
                throw new IllegalArgumentException("continuousSlider dangerRange must be within range");
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            m8671a(iIntValue, "continuousSlider default");
            if (iIntValue > i11 || i12 > iIntValue) {
                throw new IllegalArgumentException("continuousSlider default must be within range");
            }
        }
        ArrayList arrayList = this.f18186c;
        String wireId = semantic.getWireId();
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        float f11 = i11;
        Bundle bundle3 = new Bundle();
        bundle3.putFloat("min_value", i12);
        bundle3.putFloat("max_value", f11);
        bundle2.putBundle("range", bundle3);
        if (dangerRange != null) {
            float f12 = dangerRange.f25222a;
            float f13 = dangerRange.f25223b;
            Bundle bundle4 = new Bundle();
            bundle4.putFloat("min_value", f12);
            bundle4.putFloat("max_value", f13);
            bundle2.putBundle("danger_range", bundle4);
        }
        m8672a(bundle2, durationUnit, format, suffix, adornment);
        if (num != null) {
            float fIntValue = num.intValue();
            bundle = new Bundle();
            bundle.putString("kind", TextConst.KEY_PARAM_NUMBER);
            bundle.putFloat("number_value", fIntValue);
        } else {
            bundle = null;
        }
        arrayList.add(m8668a(this, "continuous-slider", key, wireId, "float", required, primary, bundle2, null, bundle, null, 1664));
    }

    public static /* synthetic */ void appPicker$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, boolean z9, AppPickerCardinality appPickerCardinality, Integer num, boolean z11, AppFilter appFilter, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 8) != 0) {
            appPickerCardinality = AppPickerCardinality.SINGLE;
        }
        AppPickerCardinality appPickerCardinality2 = appPickerCardinality;
        if ((i11 & 16) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.appPicker(str, uiText, z12, appPickerCardinality2, num2, z11, (i11 & 64) != 0 ? AppFilter.LAUNCHABLE_APPS : appFilter);
    }

    public static /* synthetic */ void locationPicker$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, String str2, boolean z9, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = true;
        }
        if ((i11 & 32) != 0) {
            z12 = false;
        }
        if ((i11 & 64) != 0) {
            z13 = false;
        }
        configTemplateScope.locationPicker(str, uiText, str2, z9, z11, z12, z13);
    }

    public static /* synthetic */ void booleanSelect$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, UiText uiText2, BooleanPresentation booleanPresentation, boolean z9, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            booleanPresentation = BooleanPresentation.RADIO;
        }
        BooleanPresentation booleanPresentation2 = booleanPresentation;
        if ((i11 & 16) != 0) {
            z9 = false;
        }
        configTemplateScope.booleanSelect(str, uiText, uiText2, booleanPresentation2, z9);
    }

    public static /* synthetic */ void chipCollection$default(ConfigTemplateScope configTemplateScope, String str, String str2, ValueSource valueSource, Integer num, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.chipCollection(str, str2, valueSource, num2, z12, z11);
    }

    public final void entityReference(String key, UiText label, EntityReferenceType entityType, EntityReferenceCardinality cardinality, UiText emptyText, boolean required, boolean primary, UiText dialogTitle) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(cardinality, "cardinality");
        ArrayList arrayList = this.f18186c;
        String wireId = entityType.getWireId();
        String wireId2 = cardinality.getWireId();
        Bundle bundle = new Bundle();
        bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
        if (emptyText != null) {
            bundle.putBundle("empty_text", UiTextKt.toWireBundle(emptyText));
        }
        if (dialogTitle != null) {
            bundle.putBundle("dialog_title", UiTextKt.toWireBundle(dialogTitle));
        }
        arrayList.add(m8668a(this, "entity-reference", key, wireId, "sdk_parameter", required, primary, bundle, wireId2, null, null, Constants.XMP_RESERVED_SIZE));
    }

    public /* synthetic */ ConfigTemplateScope(ConfigNodeIds configNodeIds, ActivationRules activationRules, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ConfigNodeIds() : configNodeIds, (i11 & 2) != 0 ? null : activationRules);
    }

    public static /* synthetic */ void chipCollection$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, ValueSource valueSource, Integer num, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        boolean z12 = z9;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.chipCollection(str, uiText, valueSource, num2, z12, z11);
    }

    public static /* synthetic */ void booleanSelect$default(ConfigTemplateScope configTemplateScope, String str, UiText uiText, UiText uiText2, boolean z9, BooleanPresentation booleanPresentation, boolean z11, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            booleanPresentation = BooleanPresentation.RADIO;
        }
        BooleanPresentation booleanPresentation2 = booleanPresentation;
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        configTemplateScope.booleanSelect(str, uiText, uiText2, z9, booleanPresentation2, z11);
    }

    public final void locationPicker(String key, String label, String radiusKey, boolean radiusRequired, boolean required, boolean primary, boolean radiusPrimary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(radiusKey, "radiusKey");
        locationPicker(key, new UiText.Literal(label, null, 2, null), radiusKey, radiusRequired, required, primary, radiusPrimary);
    }

    public final void capsuleSelect(String key, String str, boolean primary, Function1 block) {
        String key2 = key;
        AbstractC6405j.m14278f(key2, "key");
        AbstractC6405j.m14278f(str, "default");
        AbstractC6405j.m14278f(block, "block");
        CapsuleSelectScope capsuleSelectScope = new CapsuleSelectScope();
        block.invoke(capsuleSelectScope);
        if (!capsuleSelectScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            ArrayList<Bundle> options$routine_plugin_sdk_4_0_27_release = capsuleSelectScope.getOptions$routine_plugin_sdk_4_0_27_release();
            if (options$routine_plugin_sdk_4_0_27_release == null || !options$routine_plugin_sdk_4_0_27_release.isEmpty()) {
                int size = options$routine_plugin_sdk_4_0_27_release.size();
                int i11 = 0;
                while (i11 < size) {
                    Bundle bundle = options$routine_plugin_sdk_4_0_27_release.get(i11);
                    i11++;
                    if (AbstractC6405j.m14274b(bundle.getString("value"), str)) {
                        ArrayList arrayList = this.f18186c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("options", capsuleSelectScope.getOptions$routine_plugin_sdk_4_0_27_release());
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("kind", "enum");
                        bundle3.putString("string_value", str);
                        arrayList.add(m8668a(this, "capsule-select", key2, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle2, null, bundle3, null, 1664));
                        return;
                    }
                    key2 = key;
                }
            }
            throw new IllegalArgumentException("default must match a capsuleSelect option");
        }
        throw new IllegalArgumentException("capsuleSelect requires at least one option");
    }

    public final void horizontalRadioGroup(String key, String str, boolean primary, Function1 block) {
        String key2 = key;
        AbstractC6405j.m14278f(key2, "key");
        AbstractC6405j.m14278f(str, "default");
        AbstractC6405j.m14278f(block, "block");
        HorizontalRadioGroupScope horizontalRadioGroupScope = new HorizontalRadioGroupScope();
        block.invoke(horizontalRadioGroupScope);
        if (!horizontalRadioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            ArrayList<Bundle> options$routine_plugin_sdk_4_0_27_release = horizontalRadioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release();
            if (options$routine_plugin_sdk_4_0_27_release == null || !options$routine_plugin_sdk_4_0_27_release.isEmpty()) {
                int size = options$routine_plugin_sdk_4_0_27_release.size();
                int i11 = 0;
                while (i11 < size) {
                    Bundle bundle = options$routine_plugin_sdk_4_0_27_release.get(i11);
                    i11++;
                    if (AbstractC6405j.m14274b(bundle.getString("value"), str)) {
                        ArrayList arrayList = this.f18186c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("options", horizontalRadioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("kind", "enum");
                        bundle3.putString("string_value", str);
                        arrayList.add(m8668a(this, "horizontal-radio-group", key2, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle2, null, bundle3, null, 1664));
                        return;
                    }
                    key2 = key;
                }
            }
            throw new IllegalArgumentException("default must match a horizontalRadioGroup option");
        }
        throw new IllegalArgumentException("horizontalRadioGroup requires at least one option");
    }

    public final void locationPicker(String key, UiText label, String radiusKey, boolean radiusRequired, boolean required, boolean primary, boolean radiusPrimary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(radiusKey, "radiusKey");
        if (!AbstractC12165o.m21648C(radiusKey)) {
            if (!radiusKey.equals(key)) {
                ArrayList arrayList = this.f18186c;
                Bundle bundle = new Bundle();
                bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(label));
                Bundle bundleM8677a = m8677a("location-picker", bundle, new ArrayList());
                bundleM8677a.putParcelableArrayList("bindings", AbstractC7333p.m15771a(m8669a("location", key, "location", "sdk_parameter", required, primary, (Bundle) null), m8669a("radius", radiusKey, TextConst.KEY_PARAM_NUMBER, "float", radiusRequired, radiusPrimary, (Bundle) null)));
                arrayList.add(bundleM8677a);
                return;
            }
            throw new IllegalArgumentException("locationPicker keys must be distinct");
        }
        throw new IllegalArgumentException("locationPicker radiusKey must not be blank");
    }

    public final void checkboxGroup(String key, Set<String> set, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(set, "default");
        AbstractC6405j.m14278f(block, "block");
        if (!set.isEmpty()) {
            ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, this.f18185b);
            CheckboxGroupScope checkboxGroupScope = new CheckboxGroupScope(key, configTemplateScope);
            block.invoke(checkboxGroupScope);
            if (!checkboxGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
                ArrayList<Bundle> options$routine_plugin_sdk_4_0_27_release = checkboxGroupScope.getOptions$routine_plugin_sdk_4_0_27_release();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(options$routine_plugin_sdk_4_0_27_release, 10));
                int size = options$routine_plugin_sdk_4_0_27_release.size();
                int i11 = 0;
                int i12 = 0;
                while (i12 < size) {
                    Bundle bundle = options$routine_plugin_sdk_4_0_27_release.get(i12);
                    i12++;
                    String string = bundle.getString("value");
                    if (string != null) {
                        arrayList.add(string);
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                if (!set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (!arrayList.contains((String) it.next())) {
                            throw new IllegalArgumentException("default must match checkboxGroup options");
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                while (i11 < size2) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    if (set.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                List<String> listM15712B = AbstractC7332o.m15712B(arrayList2);
                ArrayList arrayList3 = this.f18186c;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArrayList("options", checkboxGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
                Bundle bundle3 = new Bundle();
                bundle3.putString("kind", "list");
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM15712B, 10));
                for (String str : listM15712B) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("kind", "enum");
                    bundle4.putString("string_value", str);
                    arrayList4.add(bundle4);
                }
                bundle3.putParcelableArrayList(StateHandler.VALUES, new ArrayList<>(arrayList4));
                arrayList3.add(m8668a(this, "checkbox-group", key, "enum", "string_array", true, primary, bundle2, "list", bundle3, configTemplateScope.childNodes$routine_plugin_sdk_4_0_27_release(), 512));
                return;
            }
            throw new IllegalArgumentException("checkboxGroup requires at least one option");
        }
        throw new IllegalArgumentException("checkboxGroup default must not be empty");
    }

    public final void chipCollection(String key, String addLabel, ValueSource source, Integer maxCount, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(addLabel, "addLabel");
        AbstractC6405j.m14278f(source, "source");
        chipCollection(key, new UiText.Literal(addLabel, null, 2, null), source, maxCount, required, primary);
    }

    public final void radioGroup(String key, String str, boolean primary, Function1 block) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(str, "default");
        AbstractC6405j.m14278f(block, "block");
        ConfigTemplateScope configTemplateScope = new ConfigTemplateScope(this.f18184a, this.f18185b);
        RadioGroupScope radioGroupScope = new RadioGroupScope(key, configTemplateScope);
        block.invoke(radioGroupScope);
        if (!radioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release().isEmpty()) {
            ArrayList<Bundle> options$routine_plugin_sdk_4_0_27_release = radioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release();
            if (options$routine_plugin_sdk_4_0_27_release == null || !options$routine_plugin_sdk_4_0_27_release.isEmpty()) {
                int size = options$routine_plugin_sdk_4_0_27_release.size();
                int i11 = 0;
                while (i11 < size) {
                    Bundle bundle = options$routine_plugin_sdk_4_0_27_release.get(i11);
                    i11++;
                    if (AbstractC6405j.m14274b(bundle.getString("value"), str)) {
                        ArrayList arrayList = this.f18186c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("options", radioGroupScope.getOptions$routine_plugin_sdk_4_0_27_release());
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("kind", "enum");
                        bundle3.putString("string_value", str);
                        arrayList.add(m8668a(this, "radio-group", key, "enum", TextConst.KEY_PARAM_STRING, true, primary, bundle2, null, bundle3, configTemplateScope.childNodes$routine_plugin_sdk_4_0_27_release(), 640));
                        return;
                    }
                }
            }
            throw new IllegalArgumentException("default must match a radioGroup option");
        }
        throw new IllegalArgumentException("radioGroup requires at least one option");
    }

    /* JADX INFO: renamed from: a */
    public static void m8674a(TemporalDefault.Time time, TimeOfDayPrecision timeOfDayPrecision, String str) {
        if (time != null && timeOfDayPrecision != TimeOfDayPrecision.SECOND && time.getSecond() != 0) {
            throw new IllegalArgumentException(str.concat(" must not specify nonzero seconds with MINUTE precision").toString());
        }
    }

    public final void booleanSelect(String key, UiText onLabel, UiText offLabel, boolean z9, BooleanPresentation presentation, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(onLabel, "onLabel");
        AbstractC6405j.m14278f(offLabel, "offLabel");
        AbstractC6405j.m14278f(presentation, "presentation");
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle("on_label", UiTextKt.toWireBundle(onLabel));
        bundle.putBundle("off_label", UiTextKt.toWireBundle(offLabel));
        bundle.putString("presentation", presentation.getWireId());
        Bundle bundle2 = new Bundle();
        bundle2.putString("kind", "boolean");
        bundle2.putBoolean("boolean_value", z9);
        arrayList.add(m8668a(this, "boolean-select", key, "boolean", "boolean", true, primary, bundle, null, bundle2, null, 1664));
    }

    public final void chipCollection(String key, UiText addLabel, ValueSource source, Integer maxCount, boolean required, boolean primary) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(addLabel, "addLabel");
        AbstractC6405j.m14278f(source, "source");
        if (maxCount != null && maxCount.intValue() <= 0) {
            throw new IllegalArgumentException("chipCollection maxCount must be positive");
        }
        ArrayList arrayList = this.f18186c;
        Bundle bundle = new Bundle();
        bundle.putBundle("add_label", UiTextKt.toWireBundle(addLabel));
        bundle.putString(TextConst.KEY_PARAM_SOURCE, source.getWireId());
        if (maxCount != null) {
            bundle.putInt("max_count", maxCount.intValue());
        }
        arrayList.add(m8668a(this, "chip-collection", key, TextConst.KEY_PARAM_STRING, "string_array", required, primary, bundle, "list", null, null, 1792));
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m8678a(String str, UiText uiText, TimeOfDayPrecision timeOfDayPrecision, TemporalDefault.Time time, boolean z9, boolean z11) {
        m8674a(time, timeOfDayPrecision, DateTimeParameter.FIELD_TIME_OF_DAY);
        Bundle bundle = new Bundle();
        bundle.putString("precision", timeOfDayPrecision.getWireId());
        if (uiText != null) {
            bundle.putBundle(AlarmParameter.FIELD_LABEL, UiTextKt.toWireBundle(uiText));
        }
        return m8668a(this, "time-of-day", str, "time_of_day", "sdk_parameter", z9, z11, bundle, null, time != null ? time.toWireBundle$routine_plugin_sdk_4_0_27_release() : null, null, 1664);
    }

    /* JADX INFO: renamed from: a */
    public static void m8673a(NumericSemantic numericSemantic, DurationUnit durationUnit, NumericFormat numericFormat) {
        if ((numericSemantic == NumericSemantic.DURATION) == (durationUnit != null)) {
            int fractionDigits = numericFormat.getFractionDigits();
            if (fractionDigits < 0 || fractionDigits >= 7) {
                throw new IllegalArgumentException("fractionDigits must be between 0 and 6");
            }
            return;
        }
        throw new IllegalArgumentException("durationUnit is required only for DURATION semantic");
    }

    /* JADX INFO: renamed from: a */
    public static void m8672a(Bundle bundle, DurationUnit durationUnit, NumericFormat numericFormat, UiText uiText, NumericAdornment numericAdornment) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("fraction_digits", numericFormat.getFractionDigits());
        bundle2.putString("grouping", numericFormat.getGrouping().getWireId());
        bundle.putBundle("numeric_format", bundle2);
        if (durationUnit != null) {
            bundle.putString("duration_unit", durationUnit.getWireId());
        }
        if (uiText != null) {
            bundle.putBundle("suffix", UiTextKt.toWireBundle(uiText));
        }
        if (numericAdornment != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("icon", numericAdornment.getIcon().getWireId());
            bundle3.putBundle("accessibility_label", UiTextKt.toWireBundle(numericAdornment.getAccessibilityLabel()));
            bundle.putBundle("adornment", bundle3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8675a(C5479h c5479h, String str) {
        if (!c5479h.isEmpty()) {
            m8671a(c5479h.f25222a, str.concat(" minimum"));
            m8671a(c5479h.f25223b, str.concat(" maximum"));
            return;
        }
        throw new IllegalArgumentException(str.concat(" must not be empty").toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m8671a(int i11, String str) {
        if (-16777216 > i11 || i11 >= 16777217) {
            throw new IllegalArgumentException(AbstractC10177l0.m19441g(str, " must be exactly representable as Float").toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8669a(String str, String str2, String str3, String str4, boolean z9, boolean z11, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("binding_role", str);
        bundle2.putString("parameter_key", str2);
        bundle2.putString("semantic_type", str3);
        bundle2.putString("storage_type", str4);
        bundle2.putString("cardinality", "single");
        bundle2.putBoolean("required", z9);
        bundle2.putBoolean("primary", z11);
        if (bundle != null) {
            bundle2.putBundle("default", bundle);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8668a(ConfigTemplateScope configTemplateScope, String str, String str2, String str3, String str4, boolean z9, boolean z11, Bundle bundle, String str5, Bundle bundle2, ArrayList arrayList, int i11) {
        if ((i11 & 128) != 0) {
            str5 = "single";
        }
        if ((i11 & 256) != 0) {
            bundle2 = null;
        }
        String str6 = (i11 & 512) != 0 ? "auto" : "only";
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            arrayList = new ArrayList();
        }
        if (!AbstractC12165o.m21648C(str2)) {
            Bundle bundleM8677a = configTemplateScope.m8677a(str, bundle, arrayList);
            Bundle bundle3 = new Bundle();
            bundle3.putString("parameter_key", str2);
            bundle3.putString("semantic_type", str3);
            bundle3.putString("storage_type", str4);
            bundle3.putString("cardinality", str5);
            bundle3.putBoolean("required", z9);
            bundle3.putBoolean("primary", z11);
            bundle3.putString("injection_policy", str6);
            if (bundle2 != null) {
                bundle3.putBundle("default", bundle2);
            }
            bundleM8677a.putBundle("binding", bundle3);
            return bundleM8677a;
        }
        throw new IllegalArgumentException("parameter key must not be blank");
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m8677a(String str, Bundle bundle, ArrayList arrayList) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("node_id", this.f18184a.next());
        bundle2.putString("component_id", str);
        bundle2.putBundle("props", bundle);
        bundle2.putParcelableArrayList("children", arrayList);
        ActivationRules activationRules = this.f18185b;
        if (activationRules != null) {
            bundle2.putBundle("activation", ActivationDslKt.toWireBundle(activationRules));
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8676a(LinkedHashSet linkedHashSet, ArrayList arrayList) {
        String string;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            Bundle bundle = (Bundle) obj;
            Bundle bundle2 = bundle.getBundle("binding");
            if (bundle2 != null && (string = bundle2.getString("parameter_key")) != null) {
                linkedHashSet.add(string);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("children");
            if (parcelableArrayList != null) {
                m8676a(linkedHashSet, parcelableArrayList);
            }
        }
    }
}
