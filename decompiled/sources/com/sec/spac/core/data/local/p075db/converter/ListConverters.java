package com.sec.spac.core.data.local.p075db.converter;

import com.sec.spac.shaded.google.protobuf.C3499s0;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\fJ\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/converter/ListConverters;", "", "Lzc/k;", "gson", "<init>", "(Lzc/k;)V", "", "", "value", "listToJson", "(Ljava/util/List;)Ljava/lang/String;", "jsonToList", "(Ljava/lang/String;)Ljava/util/List;", "", "intListToJson", "jsonToIntList", "", "longListToJson", "jsonToLongList", "Lcom/sec/spac/shaded/google/protobuf/y1;", "timestamp", "", "timestampToByteArray", "(Lcom/sec/spac/shaded/google/protobuf/y1;)[B", "byteArray", "byteArrayToTimestamp", "([B)Lcom/sec/spac/shaded/google/protobuf/y1;", "Lzc/k;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ListConverters {
    private final C13107k gson;

    public ListConverters(C13107k gson) {
        AbstractC6405j.m14278f(gson, "gson");
        this.gson = gson;
    }

    public final C3520y1 byteArrayToTimestamp(byte[] byteArray) {
        if (byteArray == null) {
            return null;
        }
        try {
            return C3520y1.m10762y(byteArray);
        } catch (C3499s0 unused) {
            return null;
        }
    }

    public final String intListToJson(List<Integer> value) {
        AbstractC6405j.m14278f(value, "value");
        return this.gson.m22577j(value);
    }

    public final List<Integer> jsonToIntList(String value) {
        AbstractC6405j.m14278f(value, "value");
        Object objM22571d = this.gson.m22571d(value, Integer[].class);
        AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
        return AbstractC7329l.m15681O((Object[]) objM22571d);
    }

    public final List<String> jsonToList(String value) {
        AbstractC6405j.m14278f(value, "value");
        if (value.length() == 0) {
            return C7339v.f30921a;
        }
        Object objM22571d = this.gson.m22571d(value, String[].class);
        AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
        return AbstractC7329l.m15681O((Object[]) objM22571d);
    }

    public final List<Long> jsonToLongList(String value) {
        AbstractC6405j.m14278f(value, "value");
        Object objM22571d = this.gson.m22571d(value, Long[].class);
        AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
        return AbstractC7329l.m15681O((Object[]) objM22571d);
    }

    public final String listToJson(List<String> value) {
        AbstractC6405j.m14278f(value, "value");
        return this.gson.m22577j(value);
    }

    public final String longListToJson(List<Long> value) {
        AbstractC6405j.m14278f(value, "value");
        return this.gson.m22577j(value);
    }

    public final byte[] timestampToByteArray(C3520y1 timestamp) {
        if (timestamp != null) {
            return timestamp.m10433c();
        }
        return null;
    }
}
