package com.google.common.base;

import com.google.android.gms.common.api.Api;
import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@GwtCompatible(emulated = true)
public final class Splitter {
    /* access modifiers changed from: private */
    public final int limit;
    /* access modifiers changed from: private */
    public final boolean omitEmptyStrings;
    private final Strategy strategy;
    /* access modifiers changed from: private */
    public final CharMatcher trimmer;

    @Beta
    public static final class MapSplitter {
        private static final String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
        private final Splitter entrySplitter;
        private final Splitter outerSplitter;

        private MapSplitter(Splitter splitter, Splitter splitter2) {
            this.outerSplitter = splitter;
            this.entrySplitter = (Splitter) Preconditions.checkNotNull(splitter2);
        }

        public Map<String, String> split(CharSequence charSequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String next : this.outerSplitter.split(charSequence)) {
                Iterator access$000 = this.entrySplitter.splittingIterator(next);
                Preconditions.checkArgument(access$000.hasNext(), INVALID_ENTRY_MESSAGE, (Object) next);
                String str = (String) access$000.next();
                Preconditions.checkArgument(!linkedHashMap.containsKey(str), "Duplicate key [%s] found.", (Object) str);
                Preconditions.checkArgument(access$000.hasNext(), INVALID_ENTRY_MESSAGE, (Object) next);
                linkedHashMap.put(str, (String) access$000.next());
                Preconditions.checkArgument(!access$000.hasNext(), INVALID_ENTRY_MESSAGE, (Object) next);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }
    }

    public static abstract class SplittingIterator extends AbstractIterator<String> {
        int limit;
        int offset = 0;
        final boolean omitEmptyStrings;
        final CharSequence toSplit;
        final CharMatcher trimmer;

        public SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.toSplit = charSequence;
        }

        public abstract int separatorEnd(int i2);

