package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ShoppingNormalizer;", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "<init>", "()V", "", "", "", "keyAliases", "Ljava/util/Map;", "getKeyAliases", "()Ljava/util/Map;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ShoppingNormalizer implements JsonNormalizer {
    private final Map<String, List<String>> keyAliases = AbstractC7313b0.m15640g(new Pair("name", AbstractC7333p.m15780j("name", "product_name", "title")), new Pair("price", AbstractC7333p.m15780j("price", "price_discounted", "discountedPrice", "discounted_price", "original_price", "originalPrice")), new Pair("seller", AbstractC7333p.m15780j("seller", "sellers", "brand", "store")));

    @Override // com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer
    public Map<String, List<String>> getKeyAliases() {
        return this.keyAliases;
    }
}
