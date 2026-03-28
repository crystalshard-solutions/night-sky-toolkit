package com.crystalshard.tables;

import android.content.Context;
import com.crystalshard.nightskytoolkit.R;

public class NGCIC {
    public static String getObjectType(Context context, String type) {
        if (type.equals("*")) {
            return context.getResources().getString(R.string.single_star);
        }
        if (type.equals("*2")) {
            return context.getResources().getString(R.string.double_star);
        }
        if (type.equals("*3")) {
            return context.getResources().getString(R.string.triple_star);
        }
        if (type.equals("*4")) {
            return context.getResources().getString(R.string.quadruple_star);
        }
        if (type.equals("*Cloud")) {
            return context.getResources().getString(R.string.star_cloud);
        }
        if (type.equals("*Grp")) {
            return context.getResources().getString(R.string.star_group);
        }
        if (type.startsWith("C")) {
            if (type.contains("M")) {
                return context.getResources().getString(R.string.mixed_compact_galaxy);
            }
            if (type.contains("P")) {
                return context.getResources().getString(R.string.peculiar_compact_galaxy);
            }
            return context.getResources().getString(R.string.compact_galaxy);
        }
        if (type.startsWith("DN")) {
            return context.getResources().getString(R.string.dark_nebula);
        }
        if (type.startsWith("D") || type.startsWith("cD")) {
            if (type.contains("R")) {
                return context.getResources().getString(R.string.ringed_dwarf_galaxy);
            }
            return context.getResources().getString(R.string.dwarf_galaxy);
        }
        if (type.startsWith("EN")) {
            return context.getResources().getString(R.string.emission_nebula);
        }
        if (type.startsWith("E")) {
            if (type.contains("P")) {
                return context.getResources().getString(R.string.peculiar_elliptical_galaxy);
            }
            return context.getResources().getString(R.string.elliptical_galaxy);
        }
        if (type.startsWith("GCL")) {
            return context.getResources().getString(R.string.globular_cluster);
        }
        if (type.startsWith("GxyP")) {
            return context.getResources().getString(R.string.peculiar_galaxy);
        }
        if (type.startsWith("I")) {
            if (type.startsWith("Irr") || type.equals("Im")) {
                return context.getResources().getString(R.string.irregular_galaxy);
            }
            if (type.equals("I/P") || type.equals("Im/P")) {
                return context.getResources().getString(R.string.peculiar_irregular_galaxy);
            }
            if (type.equals("IB") || type.equals("IBm")) {
                return context.getResources().getString(R.string.irregular_barred_galaxy);
            }
            if (type.equals("IBm/P")) {
                return context.getResources().getString(R.string.peculiar_irregular_barred_galaxy);
            }
            if (type.equals("I") || type.equals("II") || type.equals("III") || type.equals("IV") || type.equals("IX")) {
                return context.getResources().getString(R.string.globular_cluster);
            }
            return context.getResources().getString(R.string.open_cluster);
        }
        if (type.startsWith("Nova")) {
            return context.getResources().getString(R.string.nova);
        }
        if (type.startsWith("OCL")) {
            return context.getResources().getString(R.string.open_cluster);
        }
        if (type.startsWith("PN")) {
            return context.getResources().getString(R.string.planetary_nebula);
        }
        if (type.startsWith("P")) {
            return context.getResources().getString(R.string.peculiar_galaxy);
        }
        if (type.startsWith("RN")) {
            return context.getResources().getString(R.string.reflection_nebula);
        }
        if (type.startsWith("R")) {
            return context.getResources().getString(R.string.ring_galaxy);
        }
        if (type.startsWith("SNR")) {
            return context.getResources().getString(R.string.supernova_remnant);
        }
        if (type.startsWith("SB")) {
            if (type.contains("P")) {
                return context.getResources().getString(R.string.peculiar_barred_spiral_galaxy);
            }
            return context.getResources().getString(R.string.barred_spiral_galaxy);
        }
        if (type.startsWith("S")) {
            if (type.contains("P")) {
                return context.getResources().getString(R.string.peculiar_irregular_galaxy);
            }
            return context.getResources().getString(R.string.spiral_galaxy);
        }
        if (type.startsWith("dE")) {
            return context.getResources().getString(R.string.dwarf_elliptical_galaxy);
        }
        if (type.startsWith("dI")) {
            return context.getResources().getString(R.string.dwarf_irregular_galaxy);
        }
        if (type.startsWith("V")) {
            return context.getResources().getString(R.string.globular_cluster);
        }
        if (type.startsWith("X")) {
            return context.getResources().getString(R.string.globular_cluster);
        }
        return context.getResources().getString(R.string.unknown_type);
    }
}
