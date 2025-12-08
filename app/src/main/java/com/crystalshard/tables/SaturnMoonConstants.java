package com.crystalshard.tables;

import android.graphics.Color;
import com.crystalshard.nightskytoolkit.R;

/* loaded from: classes.dex */
public class SaturnMoonConstants {
    public SaturnMoonData[] moons = new SaturnMoonData[5];

    public SaturnMoonConstants() {
        this.moons[0] = new SaturnMoonData();
        this.moons[0].name = R.string.enceladus;
        this.moons[0].color = Color.argb(255, 0, 100, 220);
        this.moons[0].nightcolor = Color.argb(255, 50, 0, 0);
        this.moons[1] = new SaturnMoonData();
        this.moons[1].name = R.string.tethys;
        this.moons[1].color = Color.argb(255, 180, 255, 180);
        this.moons[1].nightcolor = Color.argb(255, 90, 0, 0);
        this.moons[2] = new SaturnMoonData();
        this.moons[2].name = R.string.dione;
        this.moons[2].color = Color.argb(255, 255, 255, 0);
        this.moons[2].nightcolor = Color.argb(255, 130, 0, 0);
        this.moons[3] = new SaturnMoonData();
        this.moons[3].name = R.string.rhea;
        this.moons[3].color = Color.argb(255, 255, 127, 127);
        this.moons[3].nightcolor = Color.argb(255, 200, 0, 0);
        this.moons[4] = new SaturnMoonData();
        this.moons[4].name = R.string.titan;
        this.moons[4].color = Color.argb(255, 255, 0, 0);
        this.moons[4].nightcolor = Color.argb(255, 255, 0, 0);
    }
}