        public abstract int separatorStart(int i2);

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
            if (r0 >= r1) goto L_0x0042;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
            if (r6.trimmer.matches(r6.toSplit.charAt(r0)) == false) goto L_0x0042;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x003f, code lost:
            r0 = r0 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
            if (r1 <= r0) goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
            if (r6.trimmer.matches(r6.toSplit.charAt(r1 - 1)) == false) goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
            r1 = r1 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
            if (r6.omitEmptyStrings == false) goto L_0x005e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String computeNext() {
            /*
                r6 = this;
            L_0x0000:
                int r0 = r6.offset
            L_0x0002:
                int r1 = r6.offset
                r2 = -1
                if (r1 == r2) goto L_0x008e
                int r1 = r6.separatorStart(r1)
                if (r1 != r2) goto L_0x0016
                java.lang.CharSequence r1 = r6.toSplit
                int r1 = r1.length()
                r6.offset = r2
                goto L_0x001c
            L_0x0016:
                int r3 = r6.separatorEnd(r1)
                r6.offset = r3
            L_0x001c:
                int r3 = r6.offset
                if (r3 != r0) goto L_0x002f
                int r3 = r3 + 1
                r6.offset = r3
                java.lang.CharSequence r1 = r6.toSplit
                int r1 = r1.length()
                if (r3 <= r1) goto L_0x0002
                r6.offset = r2
                goto L_0x0002
            L_0x002f:
                if (r0 >= r1) goto L_0x0042
                com.google.common.base.CharMatcher r3 = r6.trimmer
                java.lang.CharSequence r4 = r6.toSplit
                char r4 = r4.charAt(r0)
                boolean r3 = r3.matches(r4)
                if (r3 == 0) goto L_0x0042
                int r0 = r0 + 1
                goto L_0x002f
            L_0x0042:
                if (r1 <= r0) goto L_0x0057
                com.google.common.base.CharMatcher r3 = r6.trimmer
                java.lang.CharSequence r4 = r6.toSplit
                int r5 = r1 + -1
                char r4 = r4.charAt(r5)
                boolean r3 = r3.matches(r4)
                if (r3 == 0) goto L_0x0057
                int r1 = r1 + -1
                goto L_0x0042
            L_0x0057:
                boolean r3 = r6.omitEmptyStrings
                if (r3 == 0) goto L_0x005e
                if (r0 != r1) goto L_0x005e
                goto L_0x0000
            L_0x005e:
                int r3 = r6.limit
                r4 = 1
                if (r3 != r4) goto L_0x0080
                java.lang.CharSequence r1 = r6.toSplit
                int r1 = r1.length()
                r6.offset = r2
            L_0x006b:
                if (r1 <= r0) goto L_0x0083
                com.google.common.base.CharMatcher r2 = r6.trimmer
                java.lang.CharSequence r3 = r6.toSplit
                int r4 = r1 + -1
                char r3 = r3.charAt(r4)
                boolean r2 = r2.matches(r3)
                if (r2 == 0) goto L_0x0083
                int r1 = r1 + -1
                goto L_0x006b
            L_0x0080:
                int r3 = r3 - r4
                r6.limit = r3
            L_0x0083:
                java.lang.CharSequence r2 = r6.toSplit
                java.lang.CharSequence r0 = r2.subSequence(r0, r1)
                java.lang.String r0 = r0.toString()
                return r0
            L_0x008e:
                java.lang.Object r0 = r6.endOfData()
                java.lang.String r0 = (java.lang.String) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.Splitter.SplittingIterator.computeNext():java.lang.String");
        }
    }

    public interface Strategy {
        Iterator<String> iterator(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(Strategy strategy2) {
        this(strategy2, false, CharMatcher.none(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public static Splitter fixedLength(final int i2) {
        Preconditions.checkArgument(i2 > 0, "The length may not be less than 1");
        return new Splitter(new Strategy() {
            public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) {
                    public int separatorEnd(int i2) {
                        return i2;
                    }

                    public int separatorStart(int i2) {
                        int i3 = i2 + i2;
                        if (i3 < this.toSplit.length()) {
                            return i3;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    public static Splitter on(char c3) {
        return on(CharMatcher.is(c3));
    }

    @GwtIncompatible
    public static Splitter onPattern(String str) {
        return on(Platform.compilePattern(str));
    }

    /* access modifiers changed from: private */
    public Iterator<String> splittingIterator(CharSequence charSequence) {
        return this.strategy.iterator(this, charSequence);
    }

    public Splitter limit(int i2) {
        Preconditions.checkArgument(i2 > 0, "must be greater than zero: %s", i2);
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, i2);
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public Iterable<String> split(final CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        return new Iterable<String>() {
            public Iterator<String> iterator() {
                return Splitter.this.splittingIterator(charSequence);
            }

            public String toString() {
                Joiner on = Joiner.on(", ");
                StringBuilder sb = new StringBuilder();
                sb.append('[');
                StringBuilder appendTo = on.appendTo(sb, (Iterable<?>) this);
                appendTo.append(']');
                return appendTo.toString();
            }
        };
    }

    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator<String> splittingIterator = splittingIterator(charSequence);
        ArrayList arrayList = new ArrayList();
        while (splittingIterator.hasNext()) {
            arrayList.add(splittingIterator.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.whitespace());
    }

    @Beta
    public MapSplitter withKeyValueSeparator(char c3) {
        return withKeyValueSeparator(on(c3));
    }

    private Splitter(Strategy strategy2, boolean z2, CharMatcher charMatcher, int i2) {
        this.strategy = strategy2;
        this.omitEmptyStrings = z2;
        this.trimmer = charMatcher;
        this.limit = i2;
    }

    public static Splitter on(final CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new Strategy() {
            public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) {
                    public int separatorEnd(int i2) {
                        return i2 + 1;
                    }

                    public int separatorStart(int i2) {
                        return charMatcher.indexIn(this.toSplit, i2);
                    }
                };
            }
        });
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }

    @Beta
    public MapSplitter withKeyValueSeparator(Splitter splitter) {
        return new MapSplitter(splitter);
    }

    private static Splitter on(final CommonPattern commonPattern) {
        Preconditions.checkArgument(!commonPattern.matcher("").matches(), "The pattern may not match the empty string: %s", (Object) commonPattern);
        return new Splitter(new Strategy() {
            public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
                final CommonMatcher matcher = commonPattern.matcher(charSequence);
                return new SplittingIterator(splitter, charSequence) {
                    public int separatorEnd(int i2) {
                        return matcher.end();
                    }

                    public int separatorStart(int i2) {
                        if (matcher.find(i2)) {
                            return matcher.start();
                        }
                        return -1;
                    }
                };
            }
        });
    }

    @Beta
    public MapSplitter withKeyValueSeparator(String str) {
        return withKeyValueSeparator(on(str));
    }

    public static Splitter on(final String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? on(str.charAt(0)) : new Splitter(new Strategy() {
            public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) {
                    public int separatorEnd(int i2) {
                        return str.length() + i2;
                    }

                    public int separatorStart(int i2) {
                        int length = str.length();
                        int length2 = this.toSplit.length() - length;
                        while (i2 <= length2) {
                            int i3 = 0;
                            while (i3 < length) {
                                if (this.toSplit.charAt(i3 + i2) != str.charAt(i3)) {
                                    i2++;
                                } else {
                                    i3++;
                                }
                            }
                            return i2;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    @GwtIncompatible
    public static Splitter on(Pattern pattern) {
        return on((CommonPattern) new JdkPattern(pattern));
    }
}
