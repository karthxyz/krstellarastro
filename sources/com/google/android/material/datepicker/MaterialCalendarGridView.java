package com.google.android.material.datepicker;

import J.b;
import K.l;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.C0143b;
import androidx.core.view.C0144b0;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;
import java.util.Iterator;

final class MaterialCalendarGridView extends GridView {
    private final Calendar dayCompute;
    private final boolean nestedScrollable;

    public MaterialCalendarGridView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void gainFocus(int i2, Rect rect) {
        int firstPositionInMonth;
        if (i2 == 33) {
            firstPositionInMonth = getAdapter().lastPositionInMonth();
        } else if (i2 == 130) {
            firstPositionInMonth = getAdapter().firstPositionInMonth();
        } else {
            super.onFocusChanged(true, i2, rect);
            return;
        }
        setSelection(firstPositionInMonth);
    }

    private View getChildAtPosition(int i2) {
        return getChildAt(i2 - getFirstVisiblePosition());
    }

    private static int horizontalMidPoint(View view) {
        return (view.getWidth() / 2) + view.getLeft();
    }

    private static boolean skipMonth(Long l2, Long l3, Long l4, Long l5) {
        return l2 == null || l3 == null || l4 == null || l5 == null || l4.longValue() > l3.longValue() || l5.longValue() < l2.longValue();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    public final void onDraw(Canvas canvas) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        MonthAdapter adapter = getAdapter();
        DateSelector<?> dateSelector = adapter.dateSelector;
        CalendarStyle calendarStyle = adapter.calendarStyle;
        int max = Math.max(adapter.firstPositionInMonth(), getFirstVisiblePosition());
        int min = Math.min(adapter.lastPositionInMonth(), getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator<b> it = dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            b next = it.next();
            Object obj = next.f1646a;
            if (obj != null) {
                Object obj2 = next.f1647b;
                if (obj2 != null) {
                    Long l2 = (Long) obj;
                    long longValue = l2.longValue();
                    Long l3 = (Long) obj2;
                    long longValue2 = l3.longValue();
                    if (!skipMonth(item, item2, l2, l3)) {
                        boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
                        if (longValue < item.longValue()) {
                            if (adapter.isFirstInRow(max)) {
                                i9 = 0;
                            } else {
                                View childAtPosition = materialCalendarGridView.getChildAtPosition(max - 1);
                                i9 = !isLayoutRtl ? childAtPosition.getRight() : childAtPosition.getLeft();
                            }
                            i2 = i9;
                            i3 = max;
                        } else {
                            materialCalendarGridView.dayCompute.setTimeInMillis(longValue);
                            i3 = adapter.dayToPosition(materialCalendarGridView.dayCompute.get(5));
                            i2 = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(i3));
                        }
                        if (longValue2 > item2.longValue()) {
                            if (adapter.isLastInRow(min)) {
                                i8 = getWidth();
                            } else {
                                View childAtPosition2 = materialCalendarGridView.getChildAtPosition(min);
                                i8 = !isLayoutRtl ? childAtPosition2.getRight() : childAtPosition2.getLeft();
                            }
                            i4 = i8;
                            i5 = min;
                        } else {
                            materialCalendarGridView.dayCompute.setTimeInMillis(longValue2);
                            i5 = adapter.dayToPosition(materialCalendarGridView.dayCompute.get(5));
                            i4 = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(i5));
                        }
                        int itemId = (int) adapter.getItemId(i3);
                        int i10 = max;
                        int i11 = min;
                        int itemId2 = (int) adapter.getItemId(i5);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAtPosition3 = materialCalendarGridView.getChildAtPosition(numColumns);
                            int top = childAtPosition3.getTop() + calendarStyle.day.getTopInset();
                            MonthAdapter monthAdapter = adapter;
                            int bottom = childAtPosition3.getBottom() - calendarStyle.day.getBottomInset();
                            if (!isLayoutRtl) {
                                i7 = numColumns > i3 ? 0 : i2;
                                i6 = i5 > numColumns2 ? getWidth() : i4;
                            } else {
                                int i12 = i5 > numColumns2 ? 0 : i4;
                                i6 = numColumns > i3 ? getWidth() : i2;
                                i7 = i12;
                            }
                            canvas.drawRect((float) i7, (float) top, (float) i6, (float) bottom, calendarStyle.rangeFill);
                            itemId++;
                            materialCalendarGridView = this;
                            it = it;
                            adapter = monthAdapter;
                        }
                        materialCalendarGridView = this;
                        max = i10;
                        min = i11;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    public void onFocusChanged(boolean z2, int i2, Rect rect) {
        if (z2) {
            gainFocus(i2, rect);
        } else {
            super.onFocusChanged(false, i2, rect);
        }
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!super.onKeyDown(i2, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().firstPositionInMonth()) {
            return true;
        }
        if (19 != i2) {
            return false;
        }
        setSelection(getAdapter().firstPositionInMonth());
        return true;
    }

    public void onMeasure(int i2, int i3) {
        if (this.nestedScrollable) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i2, i3);
    }

    public void setSelection(int i2) {
        if (i2 < getAdapter().firstPositionInMonth()) {
            i2 = getAdapter().firstPositionInMonth();
        }
        super.setSelection(i2);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof MonthAdapter) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()}));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.dayCompute = UtcDates.getUtcCalendar();
        if (MaterialDatePicker.isFullscreen(getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.nestedScrollable = MaterialDatePicker.isNestedScrollable(getContext());
        C0144b0.o(this, new C0143b() {
            public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
                super.onInitializeAccessibilityNodeInfo(view, lVar);
                lVar.f1686a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) null);
            }
        });
    }

    public MonthAdapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }
}
