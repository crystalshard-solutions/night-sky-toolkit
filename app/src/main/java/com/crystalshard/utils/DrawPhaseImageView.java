package com.crystalshard.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.crystalshard.tables.Drawing;

public class DrawPhaseImageView extends androidx.appcompat.widget.AppCompatImageView {
    public int centreX;
    public int centreY;
    public boolean darkLeft;
    public boolean drawPhase = false;
    public double phase;
    public int radius;

    public DrawPhaseImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.drawPhase) {
            Drawing.drawPhase(canvas, this.radius, this.centreX, this.centreY, this.phase, this.darkLeft);
        }
    }

}
