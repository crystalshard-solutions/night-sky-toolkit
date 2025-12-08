package com.crystalshard.tables;

import android.graphics.Color;
import com.crystalshard.nightskytoolkit.R;

/* loaded from: classes.dex */
public class JupiterMoonConstants {
    public JupiterMoonData[] moons = new JupiterMoonData[4];

    public JupiterMoonConstants() {
        this.moons[0] = new JupiterMoonData();
        this.moons[0].name = R.string.io;
        this.moons[0].color = Color.argb(255, 255, 170, 25);
        this.moons[0].nightcolor = Color.argb(255, 255, 0, 0);
        this.moons[1] = new JupiterMoonData();
        this.moons[1].name = R.string.europa;
        this.moons[1].color = Color.argb(255, 230, 230, 230);
        this.moons[1].nightcolor = Color.argb(255, 190, 0, 0);
        this.moons[2] = new JupiterMoonData();
        this.moons[2].name = R.string.ganymede;
        this.moons[2].color = Color.argb(255, 100, 100, 100);
        this.moons[2].nightcolor = Color.argb(255, 100, 0, 0);
        this.moons[3] = new JupiterMoonData();
        this.moons[3].name = R.string.callisto;
        this.moons[3].color = Color.argb(255, 70, 70, 125);
        this.moons[3].nightcolor = Color.argb(255, 60, 0, 0);
    }
}