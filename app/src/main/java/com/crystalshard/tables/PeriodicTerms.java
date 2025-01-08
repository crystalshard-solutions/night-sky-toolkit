package com.crystalshard.tables;

public class PeriodicTerms {
    public static double getOppositionCorrection(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Mars) {
            return MarsOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Jupiter) {
            return JupiterOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Saturn) {
            return SaturnOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Uranus) {
            return UranusOppositionCorrection(T, M);
        }
        if (planet == PlanetEnum.Neptune) {
            return NeptuneOppositionCorrection(T, M);
        }
        return 0.0d;
    }

    public static double getConjunctionCorrection(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Mars) {
            return MarsConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Jupiter) {
            return JupiterConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Saturn) {
            return SaturnConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Uranus) {
            return UranusConjunctionCorrection(T, M);
        }
        if (planet == PlanetEnum.Neptune) {
            return NeptuneConjunctionCorrection(T, M);
        }
        return 0.0d;
    }

    public static double getEasternElongationCorrection(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryEasternElongationCorrection(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusEasternElongationCorrection(T, M);
        }
        return 0.0d;
    }

    public static double getEasternElongation(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryEasternElongation(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusEasternElongation(T, M);
        }
        return 0.0d;
    }

    public static double getWesternElongationCorrection(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryWesternElongationCorrection(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusWesternElongationCorrection(T, M);
        }
        return 0.0d;
    }

    public static double getWesternElongation(PlanetEnum planet, double T, double M) {
        if (planet == PlanetEnum.Mercury) {
            return MercuryWesternElongation(T, M);
        }
        if (planet == PlanetEnum.Venus) {
            return VenusWesternElongation(T, M);
        }
        return 0.0d;
    }

    public static double getTermL(PlanetEnum planet, int term, double T) {
        if (planet == PlanetEnum.Mercury) {
            switch (term) {
                case 0:
                    return MercuryL0(T);
                case 1:
                    return MercuryL1(T);
                case 2:
                    return MercuryL2(T);
                case 3:
                    return MercuryL3(T);
                case 4:
                    return MercuryL4(T);
                case 5:
                    return MercuryL5(T);
            }
        } else if (planet == PlanetEnum.Venus) {
            switch (term) {
                case 0:
                    return VenusL0(T);
                case 1:
                    return VenusL1(T);
                case 2:
                    return VenusL2(T);
                case 3:
                    return VenusL3(T);
                case 4:
                    return VenusL4(T);
                case 5:
                    return VenusL5(T);
            }
        } else if (planet == PlanetEnum.Earth) {
            switch (term) {
                case 0:
                    return EarthL0(T);
                case 1:
                    return EarthL1(T);
                case 2:
                    return EarthL2(T);
                case 3:
                    return EarthL3(T);
                case 4:
                    return EarthL4(T);
                case 5:
                    return EarthL5(T);
            }
        } else if (planet == PlanetEnum.Mars) {
            switch (term) {
                case 0:
                    return MarsL0(T);
                case 1:
                    return MarsL1(T);
                case 2:
                    return MarsL2(T);
                case 3:
                    return MarsL3(T);
                case 4:
                    return MarsL4(T);
                case 5:
                    return MarsL5(T);
            }
        } else if (planet == PlanetEnum.Jupiter) {
            switch (term) {
                case 0:
                    return JupiterL0(T);
                case 1:
                    return JupiterL1(T);
                case 2:
                    return JupiterL2(T);
                case 3:
                    return JupiterL3(T);
                case 4:
                    return JupiterL4(T);
                case 5:
                    return JupiterL5(T);
            }
        } else if (planet == PlanetEnum.Saturn) {
            switch (term) {
                case 0:
                    return SaturnL0(T);
                case 1:
                    return SaturnL1(T);
                case 2:
                    return SaturnL2(T);
                case 3:
                    return SaturnL3(T);
                case 4:
                    return SaturnL4(T);
                case 5:
                    return SaturnL5(T);
            }
        } else if (planet == PlanetEnum.Uranus) {
            switch (term) {
                case 0:
                    return UranusL0(T);
                case 1:
                    return UranusL1(T);
                case 2:
                    return UranusL2(T);
                case 3:
                    return UranusL3(T);
                case 4:
                    return UranusL4(T);
            }
        } else if (planet == PlanetEnum.Neptune) {
            switch (term) {
                case 0:
                    return NeptuneL0(T);
                case 1:
                    return NeptuneL1(T);
                case 2:
                    return NeptuneL2(T);
                case 3:
                    return NeptuneL3(T);
                case 4:
                    return NeptuneL4(T);
            }
        }
        return 0.0d;
    }

    public static double getTermB(PlanetEnum planet, int term, double T) {
        if (planet == PlanetEnum.Mercury) {
            switch (term) {
                case 0:
                    return MercuryB0(T);
                case 1:
                    return MercuryB1(T);
                case 2:
                    return MercuryB2(T);
                case 3:
                    return MercuryB3(T);
                case 4:
                    return MercuryB4(T);
            }
        } else if (planet == PlanetEnum.Venus) {
            switch (term) {
                case 0:
                    return VenusB0(T);
                case 1:
                    return VenusB1(T);
                case 2:
                    return VenusB2(T);
                case 3:
                    return VenusB3(T);
                case 4:
                    return VenusB4(T);
            }
        } else if (planet == PlanetEnum.Earth) {
            switch (term) {
                case 0:
                    return EarthB0(T);
                case 1:
                    return EarthB1(T);
            }
        } else if (planet == PlanetEnum.Mars) {
            switch (term) {
                case 0:
                    return MarsB0(T);
                case 1:
                    return MarsB1(T);
                case 2:
                    return MarsB2(T);
                case 3:
                    return MarsB3(T);
                case 4:
                    return MarsB4(T);
            }
        } else if (planet == PlanetEnum.Jupiter) {
            switch (term) {
                case 0:
                    return JupiterB0(T);
                case 1:
                    return JupiterB1(T);
                case 2:
                    return JupiterB2(T);
                case 3:
                    return JupiterB3(T);
                case 4:
                    return JupiterB4(T);
                case 5:
                    return JupiterB5(T);
            }
        } else if (planet == PlanetEnum.Saturn) {
            switch (term) {
                case 0:
                    return SaturnB0(T);
                case 1:
                    return SaturnB1(T);
                case 2:
                    return SaturnB2(T);
                case 3:
                    return SaturnB3(T);
                case 4:
                    return SaturnB4(T);
                case 5:
                    return SaturnB5(T);
            }
        } else if (planet == PlanetEnum.Uranus) {
            switch (term) {
                case 0:
                    return UranusB0(T);
                case 1:
                    return UranusB1(T);
                case 2:
                    return UranusB2(T);
                case 3:
                    return UranusB3(T);
                case 4:
                    return UranusB4(T);
            }
        } else if (planet == PlanetEnum.Neptune) {
            switch (term) {
                case 0:
                    return NeptuneB0(T);
                case 1:
                    return NeptuneB1(T);
                case 2:
                    return NeptuneB2(T);
                case 3:
                    return NeptuneB3(T);
                case 4:
                    return NeptuneB4(T);
            }
        }
        return 0.0d;
    }

    public static double getTermR(PlanetEnum planet, int term, double T) {
        if (planet == PlanetEnum.Mercury) {
            switch (term) {
                case 0:
                    return MercuryR0(T);
                case 1:
                    return MercuryR1(T);
                case 2:
                    return MercuryR2(T);
                case 3:
                    return MercuryR3(T);
            }
        } else if (planet == PlanetEnum.Venus) {
            switch (term) {
                case 0:
                    return VenusR0(T);
                case 1:
                    return VenusR1(T);
                case 2:
                    return VenusR2(T);
                case 3:
                    return VenusR3(T);
                case 4:
                    return VenusR4(T);
            }
        } else if (planet == PlanetEnum.Earth) {
            switch (term) {
                case 0:
                    return EarthR0(T);
                case 1:
                    return EarthR1(T);
                case 2:
                    return EarthR2(T);
                case 3:
                    return EarthR3(T);
                case 4:
                    return EarthR4(T);
            }
        } else if (planet == PlanetEnum.Mars) {
            switch (term) {
                case 0:
                    return MarsR0(T);
                case 1:
                    return MarsR1(T);
                case 2:
                    return MarsR2(T);
                case 3:
                    return MarsR3(T);
                case 4:
                    return MarsR4(T);
            }
        } else if (planet == PlanetEnum.Jupiter) {
            switch (term) {
                case 0:
                    return JupiterR0(T);
                case 1:
                    return JupiterR1(T);
                case 2:
                    return JupiterR2(T);
                case 3:
                    return JupiterR3(T);
                case 4:
                    return JupiterR4(T);
                case 5:
                    return JupiterR5(T);
            }
        } else if (planet == PlanetEnum.Saturn) {
            switch (term) {
                case 0:
                    return SaturnR0(T);
                case 1:
                    return SaturnR1(T);
                case 2:
                    return SaturnR2(T);
                case 3:
                    return SaturnR3(T);
                case 4:
                    return SaturnR4(T);
                case 5:
                    return SaturnR5(T);
            }
        } else if (planet == PlanetEnum.Uranus) {
            switch (term) {
                case 0:
                    return UranusR0(T);
                case 1:
                    return UranusR1(T);
                case 2:
                    return UranusR2(T);
                case 3:
                    return UranusR3(T);
                case 4:
                    return UranusR4(T);
            }
        } else if (planet == PlanetEnum.Neptune) {
            switch (term) {
                case 0:
                    return NeptuneR0(T);
                case 1:
                    return NeptuneR1(T);
                case 2:
                    return NeptuneR2(T);
                case 3:
                    return NeptuneR3(T);
            }
        }
        return 0.0d;
    }

    private static double MercuryL0(double T) {
        return 0.0d + (4.40250710144d * Math.cos((0.0d * T) + 0.0d)) + (0.40989414976d * Math.cos(1.48302034194d + (26087.9031415742d * T))) + (0.05046294199d * Math.cos(4.4778548954d + (52175.8062831484d * T))) + (0.00855346843d * Math.cos(1.16520322351d + (78263.7094247226d * T))) + (0.00165590362d * Math.cos(4.11969163181d + (104351.612566297d * T))) + (3.4561897E-4d * Math.cos(0.77930765817d + (130439.515707871d * T))) + (7.583476E-5d * Math.cos(3.7134840051d + (156527.418849445d * T))) + (3.55974E-5d * Math.cos(1.51202669419d + (1109.3785520934d * T))) + (1.726012E-5d * Math.cos(0.35832239908d + (182615.321991019d * T))) + (1.803463E-5d * Math.cos(4.1033317841d + (5661.3320491522d * T))) + (1.364682E-5d * Math.cos(4.59918318745d + (27197.2816936676d * T))) + (1.589923E-5d * Math.cos(2.99510417815d + (25028.521211385d * T))) + (1.017332E-5d * Math.cos(0.8803143904d + (31749.2351907264d * T))) + (7.14182E-6d * Math.cos(1.54144865265d + (24978.5245894808d * T))) + (6.43759E-6d * Math.cos(5.30266110787d + (21535.9496445154d * T))) + (4.042E-6d * Math.cos(3.28228847025d + (208703.225132594d * T))) + (3.52441E-6d * Math.cos(5.24156297101d + (20426.571092422d * T))) + (3.43313E-6d * Math.cos(5.76531885335d + (955.5997416086d * T))) + (3.39214E-6d * Math.cos(5.86327765d + (25558.2121764796d * T))) + (4.51137E-6d * Math.cos(6.04989275289d + (51116.4243529592d * T))) + (3.25335E-6d * Math.cos(1.3367433478d + (53285.1848352418d * T))) + (2.59587E-6d * Math.cos(0.98732428184d + (4551.9534970588d * T))) + (3.45212E-6d * Math.cos(2.79211901539d + (15874.6175953632d * T))) + (2.72947E-6d * Math.cos(2.49451163975d + (529.6909650946d * T))) + (2.3483E-6d * Math.cos(0.266721189d + (11322.6640983044d * T))) + (2.38793E-6d * Math.cos(0.11343953378d + (1059.3819301892d * T))) + (2.64336E-6d * Math.cos(3.91705094013d + (57837.1383323006d * T))) + (2.16645E-6d * Math.cos(0.65987207348d + (13521.7514415914d * T))) + (1.83359E-6d * Math.cos(2.62878670784d + (27043.5028831828d * T))) + (1.75965E-6d * Math.cos(4.53636829858d + (51066.427731055d * T))) + (1.81629E-6d * Math.cos(2.43413502466d + (25661.3049506982d * T))) + (2.08995E-6d * Math.cos(2.09178234008d + (47623.8527860896d * T))) + (1.72643E-6d * Math.cos(2.45200164173d + (24498.8302462904d * T))) + (1.42316E-6d * Math.cos(3.36003948842d + (37410.5672398786d * T))) + (1.37942E-6d * Math.cos(0.29098447849d + (10213.285546211d * T))) + (1.18233E-6d * Math.cos(2.78149786369d + (77204.3274945334d * T))) + (9.686E-7d * Math.cos(6.2039820274d + (234791.128274168d * T))) + (1.25219E-6d * Math.cos(3.72079804425d + (39609.6545831656d * T))) + (8.6819E-7d * Math.cos(2.64219349385d + (51646.1153180538d * T))) + (8.6723E-7d * Math.cos(1.9595304265d + (46514.4742339962d * T))) + (8.8329E-7d * Math.cos(5.41338795963d + (26617.5941066688d * T))) + (1.06422E-6d * Math.cos(4.20572116254d + (19804.8272915828d * T)));
    }

    private static double MercuryL1(double T) {
        return 0.0d + (26088.1470622275d * Math.cos((0.0d * T) + 0.0d)) + (0.01126007832d * Math.cos(6.21703970996d + (26087.9031415742d * T))) + (0.00303471395d * Math.cos(3.05565472363d + (52175.8062831484d * T))) + (8.0538452E-4d * Math.cos(6.10454743366d + (78263.7094247226d * T))) + (2.1245035E-4d * Math.cos(2.83531934452d + (104351.612566297d * T))) + (5.592094E-5d * Math.cos(5.82675673328d + (130439.515707871d * T))) + (1.472233E-5d * Math.cos(2.51845458395d + (156527.418849445d * T))) + (3.52244E-6d * Math.cos(3.05238094403d + (1109.3785520934d * T))) + (3.88318E-6d * Math.cos(5.48039225891d + (182615.321991019d * T))) + (9.354E-7d * Math.cos(6.11791163931d + (27197.2816936676d * T))) + (9.0579E-7d * Math.cos(4.5481669E-4d + (24978.5245894808d * T))) + (1.02743E-6d * Math.cos(2.14879173777d + (208703.225132594d * T))) + (5.1941E-7d * Math.cos(5.62107554052d + (5661.3320491522d * T))) + (4.437E-7d * Math.cos(4.57348500464d + (25028.521211385d * T))) + (2.807E-7d * Math.cos(3.04195430989d + (51066.427731055d * T))) + (2.2003E-7d * Math.cos(0.86475371243d + (955.5997416086d * T))) + (2.7295E-7d * Math.cos(5.09210138837d + (234791.128274168d * T)));
    }

    private static double MercuryL2(double T) {
        return 0.0d + (5.3049845E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.6903658E-4d * Math.cos(4.69072300649d + (26087.9031415742d * T))) + (7.396711E-5d * Math.cos(1.34735624669d + (52175.8062831484d * T))) + (3.018297E-5d * Math.cos(4.45643539705d + (78263.7094247226d * T))) + (1.107419E-5d * Math.cos(1.26226537554d + (104351.612566297d * T))) + (3.78173E-6d * Math.cos(4.319980559d + (130439.515707871d * T))) + (1.22998E-6d * Math.cos(1.06868541052d + (156527.418849445d * T))) + (3.8663E-7d * Math.cos(4.08011610182d + (182615.321991019d * T))) + (1.4898E-7d * Math.cos(4.6334308581d + (1109.3785520934d * T))) + (1.1861E-7d * Math.cos(0.79187646439d + (208703.225132594d * T)));
    }

    private static double MercuryL3(double T) {
        return 0.0d + (1.88077E-6d * Math.cos(0.03466830117d + (52175.8062831484d * T))) + (1.42152E-6d * Math.cos(3.125054526d + (26087.9031415742d * T))) + (9.6877E-7d * Math.cos(3.00378171915d + (78263.7094247226d * T))) + (4.3669E-7d * Math.cos(6.01867965826d + (104351.612566297d * T))) + (3.5395E-7d * Math.cos((0.0d * T) + 0.0d)) + (1.8045E-7d * Math.cos(2.77538373991d + (130439.515707871d * T))) + (6.971E-8d * Math.cos(5.81808665742d + (156527.418849445d * T))) + (2.556E-8d * Math.cos(2.57014364454d + (182615.321991019d * T)));
    }

    private static double MercuryL4(double T) {
        return 0.0d + (1.14078E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (3.247E-8d * Math.cos(2.02848007619d + (26087.9031415742d * T))) + (1.914E-8d * Math.cos(1.41731803758d + (78263.7094247226d * T))) + (1.727E-8d * Math.cos(4.50137643801d + (52175.8062831484d * T))) + (1.237E-8d * Math.cos(4.49970181057d + (104351.612566297d * T))) + (6.45E-9d * Math.cos(1.26591776986d + (130439.515707871d * T)));
    }

    private static double MercuryL5(double T) {
        return 0.0d + (8.77E-9d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double MercuryB0(double T) {
        return 0.0d + (0.11737528962d * Math.cos(1.98357498767d + (26087.9031415742d * T))) + (0.02388076996d * Math.cos(5.03738959685d + (52175.8062831484d * T))) + (0.01222839532d * Math.cos(3.14159265359d + (0.0d * T))) + (0.0054325181d * Math.cos(1.79644363963d + (78263.7094247226d * T))) + (0.0012977877d * Math.cos(4.83232503961d + (104351.612566297d * T))) + (3.1866927E-4d * Math.cos(1.58088495667d + (130439.515707871d * T))) + (7.963301E-5d * Math.cos(4.60972126348d + (156527.418849445d * T))) + (2.014189E-5d * Math.cos(1.35324164694d + (182615.321991019d * T))) + (5.13953E-6d * Math.cos(4.37835409309d + (208703.225132594d * T))) + (2.07674E-6d * Math.cos(4.91772564073d + (27197.2816936676d * T))) + (2.08584E-6d * Math.cos(2.02020294153d + (24978.5245894808d * T))) + (1.32013E-6d * Math.cos(1.11908492283d + (234791.128274168d * T))) + (1.00454E-6d * Math.cos(5.65684734206d + (20426.571092422d * T))) + (1.21395E-6d * Math.cos(1.81271752059d + (53285.1848352418d * T)));
    }

    private static double MercuryB1(double T) {
        return 0.0d + (0.00429151362d * Math.cos(3.50169780393d + (26087.9031415742d * T))) + (0.00146233668d * Math.cos(3.14159265359d + (0.0d * T))) + (2.2675295E-4d * Math.cos(0.0151536688d + (52175.8062831484d * T))) + (1.0894981E-4d * Math.cos(0.48540174006d + (78263.7094247226d * T))) + (6.353462E-5d * Math.cos(3.42943919982d + (104351.612566297d * T))) + (2.495743E-5d * Math.cos(0.16051210665d + (130439.515707871d * T))) + (8.59585E-6d * Math.cos(3.18452433647d + (156527.418849445d * T))) + (2.77503E-6d * Math.cos(6.21020774184d + (182615.321991019d * T))) + (8.6233E-7d * Math.cos(2.95244391822d + (208703.225132594d * T))) + (2.6133E-7d * Math.cos(5.97708962692d + (234791.128274168d * T))) + (2.7696E-7d * Math.cos(0.29068938889d + (27197.2816936676d * T)));
    }

    private static double MercuryB2(double T) {
        return 0.0d + (1.1830934E-4d * Math.cos(4.79065585784d + (26087.9031415742d * T))) + (1.913516E-5d * Math.cos((0.0d * T) + 0.0d)) + (1.044801E-5d * Math.cos(1.21216540536d + (52175.8062831484d * T))) + (2.66213E-6d * Math.cos(4.43418336532d + (78263.7094247226d * T))) + (1.7028E-6d * Math.cos(1.62255638714d + (104351.612566297d * T))) + (9.63E-7d * Math.cos(4.80023692017d + (130439.515707871d * T))) + (4.4692E-7d * Math.cos(1.60758267772d + (156527.418849445d * T))) + (1.8316E-7d * Math.cos(4.66904655377d + (182615.321991019d * T))) + (6.927E-8d * Math.cos(1.4340488893d + (208703.225132594d * T))) + (2.479E-8d * Math.cos(4.47495202955d + (234791.128274168d * T))) + (1.739E-8d * Math.cos(1.830800396d + (27197.2816936676d * T))) + (8.52E-9d * Math.cos(1.22749255198d + (260879.031415742d * T)));
    }

    private static double MercuryB3(double T) {
        return 0.0d + (2.35423E-6d * Math.cos(0.35387524604d + (26087.9031415742d * T))) + (1.60537E-6d * Math.cos((0.0d * T) + 0.0d)) + (1.8904E-7d * Math.cos(4.36275460261d + (52175.8062831484d * T))) + (6.376E-8d * Math.cos(2.50715381439d + (78263.7094247226d * T))) + (4.58E-8d * Math.cos(6.14257817571d + (104351.612566297d * T))) + (3.061E-8d * Math.cos(3.12497552681d + (130439.515707871d * T))) + (1.732E-8d * Math.cos(6.26642412058d + (156527.418849445d * T)));
    }

    private static double MercuryB4(double T) {
        return 0.0d + (4.276E-8d * Math.cos(1.74579932115d + (26087.9031415742d * T))) + (1.023E-8d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double MercuryR0(double T) {
        return 0.0d + (0.39528271652d * Math.cos((0.0d * T) + 0.0d)) + (0.07834131817d * Math.cos(6.19233722599d + (26087.9031415742d * T))) + (0.00795525557d * Math.cos(2.95989690096d + (52175.8062831484d * T))) + (0.00121281763d * Math.cos(6.01064153805d + (78263.7094247226d * T))) + (2.1921969E-4d * Math.cos(2.77820093975d + (104351.612566297d * T))) + (4.354065E-5d * Math.cos(5.82894543257d + (130439.515707871d * T))) + (9.18228E-6d * Math.cos(2.59650562598d + (156527.418849445d * T))) + (2.60033E-6d * Math.cos(3.02817753482d + (27197.2816936676d * T))) + (2.89955E-6d * Math.cos(1.42441936951d + (25028.521211385d * T))) + (2.01855E-6d * Math.cos(5.6472504035d + (182615.321991019d * T))) + (2.01499E-6d * Math.cos(5.59227724202d + (31749.2351907264d * T))) + (1.4198E-6d * Math.cos(6.25264202645d + (24978.5245894808d * T))) + (1.00144E-6d * Math.cos(3.73435608689d + (21535.9496445154d * T)));
    }

    private static double MercuryR1(double T) {
        return 0.0d + (0.00217347739d * Math.cos(4.65617158663d + (26087.9031415742d * T))) + (4.4141826E-4d * Math.cos(1.42385543975d + (52175.8062831484d * T))) + (1.0094479E-4d * Math.cos(4.47466326316d + (78263.7094247226d * T))) + (2.432804E-5d * Math.cos(1.24226083435d + (104351.612566297d * T))) + (1.624367E-5d * Math.cos((0.0d * T) + 0.0d)) + (6.03996E-6d * Math.cos(4.29303116561d + (130439.515707871d * T))) + (1.52851E-6d * Math.cos(1.0606077981d + (156527.418849445d * T))) + (3.9202E-7d * Math.cos(4.11136751416d + (182615.321991019d * T)));
    }

    private static double MercuryR2(double T) {
        return 0.0d + (3.117867E-5d * Math.cos(3.08231840296d + (26087.9031415742d * T))) + (1.245396E-5d * Math.cos(6.15183317423d + (52175.8062831484d * T))) + (4.24822E-6d * Math.cos(2.9258335296d + (78263.7094247226d * T))) + (1.3613E-6d * Math.cos(5.97983925842d + (104351.612566297d * T))) + (4.2175E-7d * Math.cos(2.74936980629d + (130439.515707871d * T))) + (2.1759E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (1.2793E-7d * Math.cos(5.80143162209d + (156527.418849445d * T)));
    }

    private static double MercuryR3(double T) {
        return 0.0d + (3.2676E-7d * Math.cos(1.67971635359d + (26087.9031415742d * T))) + (2.4166E-7d * Math.cos(4.63403168997d + (52175.8062831484d * T))) + (1.2133E-7d * Math.cos(1.38983781545d + (78263.7094247226d * T))) + (5.14E-8d * Math.cos(4.4391538693d + (104351.612566297d * T))) + (1.981E-8d * Math.cos(1.20733880274d + (130439.515707871d * T)));
    }

    private static double VenusL0(double T) {
        return 0.0d + (3.17614666774d * Math.cos((0.0d * T) + 0.0d)) + (0.01353968419d * Math.cos(5.59313319619d + (10213.285546211d * T))) + (8.9891645E-4d * Math.cos(5.30650048468d + (20426.571092422d * T))) + (5.477201E-5d * Math.cos(4.41630652531d + (7860.4193924392d * T))) + (3.455732E-5d * Math.cos(2.69964470778d + (11790.6290886588d * T))) + (2.372061E-5d * Math.cos(2.99377539568d + (3930.2096962196d * T))) + (1.317108E-5d * Math.cos(5.18668219093d + (26.2983197998d * T))) + (1.664069E-5d * Math.cos(4.2501893503d + (1577.3435424478d * T))) + (1.438322E-5d * Math.cos(4.15745043958d + (9683.5945811164d * T))) + (1.200521E-5d * Math.cos(6.15357115319d + (30639.856638633d * T))) + (7.6138E-6d * Math.cos(1.9501470212d + (529.6909650946d * T))) + (7.07676E-6d * Math.cos(1.06466707214d + (775.522611324d * T))) + (5.84836E-6d * Math.cos(3.99839884762d + (191.4482661116d * T))) + (7.69314E-6d * Math.cos(0.81629615911d + (9437.762934887d * T))) + (4.99915E-6d * Math.cos(4.12340210074d + (15720.8387848784d * T))) + (3.26221E-6d * Math.cos(4.59056473097d + (10404.7338123226d * T))) + (4.29498E-6d * Math.cos(3.58642859752d + (19367.1891622328d * T))) + (3.26967E-6d * Math.cos(5.67736583705d + (5507.5532386674d * T))) + (2.31937E-6d * Math.cos(3.16251057072d + (9153.9036160218d * T))) + (1.79695E-6d * Math.cos(4.65337915578d + (1109.3785520934d * T))) + (1.28263E-6d * Math.cos(4.22604493736d + (20.7753954924d * T))) + (1.55464E-6d * Math.cos(5.57043888948d + (19651.048481098d * T))) + (1.27907E-6d * Math.cos(0.96209822685d + (5661.3320491522d * T))) + (1.05547E-6d * Math.cos(1.53721191253d + (801.8209311238d * T)));
    }

    private static double VenusL1(double T) {
        return 0.0d + (10213.529430529d * Math.cos((0.0d * T) + 0.0d)) + (9.5707712E-4d * Math.cos(2.46424448979d + (10213.285546211d * T))) + (1.4444977E-4d * Math.cos(0.51624564679d + (20426.571092422d * T))) + (2.13374E-6d * Math.cos(1.79547929368d + (30639.856638633d * T))) + (1.51669E-6d * Math.cos(6.10635282369d + (1577.3435424478d * T))) + (1.73904E-6d * Math.cos(2.65535879443d + (26.2983197998d * T))) + (8.2233E-7d * Math.cos(5.7023413373d + (191.4482661116d * T))) + (6.9734E-7d * Math.cos(2.68136034979d + (9437.762934887d * T))) + (5.2408E-7d * Math.cos(3.60013087656d + (775.522611324d * T))) + (3.8318E-7d * Math.cos(1.03379038025d + (529.6909650946d * T))) + (2.9633E-7d * Math.cos(1.25056322354d + (5507.5532386674d * T))) + (2.5056E-7d * Math.cos(6.10664792855d + (10404.7338123226d * T)));
    }

    private static double VenusL2(double T) {
        return 0.0d + (5.4127076E-4d * Math.cos((0.0d * T) + 0.0d)) + (3.89146E-5d * Math.cos(0.34514360047d + (10213.285546211d * T))) + (1.33788E-5d * Math.cos(2.02011286082d + (20426.571092422d * T))) + (2.3836E-7d * Math.cos(2.04592119012d + (26.2983197998d * T))) + (1.9331E-7d * Math.cos(3.53527371458d + (30639.856638633d * T))) + (9.984E-8d * Math.cos(3.97130221102d + (775.522611324d * T))) + (7.046E-8d * Math.cos(1.51962593409d + (1577.3435424478d * T))) + (6.014E-8d * Math.cos(0.99926757893d + (191.4482661116d * T)));
    }

    private static double VenusL3(double T) {
        return 0.0d + (1.35742E-6d * Math.cos(4.80389020993d + (10213.285546211d * T))) + (7.7846E-7d * Math.cos(3.66876371591d + (20426.571092422d * T))) + (2.6023E-7d * Math.cos((0.0d * T) + 0.0d));
    }

    private static double VenusL4(double T) {
        return 0.0d + (1.14016E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (3.209E-8d * Math.cos(5.20514170164d + (20426.571092422d * T))) + (1.714E-8d * Math.cos(2.51099591706d + (10213.285546211d * T)));
    }

    private static double VenusL5(double T) {
        return 0.0d + (8.74E-9d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double VenusB0(double T) {
        return 0.0d + (0.05923638472d * Math.cos(0.26702775813d + (10213.285546211d * T))) + (4.0107978E-4d * Math.cos(1.14737178106d + (20426.571092422d * T))) + (3.2814918E-4d * Math.cos(3.14159265359d + (0.0d * T))) + (1.011392E-5d * Math.cos(1.08946123021d + (30639.856638633d * T))) + (1.49458E-6d * Math.cos(6.25390296069d + (18073.7049386502d * T))) + (1.37788E-6d * Math.cos(0.86020146523d + (1577.3435424478d * T))) + (1.29973E-6d * Math.cos(3.67152483651d + (9437.762934887d * T))) + (1.19507E-6d * Math.cos(3.70468812804d + (2352.8661537718d * T))) + (1.07971E-6d * Math.cos(4.53903677647d + (22003.9146348698d * T)));
    }

    private static double VenusB1(double T) {
        return 0.0d + (0.00513347602d * Math.cos(1.80364310797d + (10213.285546211d * T))) + (4.3801E-5d * Math.cos(3.38615711591d + (20426.571092422d * T))) + (1.96586E-6d * Math.cos(2.53001197486d + (30639.856638633d * T))) + (1.99162E-6d * Math.cos((0.0d * T) + 0.0d));
    }

    private static double VenusB2(double T) {
        return 0.0d + (2.2377665E-4d * Math.cos(3.38509143877d + (10213.285546211d * T))) + (2.81739E-6d * Math.cos((0.0d * T) + 0.0d)) + (1.73164E-6d * Math.cos(5.25563766915d + (20426.571092422d * T))) + (2.6945E-7d * Math.cos(3.87040891568d + (30639.856638633d * T)));
    }

    private static double VenusB3(double T) {
        return 0.0d + (6.46671E-6d * Math.cos(4.99166565277d + (10213.285546211d * T))) + (1.9952E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (5.54E-8d * Math.cos(0.77376923951d + (20426.571092422d * T))) + (2.526E-8d * Math.cos(5.4449376302d + (30639.856638633d * T)));
    }

    private static double VenusB4(double T) {
        return 0.0d + (1.4102E-7d * Math.cos(0.31537190181d + (10213.285546211d * T)));
    }

    private static double VenusR0(double T) {
        return 0.0d + (0.72334820905d * Math.cos((0.0d * T) + 0.0d)) + (0.00489824185d * Math.cos(4.02151832268d + (10213.285546211d * T))) + (1.658058E-5d * Math.cos(4.90206728012d + (20426.571092422d * T))) + (1.632093E-5d * Math.cos(2.84548851892d + (7860.4193924392d * T))) + (1.378048E-5d * Math.cos(1.128465906d + (11790.6290886588d * T))) + (4.98399E-6d * Math.cos(2.58682187717d + (9683.5945811164d * T))) + (3.73958E-6d * Math.cos(1.42314837063d + (3930.2096962196d * T))) + (2.63616E-6d * Math.cos(5.5293818592d + (9437.762934887d * T))) + (2.37455E-6d * Math.cos(2.55135903978d + (15720.8387848784d * T))) + (2.21983E-6d * Math.cos(2.01346776772d + (19367.1891622328d * T))) + (1.19467E-6d * Math.cos(3.01975365264d + (10404.7338123226d * T))) + (1.25896E-6d * Math.cos(2.72769833559d + (1577.3435424478d * T)));
    }

    private static double VenusR1(double T) {
        return 0.0d + (3.4551039E-4d * Math.cos(0.89198710598d + (10213.285546211d * T))) + (2.34203E-6d * Math.cos(1.77224942714d + (20426.571092422d * T))) + (2.33998E-6d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double VenusR2(double T) {
        return 0.0d + (1.406587E-5d * Math.cos(5.0636639519d + (10213.285546211d * T))) + (1.5529E-7d * Math.cos(5.47321687981d + (20426.571092422d * T))) + (1.3059E-7d * Math.cos((0.0d * T) + 0.0d));
    }

    private static double VenusR3(double T) {
        return 0.0d + (4.9582E-7d * Math.cos(3.2226355452d + (10213.285546211d * T)));
    }

    private static double VenusR4(double T) {
        return 0.0d + (5.73E-9d * Math.cos(0.9222969782d + (10213.285546211d * T)));
    }

    private static double EarthL0(double T) {
        return 0.0d + (1.75347045673d * Math.cos((0.0d * T) + 0.0d)) + (0.03341656456d * Math.cos(4.66925680417d + (6283.0758499914d * T))) + (3.4894275E-4d * Math.cos(4.62610241759d + (12566.1516999828d * T))) + (3.417571E-5d * Math.cos(2.82886579606d + (3.523118349d * T))) + (3.497056E-5d * Math.cos(2.74411800971d + (5753.3848848968d * T))) + (3.135896E-5d * Math.cos(3.62767041758d + (77713.7714681205d * T))) + (2.676218E-5d * Math.cos(4.41808351397d + (7860.4193924392d * T))) + (2.342687E-5d * Math.cos(6.13516237631d + (3930.2096962196d * T))) + (1.273166E-5d * Math.cos(2.03709655772d + (529.6909650946d * T))) + (1.324292E-5d * Math.cos(0.74246356352d + (11506.7697697936d * T))) + (9.01855E-6d * Math.cos(2.04505443513d + (26.2983197998d * T))) + (1.199167E-5d * Math.cos(1.10962944315d + (1577.3435424478d * T))) + (8.57223E-6d * Math.cos(3.50849156957d + (398.1490034082d * T))) + (7.79786E-6d * Math.cos(1.17882652114d + (5223.6939198022d * T))) + (9.9025E-6d * Math.cos(5.23268129594d + (5884.9268465832d * T))) + (7.53141E-6d * Math.cos(2.53339053818d + (5507.5532386674d * T))) + (5.05264E-6d * Math.cos(4.58292563052d + (18849.2275499742d * T))) + (4.92379E-6d * Math.cos(4.20506639861d + (775.522611324d * T))) + (3.56655E-6d * Math.cos(2.91954116867d + (0.0673103028d * T))) + (2.84125E-6d * Math.cos(1.89869034186d + (796.2980068164d * T))) + (2.4281E-6d * Math.cos(0.34481140906d + (5486.777843175d * T))) + (3.17087E-6d * Math.cos(5.84901952218d + (11790.6290886588d * T))) + (2.71039E-6d * Math.cos(0.31488607649d + (10977.078804699d * T))) + (2.0616E-6d * Math.cos(4.80646606059d + (2544.3144198834d * T))) + (2.05385E-6d * Math.cos(1.86947813692d + (5573.1428014331d * T))) + (2.02261E-6d * Math.cos(2.45767795458d + (6069.7767545534d * T))) + (1.26184E-6d * Math.cos(1.0830263021d + (20.7753954924d * T))) + (1.55516E-6d * Math.cos(0.83306073807d + (213.299095438d * T))) + (1.15132E-6d * Math.cos(0.64544911683d + (0.9803210682d * T))) + (1.02851E-6d * Math.cos(0.63599846727d + (4694.0029547076d * T))) + (1.01724E-6d * Math.cos(4.26679821365d + (7.1135470008d * T))) + (9.9206E-7d * Math.cos(6.20992940258d + (2146.1654164752d * T))) + (1.32212E-6d * Math.cos(3.41118275555d + (2942.4634232916d * T))) + (9.7607E-7d * Math.cos(0.6810127227d + (155.4203994342d * T))) + (8.5128E-7d * Math.cos(1.29870743025d + (6275.9623029906d * T))) + (7.4651E-7d * Math.cos(1.75508916159d + (5088.6288397668d * T))) + (1.01895E-6d * Math.cos(0.97569221824d + (15720.8387848784d * T))) + (8.4711E-7d * Math.cos(3.67080093025d + (71430.6956181291d * T))) + (7.3547E-7d * Math.cos(4.67926565481d + (801.8209311238d * T))) + (7.3874E-7d * Math.cos(3.50319443167d + (3154.6870848956d * T))) + (7.8756E-7d * Math.cos(3.03698313141d + (12036.4607348882d * T))) + (7.9637E-7d * Math.cos(1.807913307d + (17260.1546546904d * T))) + (8.5803E-7d * Math.cos(5.98322631256d + (161000.685737674d * T))) + (5.6963E-7d * Math.cos(2.78430398043d + (6286.5989683404d * T))) + (6.1148E-7d * Math.cos(1.81839811024d + (7084.8967811152d * T))) + (6.9627E-7d * Math.cos(0.83297596966d + (9437.762934887d * T))) + (5.6116E-7d * Math.cos(4.38694880779d + (14143.4952424306d * T))) + (6.2449E-7d * Math.cos(3.97763880587d + (8827.3902698748d * T))) + (5.1145E-7d * Math.cos(0.28306864501d + (5856.4776591154d * T))) + (5.5577E-7d * Math.cos(3.47006009062d + (6279.5527316424d * T))) + (4.1036E-7d * Math.cos(5.36817351402d + (8429.2412664666d * T))) + (5.1605E-7d * Math.cos(1.33282746983d + (1748.016413067d * T))) + (5.1992E-7d * Math.cos(0.18914945834d + (12139.5535091068d * T))) + (4.9E-7d * Math.cos(0.48735065033d + (1194.4470102246d * T))) + (3.92E-7d * Math.cos(6.16832995016d + (10447.3878396044d * T))) + (3.5566E-7d * Math.cos(1.77597314691d + (6812.766815086d * T))) + (3.677E-7d * Math.cos(6.04133859347d + (10213.285546211d * T))) + (3.6596E-7d * Math.cos(2.56955238628d + (1059.3819301892d * T))) + (3.3291E-7d * Math.cos(0.59309499459d + (17789.845619785d * T))) + (3.5954E-7d * Math.cos(1.70876111898d + (2352.8661537718d * T))) + (4.0938E-7d * Math.cos(2.39850881707d + (19651.048481098d * T))) + (3.0047E-7d * Math.cos(2.73975123935d + (1349.8674096588d * T))) + (3.0412E-7d * Math.cos(0.44294464135d + (83996.8473181119d * T))) + (2.3663E-7d * Math.cos(0.48473567763d + (8031.0922630584d * T))) + (2.3574E-7d * Math.cos(2.06527720049d + (3340.6124266998d * T))) + (2.1089E-7d * Math.cos(4.14825464101d + (951.7184062506d * T))) + (2.4738E-7d * Math.cos(0.21484762138d + (3.5904286518d * T))) + (2.5352E-7d * Math.cos(3.16470953405d + (4690.4798363586d * T)));
    }

    private static double EarthL1(double T) {
        return 0.0d + (6283.31966747491d * Math.cos((0.0d * T) + 0.0d)) + (0.00206058863d * Math.cos(2.67823455584d + (6283.0758499914d * T))) + (4.30343E-5d * Math.cos(2.63512650414d + (12566.1516999828d * T))) + (4.25264E-6d * Math.cos(1.59046980729d + (3.523118349d * T))) + (1.08977E-6d * Math.cos(2.96618001993d + (1577.3435424478d * T))) + (9.3478E-7d * Math.cos(2.59212835365d + (18849.2275499742d * T))) + (1.19261E-6d * Math.cos(5.79557487799d + (26.2983197998d * T))) + (7.2122E-7d * Math.cos(1.13846158196d + (529.6909650946d * T))) + (6.7768E-7d * Math.cos(1.87472304791d + (398.1490034082d * T))) + (6.7327E-7d * Math.cos(4.40918235168d + (5507.5532386674d * T))) + (5.9027E-7d * Math.cos(2.8879703846d + (5223.6939198022d * T))) + (5.5976E-7d * Math.cos(2.17471680261d + (155.4203994342d * T))) + (4.5407E-7d * Math.cos(0.39803079805d + (796.2980068164d * T))) + (3.6369E-7d * Math.cos(0.46624739835d + (775.522611324d * T))) + (2.8958E-7d * Math.cos(2.64707383882d + (7.1135470008d * T))) + (1.9097E-7d * Math.cos(1.84628332577d + (5486.777843175d * T))) + (2.0844E-7d * Math.cos(5.34138275149d + (0.9803210682d * T))) + (1.8508E-7d * Math.cos(4.96855124577d + (213.299095438d * T))) + (1.6233E-7d * Math.cos(0.03216483047d + (2544.3144198834d * T))) + (1.7293E-7d * Math.cos(2.99116864949d + (6275.9623029906d * T))) + (1.5832E-7d * Math.cos(1.43049285325d + (2146.1654164752d * T))) + (1.4615E-7d * Math.cos(1.20532366323d + (10977.078804699d * T))) + (1.1877E-7d * Math.cos(3.25804815607d + (5088.6288397668d * T))) + (1.1514E-7d * Math.cos(2.07502418155d + (4694.0029547076d * T))) + (9.721E-8d * Math.cos(4.23925472239d + (1349.8674096588d * T))) + (9.969E-8d * Math.cos(1.30262991097d + (6286.5989683404d * T))) + (9.452E-8d * Math.cos(2.69957062864d + (242.728603974d * T))) + (1.2461E-7d * Math.cos(2.83432285512d + (1748.016413067d * T))) + (1.1808E-7d * Math.cos(5.2737979048d + (1194.4470102246d * T))) + (8.577E-8d * Math.cos(5.64475868067d + (951.7184062506d * T))) + (1.0641E-7d * Math.cos(0.76614199202d + (553.5694028424d * T))) + (7.576E-8d * Math.cos(5.30062664886d + (2352.8661537718d * T))) + (5.834E-8d * Math.cos(1.76649917904d + (1059.3819301892d * T))) + (6.385E-8d * Math.cos(2.65033984967d + (9437.762934887d * T))) + (5.223E-8d * Math.cos(5.66135767624d + (71430.6956181291d * T))) + (5.305E-8d * Math.cos(0.90857521574d + (3154.6870848956d * T))) + (6.101E-8d * Math.cos(4.66632584188d + (4690.4798363586d * T)));
    }

    private static double EarthL2(double T) {
        return 0.0d + (5.291887E-4d * Math.cos((0.0d * T) + 0.0d)) + (8.719837E-5d * Math.cos(1.07209665242d + (6283.0758499914d * T))) + (3.09125E-6d * Math.cos(0.86728818832d + (12566.1516999828d * T))) + (2.7339E-7d * Math.cos(0.05297871691d + (3.523118349d * T))) + (1.6334E-7d * Math.cos(5.18826691036d + (26.2983197998d * T))) + (1.5752E-7d * Math.cos(3.6845788943d + (155.4203994342d * T))) + (9.541E-8d * Math.cos(0.75742297675d + (18849.2275499742d * T))) + (8.937E-8d * Math.cos(2.05705419118d + (77713.7714681205d * T))) + (6.952E-8d * Math.cos(0.8267330541d + (775.522611324d * T))) + (5.064E-8d * Math.cos(4.66284525271d + (1577.3435424478d * T))) + (4.061E-8d * Math.cos(1.03057162962d + (7.1135470008d * T))) + (3.463E-8d * Math.cos(5.14074632811d + (796.2980068164d * T))) + (3.169E-8d * Math.cos(6.05291851171d + (5507.5532386674d * T))) + (3.02E-8d * Math.cos(1.19246506441d + (242.728603974d * T))) + (2.886E-8d * Math.cos(6.11652627155d + (529.6909650946d * T))) + (3.81E-8d * Math.cos(3.4405080349d + (5573.1428014331d * T))) + (2.714E-8d * Math.cos(0.30637881025d + (398.1490034082d * T))) + (2.371E-8d * Math.cos(4.38118838167d + (5223.6939198022d * T))) + (2.538E-8d * Math.cos(2.27992810679d + (553.5694028424d * T))) + (2.079E-8d * Math.cos(3.75435330484d + (0.9803210682d * T)));
    }

    private static double EarthL3(double T) {
        return 0.0d + (2.89226E-6d * Math.cos(5.84384198723d + (6283.0758499914d * T))) + (3.4955E-7d * Math.cos((0.0d * T) + 0.0d)) + (1.6819E-7d * Math.cos(5.48766912348d + (12566.1516999828d * T))) + (2.962E-8d * Math.cos(5.19577265202d + (155.4203994342d * T))) + (1.288E-8d * Math.cos(4.72200252235d + (3.523118349d * T))) + (6.35E-9d * Math.cos(5.96925937141d + (242.728603974d * T)));
    }

    private static double EarthL4(double T) {
        return 0.0d + (1.14084E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (7.717E-8d * Math.cos(4.13446589358d + (6283.0758499914d * T))) + (7.65E-9d * Math.cos(3.83803776214d + (12566.1516999828d * T)));
    }

    private static double EarthL5(double T) {
        return 0.0d + (8.78E-9d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double EarthB0(double T) {
        return 0.0d + (2.7962E-6d * Math.cos(3.19870156017d + (84334.6615813083d * T))) + (1.01643E-6d * Math.cos(5.42248619256d + (5507.5532386674d * T))) + (8.0445E-7d * Math.cos(3.88013204458d + (5223.6939198022d * T))) + (4.3806E-7d * Math.cos(3.70444689758d + (2352.8661537718d * T))) + (3.1933E-7d * Math.cos(4.00026369781d + (1577.3435424478d * T)));
    }

    private static double EarthB1(double T) {
        return 0.0d + (9.03E-8d * Math.cos(3.8972906189d + (5507.5532386674d * T))) + (6.177E-8d * Math.cos(1.73038850355d + (5223.6939198022d * T)));
    }

    private static double EarthR0(double T) {
        return 0.0d + (1.00013988799d * Math.cos((0.0d * T) + 0.0d)) + (0.01670699626d * Math.cos(3.09846350771d + (6283.0758499914d * T))) + (1.3956023E-4d * Math.cos(3.0552460962d + (12566.1516999828d * T))) + (3.08372E-5d * Math.cos(5.19846674381d + (77713.7714681205d * T))) + (1.628461E-5d * Math.cos(1.17387749012d + (5753.3848848968d * T))) + (1.575568E-5d * Math.cos(2.84685245825d + (7860.4193924392d * T))) + (9.24799E-6d * Math.cos(5.45292234084d + (11506.7697697936d * T))) + (5.42444E-6d * Math.cos(4.56409149777d + (3930.2096962196d * T))) + (4.7211E-6d * Math.cos(3.66100022149d + (5884.9268465832d * T))) + (3.2878E-6d * Math.cos(5.89983646482d + (5223.6939198022d * T))) + (3.45983E-6d * Math.cos(0.96368617687d + (5507.5532386674d * T))) + (3.06784E-6d * Math.cos(0.29867139512d + (5573.1428014331d * T))) + (1.74844E-6d * Math.cos(3.01193636534d + (18849.2275499742d * T))) + (2.43189E-6d * Math.cos(4.27349536153d + (11790.6290886588d * T))) + (2.11829E-6d * Math.cos(5.84714540314d + (1577.3435424478d * T))) + (1.85752E-6d * Math.cos(5.02194447178d + (10977.078804699d * T))) + (1.09835E-6d * Math.cos(5.05510636285d + (5486.777843175d * T))) + (9.8316E-7d * Math.cos(0.88681311277d + (6069.7767545534d * T))) + (8.6499E-7d * Math.cos(5.68959778254d + (15720.8387848784d * T))) + (8.5825E-7d * Math.cos(1.27083733351d + (161000.685737674d * T))) + (6.2916E-7d * Math.cos(0.92177108832d + (529.6909650946d * T))) + (5.7056E-7d * Math.cos(2.01374292014d + (83996.8473181119d * T))) + (6.4903E-7d * Math.cos(0.27250613787d + (17260.1546546904d * T))) + (4.9384E-7d * Math.cos(3.24501240359d + (2544.3144198834d * T))) + (5.5736E-7d * Math.cos(5.24159798933d + (71430.6956181291d * T))) + (4.2515E-7d * Math.cos(6.01110242003d + (6275.9623029906d * T))) + (4.6963E-7d * Math.cos(2.57805070386d + (775.522611324d * T))) + (3.8968E-7d * Math.cos(5.36071738169d + (4694.0029547076d * T))) + (4.4661E-7d * Math.cos(5.53715807302d + (9437.762934887d * T))) + (3.566E-7d * Math.cos(1.67468058995d + (12036.4607348882d * T))) + (3.1921E-7d * Math.cos(0.18368229781d + (5088.6288397668d * T))) + (3.1846E-7d * Math.cos(1.77775642085d + (398.1490034082d * T))) + (3.3193E-7d * Math.cos(0.24370300098d + (7084.8967811152d * T))) + (3.8245E-7d * Math.cos(2.39255343974d + (8827.3902698748d * T))) + (2.8464E-7d * Math.cos(1.21344868176d + (6286.5989683404d * T))) + (3.749E-7d * Math.cos(0.82952922332d + (19651.048481098d * T))) + (3.6957E-7d * Math.cos(4.90107591914d + (12139.5535091068d * T))) + (3.4537E-7d * Math.cos(1.84270693282d + (2942.4634232916d * T))) + (2.6275E-7d * Math.cos(4.58896850401d + (10447.3878396044d * T))) + (2.4596E-7d * Math.cos(3.78660875483d + (8429.2412664666d * T))) + (2.3587E-7d * Math.cos(0.26866117066d + (796.2980068164d * T))) + (2.7793E-7d * Math.cos(1.89934330904d + (6279.5527316424d * T)));
    }

    private static double EarthR1(double T) {
        return 0.0d + (0.00103018608d * Math.cos(1.10748969588d + (6283.0758499914d * T))) + (1.721238E-5d * Math.cos(1.06442301418d + (12566.1516999828d * T))) + (7.02215E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (3.2346E-7d * Math.cos(1.02169059149d + (18849.2275499742d * T))) + (3.0799E-7d * Math.cos(2.84353804832d + (5507.5532386674d * T))) + (2.4971E-7d * Math.cos(1.31906709482d + (5223.6939198022d * T))) + (1.8485E-7d * Math.cos(1.42429748614d + (1577.3435424478d * T))) + (1.0078E-7d * Math.cos(5.91378194648d + (10977.078804699d * T))) + (8.634E-8d * Math.cos(0.27146150602d + (5486.777843175d * T))) + (8.654E-8d * Math.cos(1.42046854427d + (6275.9623029906d * T)));
    }

    private static double EarthR2(double T) {
        return 0.0d + (4.359385E-5d * Math.cos(5.78455133738d + (6283.0758499914d * T))) + (1.23633E-6d * Math.cos(5.57934722157d + (12566.1516999828d * T))) + (1.2341E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (8.792E-8d * Math.cos(3.62777733395d + (77713.7714681205d * T))) + (5.689E-8d * Math.cos(1.86958905084d + (5573.1428014331d * T))) + (3.301E-8d * Math.cos(5.47027913302d + (18849.2275499742d * T)));
    }

    private static double EarthR3(double T) {
        return 0.0d + (1.44595E-6d * Math.cos(4.27319435148d + (6283.0758499914d * T))) + (6.729E-8d * Math.cos(3.91697608662d + (12566.1516999828d * T)));
    }

    private static double EarthR4(double T) {
        return 0.0d + (3.858E-8d * Math.cos(2.56384387339d + (6283.0758499914d * T)));
    }

    private static double MarsL0(double T) {
        return 0.0d + (6.20347711583d * Math.cos((0.0d * T) + 0.0d)) + (0.186563681d * Math.cos(5.05037100303d + (3340.6124266998d * T))) + (0.01108216792d * Math.cos(5.40099836958d + (6681.2248533996d * T))) + (9.1798394E-4d * Math.cos(5.75478745111d + (10021.8372800994d * T))) + (2.7744987E-4d * Math.cos(5.97049512942d + (3.523118349d * T))) + (1.061023E-4d * Math.cos(2.93958524973d + (2281.2304965106d * T))) + (1.2315897E-4d * Math.cos(0.84956081238d + (2810.9214616052d * T))) + (8.926772E-5d * Math.cos(4.15697845939d + (0.0172536522d * T))) + (8.715688E-5d * Math.cos(6.11005159792d + (13362.4497067992d * T))) + (6.797552E-5d * Math.cos(0.36462243626d + (398.1490034082d * T))) + (7.774867E-5d * Math.cos(3.33968655074d + (5621.8429232104d * T))) + (3.575079E-5d * Math.cos(1.66186540141d + (2544.3144198834d * T))) + (4.161101E-5d * Math.cos(0.2281497533d + (2942.4634232916d * T))) + (3.07525E-5d * Math.cos(0.85696597082d + (191.4482661116d * T))) + (2.628122E-5d * Math.cos(0.6480614357d + (3337.0893083508d * T))) + (2.937543E-5d * Math.cos(6.07893711408d + (0.0673103028d * T))) + (2.38942E-5d * Math.cos(5.03896401349d + (796.2980068164d * T))) + (2.579842E-5d * Math.cos(0.02996706197d + (3344.1355450488d * T))) + (1.52814E-5d * Math.cos(1.14979306228d + (6151.533888305d * T))) + (1.798808E-5d * Math.cos(0.65634026844d + (529.6909650946d * T))) + (1.264356E-5d * Math.cos(3.62275092231d + (5092.1519581158d * T))) + (1.286232E-5d * Math.cos(3.06795924626d + (2146.1654164752d * T))) + (1.546408E-5d * Math.cos(2.91579633392d + (1751.539531416d * T))) + (1.024907E-5d * Math.cos(3.69334293555d + (8962.4553499102d * T))) + (8.91567E-6d * Math.cos(0.1829389909d + (16703.062133499d * T))) + (8.5876E-6d * Math.cos(2.40093704204d + (2914.0142358238d * T))) + (8.32718E-6d * Math.cos(2.46418591282d + (3340.5951730476d * T))) + (8.32724E-6d * Math.cos(4.49495753458d + (3340.629680352d * T))) + (7.12899E-6d * Math.cos(3.66336014788d + (1059.3819301892d * T))) + (7.48724E-6d * Math.cos(3.82248399468d + (155.4203994342d * T))) + (7.23863E-6d * Math.cos(0.67497565801d + (3738.761430108d * T))) + (6.35557E-6d * Math.cos(2.92182704275d + (8432.7643848156d * T))) + (6.55163E-6d * Math.cos(0.48864075176d + (3127.3133312618d * T))) + (5.50472E-6d * Math.cos(3.81001205408d + (0.9803210682d * T))) + (5.52746E-6d * Math.cos(4.47478863016d + (1748.016413067d * T))) + (4.25972E-6d * Math.cos(0.55365138172d + (6283.0758499914d * T))) + (4.15132E-6d * Math.cos(0.49662314774d + (213.299095438d * T))) + (4.72164E-6d * Math.cos(3.6254781941d + (1194.4470102246d * T))) + (3.06552E-6d * Math.cos(0.38052862973d + (6684.7479717486d * T))) + (3.12141E-6d * Math.cos(0.99853322843d + (6677.7017350506d * T))) + (2.93199E-6d * Math.cos(4.22131277914d + (20.7753954924d * T))) + (3.02377E-6d * Math.cos(4.48618150321d + (3532.0606928114d * T))) + (2.74028E-6d * Math.cos(0.54222141841d + (3340.545116397d * T))) + (2.81073E-6d * Math.cos(5.88163372945d + (1349.8674096588d * T))) + (2.31185E-6d * Math.cos(1.28240685294d + (3870.3033917944d * T))) + (2.836E-6d * Math.cos(5.76885494123d + (3149.1641605882d * T))) + (2.36114E-6d * Math.cos(5.75504515576d + (3333.498879699d * T))) + (2.74035E-6d * Math.cos(0.13372501211d + (3340.6797370026d * T))) + (2.99396E-6d * Math.cos(2.78323705697d + (6254.6266625236d * T))) + (2.04161E-6d * Math.cos(2.82133266185d + (1221.8485663214d * T))) + (2.38857E-6d * Math.cos(5.37155471672d + (4136.9104335162d * T))) + (1.88639E-6d * Math.cos(1.49103016486d + (9492.1463150048d * T))) + (2.21225E-6d * Math.cos(3.50466672203d + (382.8965322232d * T))) + (1.79196E-6d * Math.cos(1.00561112574d + (951.7184062506d * T))) + (1.7211E-6d * Math.cos(0.43943041719d + (5486.777843175d * T))) + (1.93126E-6d * Math.cos(3.35715137745d + (3.5904286518d * T))) + (1.44305E-6d * Math.cos(1.41874193418d + (135.0650800354d * T))) + (1.60011E-6d * Math.cos(3.94854735192d + (4562.4609930212d * T))) + (1.74068E-6d * Math.cos(2.41360332576d + (553.5694028424d * T))) + (1.30993E-6d * Math.cos(4.04491720264d + (12303.06777661d * T))) + (1.38245E-6d * Math.cos(4.30145176915d + (7.1135470008d * T))) + (1.28062E-6d * Math.cos(1.80665643332d + (5088.6288397668d * T))) + (1.39897E-6d * Math.cos(3.32592516164d + (2700.7151403858d * T))) + (1.28102E-6d * Math.cos(2.20806651008d + (1592.5960136328d * T))) + (1.16945E-6d * Math.cos(3.12805282207d + (7903.073419721d * T))) + (1.10375E-6d * Math.cos(1.05195079687d + (242.728603974d * T))) + (1.13486E-6d * Math.cos(3.70070798123d + (1589.0728952838d * T))) + (1.0009E-6d * Math.cos(3.24343740861d + (11773.3768115154d * T))) + (9.5592E-7d * Math.cos(0.53954181149d + (20043.6745601988d * T))) + (9.8947E-7d * Math.cos(4.8455829474d + (6681.2421070518d * T))) + (1.04541E-6d * Math.cos(0.78535382076d + (8827.3902698748d * T)));
    }

    private static double MarsL1(double T) {
        return 0.0d + (3340.85627474342d * Math.cos((0.0d * T) + 0.0d)) + (0.01458227051d * Math.cos(3.60426053609d + (3340.6124266998d * T))) + (0.00164901343d * Math.cos(3.92631250962d + (6681.2248533996d * T))) + (1.9963338E-4d * Math.cos(4.2659406103d + (10021.8372800994d * T))) + (3.452399E-5d * Math.cos(4.73210386365d + (3.523118349d * T))) + (2.48548E-5d * Math.cos(4.61277567318d + (13362.4497067992d * T))) + (8.41551E-6d * Math.cos(4.45858256765d + (2281.2304965106d * T))) + (5.37566E-6d * Math.cos(5.01589727492d + (398.1490034082d * T))) + (5.21041E-6d * Math.cos(4.99422678175d + (3344.1355450488d * T))) + (4.32614E-6d * Math.cos(2.5606640286d + (191.4482661116d * T))) + (4.29656E-6d * Math.cos(5.31646162367d + (155.4203994342d * T))) + (3.81747E-6d * Math.cos(3.53881289437d + (796.2980068164d * T))) + (3.14129E-6d * Math.cos(4.96335266049d + (16703.062133499d * T))) + (2.82804E-6d * Math.cos(3.15967518204d + (2544.3144198834d * T))) + (2.05664E-6d * Math.cos(4.5689145566d + (2146.1654164752d * T))) + (1.68805E-6d * Math.cos(1.32894813366d + (3337.0893083508d * T))) + (1.57587E-6d * Math.cos(4.18501035954d + (1751.539531416d * T))) + (1.33686E-6d * Math.cos(2.23325104196d + (0.9803210682d * T))) + (1.16561E-6d * Math.cos(2.21347652545d + (1059.3819301892d * T))) + (1.17591E-6d * Math.cos(6.02407213861d + (6151.533888305d * T))) + (1.13595E-6d * Math.cos(5.42803224317d + (3738.761430108d * T))) + (1.33563E-6d * Math.cos(5.97421903927d + (1748.016413067d * T))) + (9.1098E-7d * Math.cos(1.09627836591d + (1349.8674096588d * T))) + (8.3301E-7d * Math.cos(5.29636626272d + (6684.7479717486d * T))) + (1.13876E-6d * Math.cos(2.12869455089d + (1194.4470102246d * T))) + (8.0776E-7d * Math.cos(4.42813405865d + (529.6909650946d * T))) + (7.9531E-7d * Math.cos(2.2486426633d + (8962.4553499102d * T))) + (7.2505E-7d * Math.cos(5.8420816324d + (242.728603974d * T))) + (7.2946E-7d * Math.cos(2.50189460554d + (951.7184062506d * T))) + (7.1487E-7d * Math.cos(3.85636094435d + (2914.0142358238d * T))) + (8.5342E-7d * Math.cos(3.90854841008d + (553.5694028424d * T))) + (6.7582E-7d * Math.cos(5.02327686473d + (382.8965322232d * T))) + (Math.cos(1.01802439311d + (3340.5951730476d * T)) * 6.5089E-7d) + (Math.cos(3.04879603978d + (3340.629680352d * T)) * 6.5089E-7d) + (6.1508E-7d * Math.cos(4.151831598d + (3149.1641605882d * T))) + (4.8477E-7d * Math.cos(4.87362121538d + (213.299095438d * T))) + (4.6584E-7d * Math.cos(1.31452419914d + (3185.1920272656d * T))) + (5.652E-7d * Math.cos(3.8881369932d + (4136.9104335162d * T))) + (4.7613E-7d * Math.cos(1.18238046057d + (3333.498879699d * T))) + (4.1343E-7d * Math.cos(0.71385375517d + (1592.5960136328d * T))) + (4.0055E-7d * Math.cos(5.31611875491d + (20043.6745601988d * T))) + (4.0272E-7d * Math.cos(2.72542480614d + (7.1135470008d * T))) + (3.2886E-7d * Math.cos(5.41067411968d + (6283.0758499914d * T))) + (2.8244E-7d * Math.cos(0.04534124888d + (9492.1463150048d * T))) + (2.2294E-7d * Math.cos(5.88516997273d + (3870.3033917944d * T))) + (2.2431E-7d * Math.cos(5.46592525433d + (20.3553193988d * T))) + (2.2612E-7d * Math.cos(0.83775884934d + (3097.88382272579d * T))) + (2.1418E-7d * Math.cos(5.37934044204d + (3340.545116397d * T))) + (2.3335E-7d * Math.cos(6.16762213077d + (3532.0606928114d * T))) + (2.6579E-7d * Math.cos(3.88960724782d + (1221.8485663214d * T))) + (2.2797E-7d * Math.cos(1.54504711003d + (2274.1169495098d * T))) + (2.0431E-7d * Math.cos(2.36353950189d + (1589.0728952838d * T))) + (2.0186E-7d * Math.cos(3.36375535766d + (5088.6288397668d * T))) + (2.6554E-7d * Math.cos(5.11271747607d + (2700.7151403858d * T)));
    }

    private static double MarsL2(double T) {
        return 0.0d + (5.8015791E-4d * Math.cos(2.04979463279d + (3340.6124266998d * T))) + (5.4187645E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.3908426E-4d * Math.cos(2.45742359888d + (6681.2248533996d * T))) + (2.465104E-5d * Math.cos(2.80000020929d + (10021.8372800994d * T))) + (3.98379E-6d * Math.cos(3.14118428289d + (13362.4497067992d * T))) + (2.22022E-6d * Math.cos(3.19436080019d + (3.523118349d * T))) + (1.20957E-6d * Math.cos(0.54325292454d + (155.4203994342d * T))) + (6.1517E-7d * Math.cos(3.48529427371d + (16703.062133499d * T))) + (5.3638E-7d * Math.cos(3.54191121461d + (3344.1355450488d * T))) + (3.4268E-7d * Math.cos(6.00188499119d + (2281.2304965106d * T))) + (3.1665E-7d * Math.cos(4.14015171788d + (191.4482661116d * T))) + (2.9839E-7d * Math.cos(1.99870679845d + (796.2980068164d * T))) + (2.3168E-7d * Math.cos(4.33403365928d + (242.728603974d * T))) + (2.1659E-7d * Math.cos(3.44532466378d + (398.1490034082d * T))) + (1.6044E-7d * Math.cos(6.11000472441d + (2146.1654164752d * T))) + (2.037E-7d * Math.cos(5.421913754d + (553.5694028424d * T))) + (1.4927E-7d * Math.cos(6.09541783564d + (3185.1920272656d * T))) + (1.6227E-7d * Math.cos(0.65678953303d + (0.9803210682d * T))) + (1.4317E-7d * Math.cos(2.61851897591d + (1349.8674096588d * T))) + (1.4416E-7d * Math.cos(4.01923812101d + (951.7184062506d * T))) + (1.1934E-7d * Math.cos(3.86122163021d + (6684.7479717486d * T))) + (1.5648E-7d * Math.cos(1.2208612194d + (1748.016413067d * T))) + (1.126E-7d * Math.cos(4.71822363671d + (2544.3144198834d * T))) + (1.3352E-7d * Math.cos(0.60189008414d + (1194.4470102246d * T))) + (1.0396E-7d * Math.cos(0.25038714677d + (382.8965322232d * T))) + (9.468E-8d * Math.cos(0.68170713564d + (1059.3819301892d * T))) + (9.229E-8d * Math.cos(3.83209092321d + (20043.6745601988d * T))) + (9.005E-8d * Math.cos(3.88271826102d + (3738.761430108d * T))) + (7.501E-8d * Math.cos(5.46498630412d + (1751.539531416d * T))) + (6.497E-8d * Math.cos(5.47773072872d + (1592.5960136328d * T))) + (6.311E-8d * Math.cos(2.34104793674d + (3097.88382272579d * T)));
    }

    private static double MarsL3(double T) {
        return 0.0d + (1.482423E-5d * Math.cos(0.44434694876d + (3340.6124266998d * T))) + (6.62095E-6d * Math.cos(0.88469178686d + (6681.2248533996d * T))) + (1.88268E-6d * Math.cos(1.28799982497d + (10021.8372800994d * T))) + (4.1474E-7d * Math.cos(1.64850786997d + (13362.4497067992d * T))) + (2.2661E-7d * Math.cos(2.05267665262d + (155.4203994342d * T))) + (2.5994E-7d * Math.cos((0.0d * T) + 0.0d)) + (8.024E-8d * Math.cos(1.99858757687d + (16703.062133499d * T))) + (1.0454E-7d * Math.cos(1.58006906385d + (3.523118349d * T))) + (4.9E-8d * Math.cos(2.82452457966d + (242.728603974d * T))) + (3.782E-8d * Math.cos(2.01914272515d + (3344.1355450488d * T))) + (3.176E-8d * Math.cos(4.59144897927d + (3185.1920272656d * T))) + (3.134E-8d * Math.cos(0.65044714325d + (553.5694028424d * T)));
    }

    private static double MarsL4(double T) {
        return 0.0d + (1.13969E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (2.8725E-7d * Math.cos(5.63662412043d + (6681.2248533996d * T))) + (2.4447E-7d * Math.cos(5.13868481454d + (3340.6124266998d * T))) + (1.1187E-7d * Math.cos(6.03161074431d + (10021.8372800994d * T))) + (3.19E-8d * Math.cos(3.56267988299d + (155.4203994342d * T))) + (3.252E-8d * Math.cos(0.13228350651d + (13362.4497067992d * T))) + (7.87E-9d * Math.cos(0.49340783377d + (16703.062133499d * T))) + (7.76E-9d * Math.cos(1.31734531594d + (242.728603974d * T)));
    }

    private static double MarsL5(double T) {
        return 0.0d + (7.1E-9d * Math.cos(4.04089996521d + (6681.2248533996d * T))) + (8.68E-9d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double MarsB0(double T) {
        return 0.0d + (0.03197134986d * Math.cos(3.76832042432d + (3340.6124266998d * T))) + (0.00298033234d * Math.cos(4.10616996243d + (6681.2248533996d * T))) + (0.00289104742d * Math.cos((0.0d * T) + 0.0d)) + (3.1365538E-4d * Math.cos(4.44651052853d + (10021.8372800994d * T))) + (3.4841E-5d * Math.cos(4.78812547889d + (13362.4497067992d * T))) + (4.42999E-6d * Math.cos(5.65233015876d + (3337.0893083508d * T))) + (4.43401E-6d * Math.cos(5.02642620491d + (3344.1355450488d * T))) + (3.99109E-6d * Math.cos(5.130568147d + (16703.062133499d * T))) + (2.92506E-6d * Math.cos(3.79290644595d + (2281.2304965106d * T))) + (1.81982E-6d * Math.cos(6.13648011704d + (6151.533888305d * T))) + (1.63159E-6d * Math.cos(4.26399626634d + (529.6909650946d * T))) + (1.59678E-6d * Math.cos(2.23194610246d + (1059.3819301892d * T))) + (1.39323E-6d * Math.cos(2.41796344238d + (8962.4553499102d * T))) + (1.49297E-6d * Math.cos(2.16501209917d + (5621.8429232104d * T))) + (1.42686E-6d * Math.cos(1.1821501611d + (3340.5951730476d * T))) + (1.42685E-6d * Math.cos(3.2129218082d + (3340.629680352d * T)));
    }

    private static double MarsB1(double T) {
        return 0.0d + (0.00350068845d * Math.cos(5.36847836211d + (3340.6124266998d * T))) + (1.411603E-4d * Math.cos(3.14159265359d + (0.0d * T))) + (9.670755E-5d * Math.cos(5.47877786506d + (6681.2248533996d * T))) + (1.471918E-5d * Math.cos(3.20205766795d + (10021.8372800994d * T))) + (4.25864E-6d * Math.cos(3.40843812875d + (13362.4497067992d * T))) + (1.02039E-6d * Math.cos(0.77617286189d + (3337.0893083508d * T))) + (7.8848E-7d * Math.cos(3.71768293865d + (16703.062133499d * T))) + (2.6171E-7d * Math.cos(2.48293558065d + (2281.2304965106d * T))) + (3.2708E-7d * Math.cos(3.45803723682d + (5621.8429232104d * T)));
    }

    private static double MarsB2(double T) {
        return 0.0d + (1.672669E-4d * Math.cos(0.60221392419d + (3340.6124266998d * T))) + (4.986799E-5d * Math.cos(3.14159265359d + (0.0d * T))) + (3.02141E-6d * Math.cos(5.55871276021d + (6681.2248533996d * T))) + (2.5767E-7d * Math.cos(1.89662673499d + (13362.4497067992d * T))) + (2.1452E-7d * Math.cos(0.91749968618d + (10021.8372800994d * T))) + (1.182E-7d * Math.cos(2.242407387d + (3337.0893083508d * T))) + (7.985E-8d * Math.cos(2.24892866611d + (16703.062133499d * T)));
    }

    private static double MarsB3(double T) {
        return 0.0d + (6.06506E-6d * Math.cos(1.98050633529d + (3340.6124266998d * T))) + (4.2611E-7d * Math.cos((0.0d * T) + 0.0d)) + (1.3652E-7d * Math.cos(1.795882288d + (6681.2248533996d * T))) + (2.73E-8d * Math.cos(3.45377082121d + (10021.8372800994d * T)));
    }

    private static double MarsB4(double T) {
        return 0.0d + (1.1334E-7d * Math.cos(3.45724352586d + (3340.6124266998d * T))) + (1.3369E-7d * Math.cos((0.0d * T) + 0.0d)) + (7.44E-9d * Math.cos(0.50445805257d + (6681.2248533996d * T)));
    }

    private static double MarsR0(double T) {
        return 0.0d + (1.53033488276d * Math.cos((0.0d * T) + 0.0d)) + (0.14184953153d * Math.cos(3.47971283519d + (3340.6124266998d * T))) + (0.00660776357d * Math.cos(3.81783442097d + (6681.2248533996d * T))) + (4.6179117E-4d * Math.cos(4.15595316284d + (10021.8372800994d * T))) + (8.109738E-5d * Math.cos(5.55958460165d + (2810.9214616052d * T))) + (7.485315E-5d * Math.cos(1.77238998069d + (5621.8429232104d * T))) + (5.523193E-5d * Math.cos(1.3643631888d + (2281.2304965106d * T))) + (3.82516E-5d * Math.cos(4.49407182408d + (13362.4497067992d * T))) + (2.306539E-5d * Math.cos(0.09081742493d + (2544.3144198834d * T))) + (1.999399E-5d * Math.cos(5.36059605227d + (3337.0893083508d * T))) + (2.484385E-5d * Math.cos(4.92545577893d + (2942.4634232916d * T))) + (1.960198E-5d * Math.cos(4.74249386323d + (3344.1355450488d * T))) + (1.167115E-5d * Math.cos(2.11261501155d + (5092.1519581158d * T))) + (1.102828E-5d * Math.cos(5.0090826416d + (398.1490034082d * T))) + (8.99077E-6d * Math.cos(4.40790433994d + (529.6909650946d * T))) + (9.92252E-6d * Math.cos(5.83862401067d + (6151.533888305d * T))) + (8.07348E-6d * Math.cos(2.10216647104d + (1059.3819301892d * T))) + (7.9791E-6d * Math.cos(3.44839026172d + (796.2980068164d * T))) + (7.4098E-6d * Math.cos(1.49906336892d + (2146.1654164752d * T))) + (6.9234E-6d * Math.cos(2.13378814785d + (8962.4553499102d * T))) + (6.33144E-6d * Math.cos(0.89353285018d + (3340.5951730476d * T))) + (7.25583E-6d * Math.cos(1.24516913473d + (8432.7643848156d * T))) + (6.3314E-6d * Math.cos(2.92430448169d + (3340.629680352d * T))) + (5.74352E-6d * Math.cos(0.82896196337d + (2914.0142358238d * T))) + (5.26187E-6d * Math.cos(5.38292276228d + (3738.761430108d * T))) + (6.29976E-6d * Math.cos(1.28738135858d + (1751.539531416d * T))) + (4.72776E-6d * Math.cos(5.19850457873d + (3127.3133312618d * T))) + (3.48095E-6d * Math.cos(4.83219198908d + (16703.062133499d * T))) + (2.83702E-6d * Math.cos(2.90692294913d + (3532.0606928114d * T))) + (2.79552E-6d * Math.cos(5.25749247548d + (6283.0758499914d * T))) + (2.33827E-6d * Math.cos(5.10546492529d + (5486.777843175d * T))) + (2.19428E-6d * Math.cos(5.58340248784d + (191.4482661116d * T))) + (2.69891E-6d * Math.cos(3.76394728622d + (5884.9268465832d * T))) + (2.08333E-6d * Math.cos(5.25476080773d + (3340.545116397d * T))) + (2.75224E-6d * Math.cos(2.90818883832d + (1748.016413067d * T))) + (2.75501E-6d * Math.cos(1.21767967781d + (6254.6266625236d * T))) + (2.39133E-6d * Math.cos(2.03669896238d + (1194.4470102246d * T))) + (2.2319E-6d * Math.cos(4.19861593779d + (3149.1641605882d * T))) + (1.82686E-6d * Math.cos(5.08062683355d + (6684.7479717486d * T))) + (1.86213E-6d * Math.cos(5.69871555748d + (6677.7017350506d * T))) + (1.75995E-6d * Math.cos(5.95341786369d + (3870.3033917944d * T))) + (1.78613E-6d * Math.cos(4.18423025538d + (3333.498879699d * T))) + (2.08336E-6d * Math.cos(4.84626442122d + (3340.6797370026d * T))) + (2.28128E-6d * Math.cos(3.2552902062d + (6872.6731195112d * T))) + (1.44286E-6d * Math.cos(0.21296012258d + (5088.6288397668d * T))) + (1.63534E-6d * Math.cos(3.79889068111d + (4136.9104335162d * T)));
    }

    private static double MarsR1(double T) {
        return 0.0d + (0.0110743334d * Math.cos(2.0325052495d + (3340.6124266998d * T))) + (0.00103175886d * Math.cos(2.37071845682d + (6681.2248533996d * T))) + (1.28772E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.081588E-4d * Math.cos(2.70888093803d + (10021.8372800994d * T))) + (1.19455E-5d * Math.cos(3.04702182503d + (13362.4497067992d * T))) + (4.38579E-6d * Math.cos(2.88835072628d + (2281.2304965106d * T))) + (3.95698E-6d * Math.cos(3.42324611291d + (3344.1355450488d * T))) + (1.82572E-6d * Math.cos(1.58428644001d + (2544.3144198834d * T))) + (1.3585E-6d * Math.cos(3.38507017993d + (16703.062133499d * T))) + (1.28204E-6d * Math.cos(0.6299122057d + (1059.3819301892d * T))) + (1.27068E-6d * Math.cos(1.9538977574d + (796.2980068164d * T))) + (1.18443E-6d * Math.cos(2.99761345074d + (2146.1654164752d * T))) + (1.28362E-6d * Math.cos(6.04343360441d + (3337.0893083508d * T))) + (8.7537E-7d * Math.cos(3.42052758979d + (398.1490034082d * T))) + (8.3026E-7d * Math.cos(3.85574986653d + (3738.761430108d * T))) + (7.5598E-7d * Math.cos(4.45101839349d + (6151.533888305d * T))) + (7.1999E-7d * Math.cos(2.7644218068d + (529.6909650946d * T))) + (6.6542E-7d * Math.cos(2.54892602695d + (1751.539531416d * T))) + (5.4314E-7d * Math.cos(0.67750943459d + (8962.4553499102d * T))) + (5.1035E-7d * Math.cos(3.72585409207d + (6684.7479717486d * T))) + (6.643E-7d * Math.cos(4.40597549957d + (1748.016413067d * T))) + (4.7863E-7d * Math.cos(2.28527896843d + (2914.0142358238d * T))) + (4.9428E-7d * Math.cos(5.72959428364d + (3340.5951730476d * T))) + (4.9424E-7d * Math.cos(1.47717922226d + (3340.629680352d * T))) + (5.7518E-7d * Math.cos(0.54354327916d + (1194.4470102246d * T))) + (4.8318E-7d * Math.cos(2.58061691301d + (3149.1641605882d * T))) + (3.6384E-7d * Math.cos(6.02728752344d + (3185.1920272656d * T))) + (3.7176E-7d * Math.cos(5.81439911546d + (1349.8674096588d * T))) + (3.6036E-7d * Math.cos(5.89508336048d + (3333.498879699d * T))) + (3.1115E-7d * Math.cos(0.9783250696d + (191.4482661116d * T))) + (3.8953E-7d * Math.cos(2.31900090554d + (4136.9104335162d * T)));
    }

    private static double MarsR2(double T) {
        return 0.0d + (4.4242247E-4d * Math.cos(0.47930603943d + (3340.6124266998d * T))) + (8.138042E-5d * Math.cos(0.86998398093d + (6681.2248533996d * T))) + (1.274915E-5d * Math.cos(1.22594050809d + (10021.8372800994d * T))) + (1.87387E-6d * Math.cos(1.57298991982d + (13362.4497067992d * T))) + (4.0744E-7d * Math.cos(1.9708017506d + (3344.1355450488d * T))) + (5.2396E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (2.6616E-7d * Math.cos(1.91665615762d + (16703.062133499d * T))) + (1.7825E-7d * Math.cos(4.43499505333d + (2281.2304965106d * T))) + (1.1713E-7d * Math.cos(4.5251045373d + (3185.1920272656d * T))) + (1.0209E-7d * Math.cos(5.39143469548d + (1059.3819301892d * T))) + (9.95E-8d * Math.cos(0.41870577185d + (796.2980068164d * T))) + (9.237E-8d * Math.cos(4.53579272961d + (2146.1654164752d * T)));
    }

    private static double MarsR3(double T) {
        return 0.0d + (1.113107E-5d * Math.cos(5.14987350142d + (3340.6124266998d * T))) + (4.24446E-6d * Math.cos(5.61343766478d + (6681.2248533996d * T))) + (1.00044E-6d * Math.cos(5.99726827028d + (10021.8372800994d * T))) + (1.9606E-7d * Math.cos(0.07633062094d + (13362.4497067992d * T))) + (3.477E-8d * Math.cos(0.42951907576d + (16703.062133499d * T))) + (4.693E-8d * Math.cos(3.14159265359d + (0.0d * T))) + (2.869E-8d * Math.cos(0.44711842697d + (3344.1355450488d * T)));
    }

    private static double MarsR4(double T) {
        return 0.0d + (1.9552E-7d * Math.cos(3.58211650473d + (3340.6124266998d * T))) + (1.6323E-7d * Math.cos(4.05116076923d + (6681.2248533996d * T))) + (5.848E-8d * Math.cos(4.46383962094d + (10021.8372800994d * T))) + (1.532E-8d * Math.cos(4.84374321619d + (13362.4497067992d * T)));
    }

    private static double JupiterL0(double T) {
        return 0.0d + (0.59954691495d * Math.cos((0.0d * T) + 0.0d)) + (0.09695898711d * Math.cos(5.06191793105d + (529.6909650946d * T))) + (0.00573610145d * Math.cos(1.44406205976d + (7.1135470008d * T))) + (0.0030638918d * Math.cos(5.41734729976d + (1059.3819301892d * T))) + (9.717828E-4d * Math.cos(4.14264708819d + (632.7837393132d * T))) + (7.2903096E-4d * Math.cos(3.64042909255d + (522.5774180938d * T))) + (6.4263986E-4d * Math.cos(3.41145185203d + (103.0927742186d * T))) + (3.9806051E-4d * Math.cos(2.29376744855d + (419.4846438752d * T))) + (3.885778E-4d * Math.cos(1.2723172486d + (316.3918696566d * T))) + (2.7964622E-4d * Math.cos(1.78454589485d + (536.8045120954d * T))) + (1.3589738E-4d * Math.cos(5.7748103159d + (1589.0728952838d * T))) + (8.246362E-5d * Math.cos(3.58227961655d + (206.1855484372d * T))) + (8.768686E-5d * Math.cos(3.63000324417d + (949.1756089698d * T))) + (7.368057E-5d * Math.cos(5.08101125612d + (735.8765135318d * T))) + (6.263171E-5d * Math.cos(0.02497643742d + (213.299095438d * T))) + (6.11405E-5d * Math.cos(4.51319531666d + (1162.4747044078d * T))) + (4.905419E-5d * Math.cos(1.32084631684d + (110.2063212194d * T))) + (5.305283E-5d * Math.cos(1.30671236848d + (14.2270940016d * T))) + (5.305457E-5d * Math.cos(4.18625053495d + (1052.2683831884d * T))) + (4.647249E-5d * Math.cos(4.69958109497d + (3.9321532631d * T))) + (3.045009E-5d * Math.cos(4.31675960318d + (426.598190876d * T))) + (2.610001E-5d * Math.cos(1.5666759485d + (846.0828347512d * T))) + (2.028191E-5d * Math.cos(1.06376547379d + (3.1813937377d * T))) + (1.764768E-5d * Math.cos(2.14148077766d + (1066.49547719d * T))) + (1.722983E-5d * Math.cos(3.88036008872d + (1265.5674786264d * T))) + (1.920959E-5d * Math.cos(0.97168928755d + (639.897286314d * T))) + (1.633217E-5d * Math.cos(3.58201089758d + (515.463871093d * T))) + (1.431997E-5d * Math.cos(4.29683690269d + (625.6701923124d * T))) + (9.73278E-6d * Math.cos(4.09764957065d + (95.9792272178d * T))) + (8.84439E-6d * Math.cos(2.43701426123d + (412.3710968744d * T))) + (7.32875E-6d * Math.cos(6.08534113239d + (838.9692877504d * T))) + (7.31072E-6d * Math.cos(3.80591233956d + (1581.959348283d * T))) + (6.91928E-6d * Math.cos(6.13368222939d + (2118.7638603784d * T))) + (7.0919E-6d * Math.cos(1.29272573658d + (742.9900605326d * T))) + (6.14464E-6d * Math.cos(4.10853496756d + (1478.8665740644d * T))) + (4.95224E-6d * Math.cos(3.75567461379d + (323.5054166574d * T))) + (5.81902E-6d * Math.cos(4.53967717552d + (309.2783226558d * T))) + (3.75657E-6d * Math.cos(4.70299124833d + (1368.660252845d * T))) + (3.89864E-6d * Math.cos(4.89716105852d + (1692.1656695024d * T))) + (3.41006E-6d * Math.cos(5.71452525783d + (533.6231183577d * T))) + (3.30458E-6d * Math.cos(4.74049819491d + (0.0481841098d * T))) + (4.40854E-6d * Math.cos(2.95818460943d + (454.9093665273d * T))) + (4.17266E-6d * Math.cos(1.03554430161d + (2.4476805548d * T))) + (2.4417E-6d * Math.cos(5.220208789d + (728.762966531d * T))) + (2.6154E-6d * Math.cos(1.87652461032d + (0.9632078465d * T))) + (2.56568E-6d * Math.cos(3.72410724159d + (199.0720014364d * T))) + (2.61009E-6d * Math.cos(0.82047246448d + (380.12776796d * T))) + (2.20382E-6d * Math.cos(1.65115015995d + (543.9180590962d * T))) + (2.01996E-6d * Math.cos(1.80684574186d + (1375.7737998458d * T))) + (2.07327E-6d * Math.cos(1.85461666594d + (525.7588118315d * T))) + (1.97046E-6d * Math.cos(5.29252149016d + (1155.361157407d * T))) + (2.35141E-6d * Math.cos(1.22693908124d + (909.8187330546d * T))) + (1.74809E-6d * Math.cos(5.90973505276d + (956.2891559706d * T))) + (1.49368E-6d * Math.cos(4.37745104275d + (1685.0521225016d * T))) + (1.75184E-6d * Math.cos(3.22634903433d + (1898.3512179396d * T))) + (1.75191E-6d * Math.cos(3.72966554761d + (942.062061969d * T))) + (1.57909E-6d * Math.cos(4.36483921766d + (1795.258443721d * T))) + (1.37871E-6d * Math.cos(1.31797920785d + (1169.5882514086d * T))) + (1.17495E-6d * Math.cos(2.5002214089d + (1596.1864422846d * T))) + (1.50502E-6d * Math.cos(3.90625022622d + (74.7815985673d * T))) + (1.16757E-6d * Math.cos(3.38920921041d + (0.5212648618d * T))) + (1.05895E-6d * Math.cos(4.55439798236d + (526.5095713569d * T)));
    }

    private static double JupiterL1(double T) {
        return 0.0d + (529.93480757497d * Math.cos((0.0d * T) + 0.0d)) + (0.00489741194d * Math.cos(4.22066689928d + (529.6909650946d * T))) + (0.00228918538d * Math.cos(6.02647464016d + (7.1135470008d * T))) + (2.765538E-4d * Math.cos(4.57265956824d + (1059.3819301892d * T))) + (2.0720943E-4d * Math.cos(5.45938936295d + (522.5774180938d * T))) + (1.2105732E-4d * Math.cos(0.16985765041d + (536.8045120954d * T))) + (6.068051E-5d * Math.cos(4.42419502005d + (103.0927742186d * T))) + (5.433924E-5d * Math.cos(3.98478382565d + (419.4846438752d * T))) + (4.237795E-5d * Math.cos(5.89009351271d + (14.2270940016d * T))) + (2.211854E-5d * Math.cos(5.26771446618d + (206.1855484372d * T))) + (1.295769E-5d * Math.cos(5.55132765087d + (3.1813937377d * T))) + (1.745919E-5d * Math.cos(4.92669378486d + (1589.0728952838d * T))) + (1.163411E-5d * Math.cos(0.51450895328d + (3.9321532631d * T))) + (1.007216E-5d * Math.cos(0.46478398551d + (735.8765135318d * T))) + (1.173129E-5d * Math.cos(5.8564730435d + (1052.2683831884d * T))) + (8.47678E-6d * Math.cos(5.7580585045d + (110.2063212194d * T))) + (8.27329E-6d * Math.cos(4.80312015734d + (213.299095438d * T))) + (1.003574E-5d * Math.cos(3.15040301822d + (426.598190876d * T))) + (1.098735E-5d * Math.cos(5.30704981594d + (515.463871093d * T))) + (8.16397E-6d * Math.cos(0.58643054886d + (1066.49547719d * T))) + (7.25447E-6d * Math.cos(5.51827471473d + (639.897286314d * T))) + (5.67845E-6d * Math.cos(5.98867049451d + (625.6701923124d * T))) + (4.74181E-6d * Math.cos(4.13245269168d + (412.3710968744d * T))) + (4.1293E-6d * Math.cos(5.73652891261d + (95.9792272178d * T))) + (3.35817E-6d * Math.cos(3.73248749046d + (1162.4747044078d * T))) + (3.45249E-6d * Math.cos(4.2415956541d + (632.7837393132d * T))) + (2.34066E-6d * Math.cos(6.24302226646d + (309.2783226558d * T))) + (1.94784E-6d * Math.cos(2.21879010911d + (323.5054166574d * T))) + (2.3434E-6d * Math.cos(4.03469970332d + (949.1756089698d * T))) + (1.83938E-6d * Math.cos(6.27963588822d + (543.9180590962d * T))) + (1.98525E-6d * Math.cos(1.50458442825d + (838.9692877504d * T))) + (1.86899E-6d * Math.cos(6.08620565908d + (742.9900605326d * T))) + (1.7138E-6d * Math.cos(5.41655983845d + (199.0720014364d * T))) + (1.30771E-6d * Math.cos(0.62643377351d + (728.762966531d * T))) + (1.07575E-6d * Math.cos(4.49282760117d + (956.2891559706d * T))) + (1.15393E-6d * Math.cos(0.68019050174d + (846.0828347512d * T))) + (1.15047E-6d * Math.cos(5.28641699144d + (2118.7638603784d * T))) + (6.6824E-7d * Math.cos(5.73365126533d + (21.3406410024d * T))) + (6.9618E-7d * Math.cos(5.97263450278d + (532.8723588323d * T))) + (6.485E-7d * Math.cos(6.08803490288d + (1581.959348283d * T))) + (7.9686E-7d * Math.cos(5.82412400273d + (1045.1548361876d * T))) + (5.7939E-7d * Math.cos(0.99453087342d + (1596.1864422846d * T))) + (6.5635E-7d * Math.cos(0.1292419143d + (526.5095713569d * T))) + (5.8509E-7d * Math.cos(0.58626971028d + (1155.361157407d * T))) + (5.66E-7d * Math.cos(1.41198438841d + (533.6231183577d * T))) + (7.1643E-7d * Math.cos(5.34162650321d + (942.062061969d * T))) + (5.7368E-7d * Math.cos(5.96851304799d + (1169.5882514086d * T))) + (5.4935E-7d * Math.cos(5.42806383723d + (10.2949407385d * T))) + (5.2016E-7d * Math.cos(0.22981299129d + (1368.660252845d * T))) + (5.2309E-7d * Math.cos(5.72661448388d + (117.3198682202d * T))) + (5.0418E-7d * Math.cos(6.08075147811d + (525.7588118315d * T))) + (4.7418E-7d * Math.cos(3.62611843241d + (1478.8665740644d * T))) + (3.9888E-7d * Math.cos(4.161580136d + (1692.1656695024d * T))) + (4.6678E-7d * Math.cos(0.51144073175d + (1265.5674786264d * T))) + (3.2827E-7d * Math.cos(5.03596689455d + (220.4126424388d * T))) + (3.3558E-7d * Math.cos(0.09913904872d + (302.164775655d * T))) + (2.9379E-7d * Math.cos(3.35927241533d + (4.665866446d * T))) + (2.9307E-7d * Math.cos(0.75907909735d + (88.865680217d * T))) + (3.2449E-7d * Math.cos(5.37492530697d + (508.3503240922d * T))) + (2.9483E-7d * Math.cos(5.42208897099d + (1272.6810256272d * T))) + (2.1802E-7d * Math.cos(6.1505405407d + (1685.0521225016d * T))) + (2.5195E-7d * Math.cos(1.60723063387d + (831.8557407496d * T)));
    }

    private static double JupiterL2(double T) {
        return 0.0d + (4.7233598E-4d * Math.cos(4.32148323554d + (7.1135470008d * T))) + (3.0629053E-4d * Math.cos(2.93021440216d + (529.6909650946d * T))) + (3.896555E-4d * Math.cos((0.0d * T) + 0.0d)) + (3.189317E-5d * Math.cos(1.05504615595d + (522.5774180938d * T))) + (2.723358E-5d * Math.cos(3.41411526638d + (1059.3819301892d * T))) + (2.729292E-5d * Math.cos(4.84545481351d + (536.8045120954d * T))) + (1.721069E-5d * Math.cos(4.18734385158d + (14.2270940016d * T))) + (3.83258E-6d * Math.cos(5.76790714387d + (419.4846438752d * T))) + (3.67498E-6d * Math.cos(6.05509120409d + (103.0927742186d * T))) + (3.77524E-6d * Math.cos(0.76048964872d + (515.463871093d * T))) + (3.37386E-6d * Math.cos(3.78644384244d + (3.1813937377d * T))) + (3.082E-6d * Math.cos(0.69356654052d + (206.1855484372d * T))) + (2.18408E-6d * Math.cos(3.81389191353d + (1589.0728952838d * T))) + (1.98883E-6d * Math.cos(5.33996443444d + (1066.49547719d * T))) + (1.97445E-6d * Math.cos(2.48356402053d + (3.9321532631d * T))) + (1.4623E-6d * Math.cos(3.81373196838d + (639.897286314d * T))) + (1.55862E-6d * Math.cos(1.40642426467d + (1052.2683831884d * T))) + (1.2957E-6d * Math.cos(5.83738872525d + (412.3710968744d * T))) + (1.41932E-6d * Math.cos(1.63435169016d + (426.598190876d * T))) + (1.17327E-6d * Math.cos(1.41435462588d + (625.6701923124d * T))) + (9.6733E-7d * Math.cos(4.03383427887d + (110.2063212194d * T))) + (9.0823E-7d * Math.cos(1.10630629042d + (95.9792272178d * T))) + (7.8769E-7d * Math.cos(4.63726131329d + (543.9180590962d * T))) + (7.2392E-7d * Math.cos(2.21716670026d + (735.8765135318d * T))) + (8.7292E-7d * Math.cos(2.52235174825d + (632.7837393132d * T))) + (5.691E-7d * Math.cos(3.12292059854d + (213.299095438d * T))) + (4.8622E-7d * Math.cos(1.67283791618d + (309.2783226558d * T))) + (5.8475E-7d * Math.cos(0.83216317444d + (199.0720014364d * T))) + (4.015E-7d * Math.cos(4.0248544474d + (21.3406410024d * T))) + (3.9784E-7d * Math.cos(0.62416945827d + (323.5054166574d * T))) + (3.5718E-7d * Math.cos(2.32581247002d + (728.762966531d * T))) + (2.562E-7d * Math.cos(2.51240623862d + (1162.4747044078d * T))) + (2.9255E-7d * Math.cos(3.60838327799d + (10.2949407385d * T))) + (2.3591E-7d * Math.cos(3.00532139306d + (956.2891559706d * T))) + (2.7814E-7d * Math.cos(3.23992013743d + (838.9692877504d * T))) + (2.5993E-7d * Math.cos(4.5011829829d + (742.9900605326d * T))) + (2.5194E-7d * Math.cos(1.21868110687d + (1045.1548361876d * T))) + (1.9458E-7d * Math.cos(4.29028644674d + (532.8723588323d * T))) + (1.766E-7d * Math.cos(0.8095394156d + (508.3503240922d * T))) + (1.5355E-7d * Math.cos(5.81037986941d + (1596.1864422846d * T))) + (1.7058E-7d * Math.cos(4.20001977723d + (2118.7638603784d * T))) + (1.704E-7d * Math.cos(1.8340214664d + (526.5095713569d * T))) + (1.4661E-7d * Math.cos(3.99989622586d + (117.3198682202d * T))) + (1.3639E-7d * Math.cos(1.80336677963d + (302.164775655d * T))) + (1.323E-7d * Math.cos(2.51856643603d + (88.865680217d * T))) + (1.2756E-7d * Math.cos(4.36856232414d + (1169.5882514086d * T))) + (1.5292E-7d * Math.cos(0.68174165476d + (942.062061969d * T))) + (1.0986E-7d * Math.cos(4.43586634639d + (525.7588118315d * T))) + (1.392E-7d * Math.cos(5.95169568482d + (316.3918696566d * T))) + (9.437E-8d * Math.cos(2.17684563456d + (1155.361157407d * T))) + (8.812E-8d * Math.cos(3.29452783338d + (220.4126424388d * T))) + (7.823E-8d * Math.cos(5.75672228354d + (846.0828347512d * T))) + (7.549E-8d * Math.cos(2.70955516779d + (533.6231183577d * T))) + (9.681E-8d * Math.cos(1.71563161051d + (1581.959348283d * T))) + (8.69E-8d * Math.cos(3.31924493607d + (831.8557407496d * T))) + (6.285E-8d * Math.cos(0.49939863541d + (949.1756089698d * T))) + (6.685E-8d * Math.cos(2.17560093281d + (1265.5674786264d * T)));
    }

    private static double JupiterL3(double T) {
        return 0.0d + (6.501665E-5d * Math.cos(2.59862880482d + (7.1135470008d * T))) + (1.356524E-5d * Math.cos(1.34635886411d + (529.6909650946d * T))) + (4.70716E-6d * Math.cos(2.47503977883d + (14.2270940016d * T))) + (4.1696E-6d * Math.cos(3.24451243214d + (536.8045120954d * T))) + (3.52851E-6d * Math.cos(2.97360159003d + (522.5774180938d * T))) + (1.5488E-6d * Math.cos(2.07565585817d + (1059.3819301892d * T))) + (8.6771E-7d * Math.cos(2.51431584316d + (515.463871093d * T))) + (3.3538E-7d * Math.cos(3.82633794497d + (1066.49547719d * T))) + (4.4378E-7d * Math.cos((0.0d * T) + 0.0d)) + (2.2644E-7d * Math.cos(2.98231326774d + (543.9180590962d * T))) + (2.3737E-7d * Math.cos(1.27667172313d + (412.3710968744d * T))) + (2.8457E-7d * Math.cos(2.44754756058d + (206.1855484372d * T))) + (1.9798E-7d * Math.cos(2.10099934005d + (639.897286314d * T))) + (1.974E-7d * Math.cos(1.40255938973d + (419.4846438752d * T))) + (1.8768E-7d * Math.cos(1.593684035d + (103.0927742186d * T))) + (1.7033E-7d * Math.cos(2.30214681202d + (21.3406410024d * T))) + (1.6774E-7d * Math.cos(2.59821460673d + (1589.0728952838d * T))) + (1.6214E-7d * Math.cos(3.14521117299d + (625.6701923124d * T))) + (1.6055E-7d * Math.cos(3.36030126297d + (1052.2683831884d * T))) + (1.3392E-7d * Math.cos(2.75973892202d + (95.9792272178d * T))) + (1.3234E-7d * Math.cos(2.5386224434d + (199.0720014364d * T))) + (1.2611E-7d * Math.cos(6.265781104d + (426.598190876d * T))) + (8.637E-8d * Math.cos(2.26563256289d + (110.2063212194d * T))) + (6.725E-8d * Math.cos(3.42566433316d + (309.2783226558d * T))) + (8.701E-8d * Math.cos(1.76334960737d + (10.2949407385d * T))) + (6.527E-8d * Math.cos(4.03869562907d + (728.762966531d * T))) + (5.368E-8d * Math.cos(5.25196153539d + (323.5054166574d * T))) + (5.675E-8d * Math.cos(2.52096417685d + (508.3503240922d * T))) + (5.399E-8d * Math.cos(2.91184687105d + (1045.1548361876d * T))) + (3.996E-8d * Math.cos(4.30290261177d + (88.865680217d * T))) + (3.857E-8d * Math.cos(3.52381361552d + (302.164775655d * T))) + (3.774E-8d * Math.cos(4.09125315146d + (735.8765135318d * T))) + (3.269E-8d * Math.cos(1.43175991274d + (956.2891559706d * T))) + (2.783E-8d * Math.cos(4.3581750767d + (1596.1864422846d * T))) + (2.661E-8d * Math.cos(1.25276590759d + (213.299095438d * T))) + (2.553E-8d * Math.cos(2.23785673285d + (117.3198682202d * T))) + (2.371E-8d * Math.cos(2.89662409244d + (742.9900605326d * T))) + (2.656E-8d * Math.cos(5.01505839848d + (838.9692877504d * T))) + (1.948E-8d * Math.cos(2.77248294666d + (1169.5882514086d * T))) + (2.279E-8d * Math.cos(2.3558187123d + (942.062061969d * T)));
    }

    private static double JupiterL4(double T) {
        return 0.0d + (6.69483E-6d * Math.cos(0.8528242109d + (7.1135470008d * T))) + (9.9961E-7d * Math.cos(0.74258947751d + (14.2270940016d * T))) + (1.14019E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (5.0024E-7d * Math.cos(1.65346208248d + (536.8045120954d * T))) + (4.3585E-7d * Math.cos(5.82026386621d + (529.6909650946d * T))) + (3.1813E-7d * Math.cos(4.8582998665d + (522.5774180938d * T))) + (1.4742E-7d * Math.cos(4.29061635784d + (515.463871093d * T))) + (8.899E-8d * Math.cos(0.71478520741d + (1059.3819301892d * T))) + (4.957E-8d * Math.cos(1.29502259434d + (543.9180590962d * T))) + (4.484E-8d * Math.cos(2.31715516627d + (1066.49547719d * T))) + (4.251E-8d * Math.cos(0.48326797501d + (21.3406410024d * T))) + (3.1E-8d * Math.cos(3.00245542678d + (412.3710968744d * T))) + (2.055E-8d * Math.cos(0.39858940218d + (639.897286314d * T))) + (1.762E-8d * Math.cos(4.90536207307d + (625.6701923124d * T))) + (1.902E-8d * Math.cos(4.25925620271d + (199.0720014364d * T))) + (1.695E-8d * Math.cos(4.26147580803d + (206.1855484372d * T))) + (1.375E-8d * Math.cos(5.25546955667d + (1052.2683831884d * T))) + (1.203E-8d * Math.cos(4.71614633845d + (95.9792272178d * T))) + (1.086E-8d * Math.cos(1.28604571172d + (1589.0728952838d * T)));
    }

    private static double JupiterL5(double T) {
        return 0.0d + (4.9577E-7d * Math.cos(5.25658966184d + (7.1135470008d * T))) + (1.5761E-7d * Math.cos(5.25126837478d + (14.2270940016d * T))) + (4.343E-8d * Math.cos(0.01461869263d + (536.8045120954d * T))) + (1.526E-8d * Math.cos(1.09739911439d + (522.5774180938d * T))) + (7.28E-9d * Math.cos(5.85949047619d + (543.9180590962d * T)));
    }

    private static double JupiterB0(double T) {
        return 0.0d + (0.02268615703d * Math.cos(3.55852606718d + (529.6909650946d * T))) + (0.00109971634d * Math.cos(3.90809347389d + (1059.3819301892d * T))) + (0.00110090358d * Math.cos((0.0d * T) + 0.0d)) + (8.101427E-5d * Math.cos(3.60509573368d + (522.5774180938d * T))) + (6.043996E-5d * Math.cos(4.25883108794d + (1589.0728952838d * T))) + (6.437782E-5d * Math.cos(0.30627121409d + (536.8045120954d * T))) + (1.10688E-5d * Math.cos(2.98534421928d + (1162.4747044078d * T))) + (9.41651E-6d * Math.cos(2.93619072405d + (1052.2683831884d * T))) + (8.94088E-6d * Math.cos(1.75447429921d + (7.1135470008d * T))) + (7.6728E-6d * Math.cos(2.1547359406d + (632.7837393132d * T))) + (9.44328E-6d * Math.cos(1.67522288396d + (426.598190876d * T))) + (6.8422E-6d * Math.cos(3.67808770098d + (213.299095438d * T))) + (6.29223E-6d * Math.cos(0.64343282328d + (1066.49547719d * T))) + (8.35861E-6d * Math.cos(5.17881973234d + (103.0927742186d * T))) + (5.3167E-6d * Math.cos(2.70305954352d + (110.2063212194d * T))) + (5.58524E-6d * Math.cos(0.01354830508d + (846.0828347512d * T))) + (4.64449E-6d * Math.cos(1.17337249185d + (949.1756089698d * T))) + (4.31072E-6d * Math.cos(2.60825000494d + (419.4846438752d * T))) + (3.51433E-6d * Math.cos(4.61062990714d + (2118.7638603784d * T))) + (1.23148E-6d * Math.cos(3.34968181384d + (1692.1656695024d * T))) + (1.15038E-6d * Math.cos(5.04892295442d + (316.3918696566d * T))) + (1.3216E-6d * Math.cos(4.7781699067d + (742.9900605326d * T))) + (1.03402E-6d * Math.cos(2.31878999565d + (1478.8665740644d * T))) + (1.16379E-6d * Math.cos(1.38688232033d + (323.5054166574d * T))) + (1.0242E-6d * Math.cos(3.15293785436d + (1581.959348283d * T))) + (1.03762E-6d * Math.cos(3.7010383811d + (515.463871093d * T)));
    }

    private static double JupiterB1(double T) {
        return 0.0d + (0.00177351787d * Math.cos(5.70166488486d + (529.6909650946d * T))) + (3.230171E-5d * Math.cos(5.7794161934d + (1059.3819301892d * T))) + (3.081364E-5d * Math.cos(5.47464296527d + (522.5774180938d * T))) + (2.211914E-5d * Math.cos(4.73477480209d + (536.8045120954d * T))) + (1.694232E-5d * Math.cos(3.14159265359d + (0.0d * T))) + (3.46445E-6d * Math.cos(4.74595174109d + (1052.2683831884d * T))) + (2.34264E-6d * Math.cos(5.18856099929d + (1066.49547719d * T))) + (1.96154E-6d * Math.cos(6.18554286642d + (7.1135470008d * T))) + (1.50468E-6d * Math.cos(3.92721226087d + (1589.0728952838d * T))) + (1.14128E-6d * Math.cos(3.4389727183d + (632.7837393132d * T))) + (9.6667E-7d * Math.cos(2.9142630409d + (949.1756089698d * T))) + (7.6599E-7d * Math.cos(2.50522188662d + (103.0927742186d * T))) + (8.1671E-7d * Math.cos(5.07666097497d + (1162.4747044078d * T))) + (7.6572E-7d * Math.cos(0.61288981445d + (419.4846438752d * T))) + (7.3875E-7d * Math.cos(5.49958292155d + (515.463871093d * T))) + (4.9915E-7d * Math.cos(3.94799616572d + (735.8765135318d * T))) + (6.0544E-7d * Math.cos(5.44740084359d + (213.299095438d * T))) + (3.6561E-7d * Math.cos(4.69828392839d + (543.9180590962d * T))) + (4.6032E-7d * Math.cos(0.53850360901d + (110.2063212194d * T))) + (4.5123E-7d * Math.cos(1.89516645239d + (846.0828347512d * T))) + (3.6019E-7d * Math.cos(6.10952578764d + (316.3918696566d * T))) + (3.1975E-7d * Math.cos(4.92452714629d + (1581.959348283d * T)));
    }

    private static double JupiterB2(double T) {
        return 0.0d + (8.094051E-5d * Math.cos(1.46322843658d + (529.6909650946d * T))) + (7.42415E-6d * Math.cos(0.95691639003d + (522.5774180938d * T))) + (8.13244E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (3.98951E-6d * Math.cos(2.89888666447d + (536.8045120954d * T))) + (3.42226E-6d * Math.cos(1.44683789727d + (1059.3819301892d * T))) + (7.3948E-7d * Math.cos(0.40724675866d + (1052.2683831884d * T))) + (4.6151E-7d * Math.cos(3.48036895772d + (1066.49547719d * T))) + (2.9314E-7d * Math.cos(0.99088831805d + (515.463871093d * T))) + (2.9717E-7d * Math.cos(1.92504171329d + (1589.0728952838d * T))) + (2.2753E-7d * Math.cos(4.27124052435d + (7.1135470008d * T))) + (1.3916E-7d * Math.cos(2.92242387338d + (543.9180590962d * T))) + (1.2067E-7d * Math.cos(5.22168932482d + (632.7837393132d * T))) + (1.0703E-7d * Math.cos(4.88024222475d + (949.1756089698d * T))) + (6.078E-8d * Math.cos(6.21089108431d + (1045.1548361876d * T)));
    }

    private static double JupiterB3(double T) {
        return 0.0d + (2.51624E-6d * Math.cos(3.38087923084d + (529.6909650946d * T))) + (1.21738E-6d * Math.cos(2.733118372d + (522.5774180938d * T))) + (4.8694E-7d * Math.cos(1.03689996685d + (536.8045120954d * T))) + (1.0988E-7d * Math.cos(2.31463561347d + (1052.2683831884d * T))) + (8.067E-8d * Math.cos(2.76729757621d + (515.463871093d * T))) + (6.205E-8d * Math.cos(1.7811582737d + (1066.49547719d * T))) + (7.287E-8d * Math.cos(4.25268318975d + (1059.3819301892d * T))) + (3.627E-8d * Math.cos(1.13028917221d + (543.9180590962d * T))) + (2.798E-8d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double JupiterB4(double T) {
        return 0.0d + (1.505E-7d * Math.cos(4.52956999637d + (522.5774180938d * T))) + (5.37E-8d * Math.cos(4.47427159142d + (529.6909650946d * T))) + (4.456E-8d * Math.cos(5.43908581047d + (536.8045120954d * T))) + (3.422E-8d * Math.cos((0.0d * T) + 0.0d)) + (1.833E-8d * Math.cos(4.51807036227d + (515.463871093d * T))) + (1.322E-8d * Math.cos(4.20117611581d + (1052.2683831884d * T)));
    }

    private static double JupiterB5(double T) {
        return 0.0d + (1.445E-8d * Math.cos(0.09198554072d + (522.5774180938d * T)));
    }

    private static double JupiterR0(double T) {
        return 0.0d + (5.20887429471d * Math.cos((0.0d * T) + 0.0d)) + (0.2520932702d * Math.cos(3.49108640015d + (529.6909650946d * T))) + (0.00610599902d * Math.cos(3.84115365602d + (1059.3819301892d * T))) + (0.00282029465d * Math.cos(2.57419879933d + (632.7837393132d * T))) + (0.00187647391d * Math.cos(2.07590380082d + (522.5774180938d * T))) + (8.6792941E-4d * Math.cos(0.71001090609d + (419.4846438752d * T))) + (7.2062869E-4d * Math.cos(0.21465694745d + (536.8045120954d * T))) + (6.5517227E-4d * Math.cos(5.97995850843d + (316.3918696566d * T))) + (2.913462E-4d * Math.cos(1.6775924371d + (103.0927742186d * T))) + (3.0135275E-4d * Math.cos(2.16132058449d + (949.1756089698d * T))) + (2.3453209E-4d * Math.cos(3.54023147303d + (735.8765135318d * T))) + (2.228371E-4d * Math.cos(4.19362773546d + (1589.0728952838d * T))) + (2.394734E-4d * Math.cos(0.27457854894d + (7.1135470008d * T))) + (1.30326E-4d * Math.cos(2.96043055741d + (1162.4747044078d * T))) + (9.703346E-5d * Math.cos(1.90669572402d + (206.1855484372d * T))) + (1.2749004E-4d * Math.cos(2.71550102862d + (1052.2683831884d * T))) + (9.161431E-5d * Math.cos(4.41352618935d + (213.299095438d * T))) + (7.894539E-5d * Math.cos(2.47907551404d + (426.598190876d * T))) + (7.057978E-5d * Math.cos(2.18184753111d + (1265.5674786264d * T))) + (6.137755E-5d * Math.cos(6.26417542514d + (846.0828347512d * T))) + (5.477093E-5d * Math.cos(5.65729325169d + (639.897286314d * T))) + (3.502519E-5d * Math.cos(0.56531297394d + (1066.49547719d * T))) + (4.13689E-5d * Math.cos(2.72219979684d + (625.6701923124d * T))) + (4.170012E-5d * Math.cos(2.01605033912d + (515.463871093d * T))) + (2.499966E-5d * Math.cos(4.55182055941d + (838.9692877504d * T))) + (2.616955E-5d * Math.cos(2.00993967129d + (1581.959348283d * T))) + (1.911876E-5d * Math.cos(0.85621927419d + (412.3710968744d * T))) + (2.127644E-5d * Math.cos(6.1275146175d + (742.9900605326d * T))) + (1.610549E-5d * Math.cos(3.08867789275d + (1368.660252845d * T))) + (1.479484E-5d * Math.cos(2.68026191372d + (1478.8665740644d * T))) + (1.230708E-5d * Math.cos(1.89042979701d + (323.5054166574d * T))) + (1.21681E-5d * Math.cos(1.80171561024d + (110.2063212194d * T))) + (9.61072E-6d * Math.cos(4.54876989805d + (2118.7638603784d * T))) + (8.85708E-6d * Math.cos(4.14785948471d + (533.6231183577d * T))) + (7.767E-6d * Math.cos(3.6769695469d + (728.762966531d * T))) + (9.98579E-6d * Math.cos(2.8720894011d + (309.2783226558d * T))) + (1.014959E-5d * Math.cos(1.38673237666d + (454.9093665273d * T))) + (7.27162E-6d * Math.cos(3.98824686402d + (1155.361157407d * T))) + (6.55289E-6d * Math.cos(2.79065604219d + (1685.0521225016d * T))) + (8.21465E-6d * Math.cos(1.59342534396d + (1898.3512179396d * T))) + (6.20798E-6d * Math.cos(4.82284338962d + (956.2891559706d * T))) + (6.53981E-6d * Math.cos(3.38150775269d + (1692.1656695024d * T))) + (8.12036E-6d * Math.cos(5.94091899141d + (909.8187330546d * T))) + (5.6212E-6d * Math.cos(0.08095987241d + (543.9180590962d * T))) + (5.42221E-6d * Math.cos(0.28360266386d + (525.7588118315d * T))) + (4.57859E-6d * Math.cos(0.1272269451d + (1375.7737998458d * T))) + (6.14784E-6d * Math.cos(2.27624915604d + (942.062061969d * T)));
    }

    private static double JupiterR1(double T) {
        return 0.0d + (0.01271801596d * Math.cos(2.64937511122d + (529.6909650946d * T))) + (6.1661771E-4d * Math.cos(3.00076251018d + (1059.3819301892d * T))) + (5.3443592E-4d * Math.cos(3.89717644226d + (522.5774180938d * T))) + (3.1185167E-4d * Math.cos(4.88276663526d + (536.8045120954d * T))) + (4.1390257E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.184719E-4d * Math.cos(2.41329588176d + (419.4846438752d * T))) + (9.16636E-5d * Math.cos(4.75979408587d + (7.1135470008d * T))) + (3.175763E-5d * Math.cos(2.79297987071d + (103.0927742186d * T))) + (3.203446E-5d * Math.cos(5.21083285476d + (735.8765135318d * T))) + (3.403605E-5d * Math.cos(3.34688537997d + (1589.0728952838d * T))) + (2.600003E-5d * Math.cos(3.63435101622d + (206.1855484372d * T))) + (2.412207E-5d * Math.cos(1.46947308304d + (426.598190876d * T))) + (2.806064E-5d * Math.cos(3.7422369358d + (515.463871093d * T))) + (2.676575E-5d * Math.cos(4.33052878699d + (1052.2683831884d * T))) + (2.100507E-5d * Math.cos(3.92762682306d + (639.897286314d * T))) + (1.646182E-5d * Math.cos(5.30953510947d + (1066.49547719d * T))) + (1.641257E-5d * Math.cos(4.41628669824d + (625.6701923124d * T))) + (1.049866E-5d * Math.cos(3.16113622955d + (213.299095438d * T))) + (1.024802E-5d * Math.cos(2.55432643018d + (412.3710968744d * T))) + (7.40996E-6d * Math.cos(2.17094630558d + (1162.4747044078d * T))) + (8.06404E-6d * Math.cos(2.6775080138d + (632.7837393132d * T))) + (6.76928E-6d * Math.cos(6.2495347979d + (838.9692877504d * T))) + (4.68895E-6d * Math.cos(4.70973463481d + (543.9180590962d * T))) + (4.44683E-6d * Math.cos(0.40281181402d + (323.5054166574d * T))) + (5.67076E-6d * Math.cos(4.57655414712d + (742.9900605326d * T))) + (4.15894E-6d * Math.cos(5.36836018215d + (728.762966531d * T))) + (4.84689E-6d * Math.cos(2.46882793186d + (949.1756089698d * T))) + (3.37555E-6d * Math.cos(3.1678195112d + (956.2891559706d * T))) + (4.01738E-6d * Math.cos(4.60528841541d + (309.2783226558d * T))) + (3.47378E-6d * Math.cos(4.68148808722d + (14.2270940016d * T))) + (2.60753E-6d * Math.cos(5.34290306101d + (846.0828347512d * T))) + (2.20084E-6d * Math.cos(4.84210964963d + (1368.660252845d * T))) + (2.03217E-6d * Math.cos(5.59995425432d + (1155.361157407d * T))) + (2.46603E-6d * Math.cos(3.92313823537d + (942.062061969d * T))) + (1.83504E-6d * Math.cos(4.26526769703d + (95.9792272178d * T))) + (1.80134E-6d * Math.cos(4.40165491159d + (532.8723588323d * T))) + (1.97134E-6d * Math.cos(3.70551461394d + (2118.7638603784d * T))) + (1.96005E-6d * Math.cos(3.75877587139d + (199.0720014364d * T))) + (2.0019E-6d * Math.cos(4.43888814441d + (1045.1548361876d * T))) + (1.70225E-6d * Math.cos(4.84647488867d + (526.5095713569d * T))) + (1.46335E-6d * Math.cos(6.12958365535d + (533.6231183577d * T))) + (1.33483E-6d * Math.cos(1.32245735855d + (110.2063212194d * T))) + (1.32076E-6d * Math.cos(4.51187950811d + (525.7588118315d * T)));
    }

    private static double JupiterR2(double T) {
        return 0.0d + (7.9644833E-4d * Math.cos(1.35865896596d + (529.6909650946d * T))) + (8.251618E-5d * Math.cos(5.77773935444d + (522.5774180938d * T))) + (7.029864E-5d * Math.cos(3.27476965833d + (536.8045120954d * T))) + (5.314006E-5d * Math.cos(1.83835109712d + (1059.3819301892d * T))) + (1.860833E-5d * Math.cos(2.97682139367d + (7.1135470008d * T))) + (8.36267E-6d * Math.cos(4.19889881718d + (419.4846438752d * T))) + (9.64466E-6d * Math.cos(5.48031822015d + (515.463871093d * T))) + (4.06453E-6d * Math.cos(3.78250730354d + (1066.49547719d * T))) + (4.2657E-6d * Math.cos(2.22753101795d + (639.897286314d * T))) + (3.77316E-6d * Math.cos(2.24248352873d + (1589.0728952838d * T))) + (4.9792E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (3.39043E-6d * Math.cos(6.12690864038d + (625.6701923124d * T))) + (3.62943E-6d * Math.cos(5.36761847267d + (206.1855484372d * T))) + (3.42048E-6d * Math.cos(6.09922969324d + (1052.2683831884d * T))) + (2.7992E-6d * Math.cos(4.26162555827d + (412.3710968744d * T))) + (3.32578E-6d * Math.cos(0.00328961161d + (426.598190876d * T))) + (2.29777E-6d * Math.cos(0.70530766213d + (735.8765135318d * T))) + (2.00783E-6d * Math.cos(3.06850623368d + (543.9180590962d * T))) + (1.99807E-6d * Math.cos(4.42884165317d + (103.0927742186d * T))) + (2.5729E-6d * Math.cos(0.96295364983d + (632.7837393132d * T))) + (1.38606E-6d * Math.cos(2.93235671606d + (14.2270940016d * T))) + (1.13535E-6d * Math.cos(0.78713911289d + (728.762966531d * T))) + (8.6025E-7d * Math.cos(5.14434751994d + (323.5054166574d * T))) + (9.4565E-7d * Math.cos(1.70498041073d + (838.9692877504d * T))) + (8.3469E-7d * Math.cos(0.05834873484d + (309.2783226558d * T))) + (7.5198E-7d * Math.cos(1.60495195911d + (956.2891559706d * T))) + (7.0451E-7d * Math.cos(1.50988357484d + (213.299095438d * T))) + (8.0328E-7d * Math.cos(2.98122361797d + (742.9900605326d * T))) + (5.6203E-7d * Math.cos(0.95534810533d + (1162.4747044078d * T))) + (6.1649E-7d * Math.cos(6.10137889854d + (1045.1548361876d * T))) + (6.6572E-7d * Math.cos(5.47307178077d + (199.0720014364d * T))) + (5.0057E-7d * Math.cos(2.72063162317d + (532.8723588323d * T))) + (5.1904E-7d * Math.cos(5.58435625607d + (942.062061969d * T))) + (3.9833E-7d * Math.cos(5.94566506227d + (95.9792272178d * T))) + (4.4548E-7d * Math.cos(5.52445621411d + (508.3503240922d * T))) + (4.4282E-7d * Math.cos(0.27118152557d + (526.5095713569d * T)));
    }

    private static double JupiterR3(double T) {
        return 0.0d + (3.519257E-5d * Math.cos(6.05800633846d + (529.6909650946d * T))) + (1.073239E-5d * Math.cos(1.6732134576d + (536.8045120954d * T))) + (9.15666E-6d * Math.cos(1.41329676116d + (522.5774180938d * T))) + (3.41593E-6d * Math.cos(0.52296542656d + (1059.3819301892d * T))) + (2.54893E-6d * Math.cos(1.19625473533d + (7.1135470008d * T))) + (2.21512E-6d * Math.cos(0.95225226237d + (515.463871093d * T))) + (6.9078E-7d * Math.cos(2.26885282314d + (1066.49547719d * T))) + (8.9729E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (5.7827E-7d * Math.cos(1.41389745339d + (543.9180590962d * T))) + (5.7653E-7d * Math.cos(0.52580117593d + (639.897286314d * T))) + (5.1079E-7d * Math.cos(5.98016364677d + (412.3710968744d * T))) + (4.6935E-7d * Math.cos(1.57864237959d + (625.6701923124d * T))) + (4.2824E-7d * Math.cos(6.11689609099d + (419.4846438752d * T))) + (3.7477E-7d * Math.cos(1.1826276233d + (14.2270940016d * T))) + (3.3816E-7d * Math.cos(1.66671706951d + (1052.2683831884d * T))) + (3.1195E-7d * Math.cos(1.04290245896d + (1589.0728952838d * T))) + (3.0023E-7d * Math.cos(4.63236245032d + (426.598190876d * T))) + (3.3531E-7d * Math.cos(0.84784977903d + (206.1855484372d * T))) + (2.0804E-7d * Math.cos(2.50071243814d + (728.762966531d * T))) + (1.4466E-7d * Math.cos(0.96040197071d + (508.3503240922d * T))) + (1.2969E-7d * Math.cos(1.5023378855d + (1045.1548361876d * T))) + (1.1654E-7d * Math.cos(3.55513510121d + (323.5054166574d * T))) + (1.2319E-7d * Math.cos(2.60952614503d + (735.8765135318d * T))) + (1.5023E-7d * Math.cos(0.89136998434d + (199.0720014364d * T))) + (1.116E-7d * Math.cos(1.79041437555d + (309.2783226558d * T))) + (1.0554E-7d * Math.cos(6.27845112678d + (956.2891559706d * T))) + (9.812E-8d * Math.cos(6.26016859519d + (103.0927742186d * T))) + (9.301E-8d * Math.cos(3.45126812476d + (838.9692877504d * T)));
    }

    private static double JupiterR4(double T) {
        return 0.0d + (1.28628E-6d * Math.cos(0.08419309557d + (536.8045120954d * T))) + (1.13458E-6d * Math.cos(4.24858855779d + (529.6909650946d * T))) + (8.265E-7d * Math.cos(3.29754909408d + (522.5774180938d * T))) + (3.7883E-7d * Math.cos(2.73326611144d + (515.463871093d * T))) + (2.6694E-7d * Math.cos(5.69142588558d + (7.1135470008d * T))) + (1.765E-7d * Math.cos(5.40012536918d + (1059.3819301892d * T))) + (1.2612E-7d * Math.cos(6.01560416057d + (543.9180590962d * T))) + (9.287E-8d * Math.cos(0.76813946494d + (1066.49547719d * T))) + (8.107E-8d * Math.cos(5.68228065707d + (14.2270940016d * T))) + (6.271E-8d * Math.cos(5.12286932534d + (639.897286314d * T))) + (6.978E-8d * Math.cos(1.42751292055d + (412.3710968744d * T))) + (5.377E-8d * Math.cos(3.33501947275d + (625.6701923124d * T))) + (2.911E-8d * Math.cos(3.40334805052d + (1052.2683831884d * T))) + (2.593E-8d * Math.cos(4.16090412984d + (728.762966531d * T))) + (2.562E-8d * Math.cos(2.89802035072d + (426.598190876d * T)));
    }

    private static double JupiterR5(double T) {
        return 0.0d + (1.1188E-7d * Math.cos(4.75249399945d + (536.8045120954d * T))) + (4.255E-8d * Math.cos(5.9151622917d + (522.5774180938d * T))) + (2.079E-8d * Math.cos(5.56781555864d + (515.463871093d * T))) + (1.908E-8d * Math.cos(4.29659647286d + (543.9180590962d * T))) + (1.875E-8d * Math.cos(3.69357495838d + (7.1135470008d * T))) + (1.59E-8d * Math.cos(5.49312796166d + (1066.49547719d * T))) + (1.612E-8d * Math.cos(4.13222808529d + (1059.3819301892d * T)));
    }

    private static double SaturnL0(double T) {
        return 0.0d + (0.87401354029d * Math.cos((0.0d * T) + 0.0d)) + (0.1110765978d * Math.cos(3.96205090194d + (213.299095438d * T))) + (0.01414150958d * Math.cos(4.58581515873d + (7.1135470008d * T))) + (0.00398379386d * Math.cos(0.52112025957d + (206.1855484372d * T))) + (0.00350769223d * Math.cos(3.30329903015d + (426.598190876d * T))) + (0.00206816296d * Math.cos(0.24658366938d + (103.0927742186d * T))) + (7.9271288E-4d * Math.cos(3.8400707853d + (220.4126424388d * T))) + (2.3990338E-4d * Math.cos(4.6697693486d + (110.2063212194d * T))) + (1.6573583E-4d * Math.cos(0.43719123541d + (419.4846438752d * T))) + (1.4906995E-4d * Math.cos(5.76903283845d + (316.3918696566d * T))) + (1.58203E-4d * Math.cos(0.9380895376d + (632.7837393132d * T))) + (1.4609562E-4d * Math.cos(1.56518573691d + (3.9321532631d * T))) + (1.3160308E-4d * Math.cos(4.44891180176d + (14.2270940016d * T))) + (1.5053509E-4d * Math.cos(2.71670027883d + (639.897286314d * T))) + (1.3005305E-4d * Math.cos(5.98119067061d + (11.0457002639d * T))) + (1.0725066E-4d * Math.cos(3.12939596466d + (202.2533951741d * T))) + (5.863207E-5d * Math.cos(0.23657028777d + (529.6909650946d * T))) + (5.227771E-5d * Math.cos(4.2078316238d + (3.1813937377d * T))) + (6.126308E-5d * Math.cos(1.76328499656d + (277.0349937414d * T))) + (5.019658E-5d * Math.cos(3.17787919533d + (433.7117378768d * T))) + (4.592541E-5d * Math.cos(0.61976424374d + (199.0720014364d * T))) + (4.005862E-5d * Math.cos(2.24479893937d + (63.7358983034d * T))) + (2.953815E-5d * Math.cos(0.98280385206d + (95.9792272178d * T))) + (3.873696E-5d * Math.cos(3.22282692566d + (138.5174968707d * T))) + (2.461172E-5d * Math.cos(2.03163631205d + (735.8765135318d * T))) + (3.26949E-5d * Math.cos(0.77491895787d + (949.1756089698d * T))) + (1.758143E-5d * Math.cos(3.26580514774d + (522.5774180938d * T))) + (1.640183E-5d * Math.cos(5.50504966218d + (846.0828347512d * T))) + (1.391336E-5d * Math.cos(4.02331978116d + (323.5054166574d * T))) + (1.580641E-5d * Math.cos(4.3726631412d + (309.2783226558d * T))) + (1.123515E-5d * Math.cos(2.83726793572d + (415.5524906121d * T))) + (1.017258E-5d * Math.cos(3.71698151814d + (227.5261894396d * T))) + (8.48643E-6d * Math.cos(3.19149825839d + (209.3669421749d * T))) + (1.087237E-5d * Math.cos(4.18343232481d + (2.4476805548d * T))) + (9.56752E-6d * Math.cos(0.50740889886d + (1265.5674786264d * T))) + (7.89205E-6d * Math.cos(5.00745123149d + (0.9632078465d * T))) + (6.86965E-6d * Math.cos(1.74714407827d + (1052.2683831884d * T))) + (6.5447E-6d * Math.cos(1.59889331515d + (0.0481841098d * T))) + (7.48811E-6d * Math.cos(2.14398149298d + (853.196381752d * T))) + (6.3398E-6d * Math.cos(2.29889903023d + (412.3710968744d * T))) + (7.43584E-6d * Math.cos(5.25276954625d + (224.3447957019d * T))) + (8.52677E-6d * Math.cos(3.42141350697d + (175.1660598002d * T))) + (5.79857E-6d * Math.cos(3.09259007048d + (74.7815985673d * T))) + (6.24904E-6d * Math.cos(0.97046831256d + (210.1177017003d * T))) + (5.29861E-6d * Math.cos(4.44938897119d + (117.3198682202d * T))) + (5.42643E-6d * Math.cos(1.51824320514d + (9.5612275556d * T))) + (4.74279E-6d * Math.cos(5.47527185987d + (742.9900605326d * T))) + (4.48542E-6d * Math.cos(1.28990416161d + (127.4717966068d * T))) + (5.46358E-6d * Math.cos(2.12678554211d + (350.3321196004d * T))) + (4.78054E-6d * Math.cos(2.96488054338d + (137.0330241624d * T))) + (3.54944E-6d * Math.cos(3.0128648303d + (838.9692877504d * T))) + (4.51827E-6d * Math.cos(1.04436664241d + (490.3340891794d * T))) + (3.47413E-6d * Math.cos(1.53928227764d + (340.7708920448d * T))) + (3.43475E-6d * Math.cos(0.24604039134d + (0.5212648618d * T))) + (3.09001E-6d * Math.cos(3.49486734909d + (216.4804891757d * T))) + (3.22185E-6d * Math.cos(0.96137456104d + (203.7378678824d * T))) + (3.72308E-6d * Math.cos(2.27819108625d + (217.2312487011d * T))) + (3.21543E-6d * Math.cos(2.57182354537d + (647.0108333148d * T))) + (3.30196E-6d * Math.cos(0.24715617844d + (1581.959348283d * T))) + (2.49116E-6d * Math.cos(1.47010534421d + (1368.660252845d * T))) + (2.86688E-6d * Math.cos(2.37043745859d + (351.8165923087d * T))) + (2.20225E-6d * Math.cos(4.20422424873d + (200.7689224658d * T))) + (2.77775E-6d * Math.cos(0.40020408926d + (211.8146227297d * T))) + (2.045E-6d * Math.cos(6.010822066d + (265.9892934775d * T))) + (2.07663E-6d * Math.cos(0.48349820488d + (1162.4747044078d * T))) + (2.08655E-6d * Math.cos(1.34516255304d + (625.6701923124d * T))) + (1.82454E-6d * Math.cos(5.49122292426d + (2.9207613068d * T))) + (2.26609E-6d * Math.cos(4.91003163138d + (12.5301729722d * T))) + (2.07659E-6d * Math.cos(1.283022189d + (39.3568759152d * T))) + (1.73914E-6d * Math.cos(1.86305806814d + (0.7507595254d * T))) + (1.8469E-6d * Math.cos(3.50344404958d + (149.5631971346d * T))) + (1.83511E-6d * Math.cos(0.97254952728d + (4.192785694d * T))) + (1.46068E-6d * Math.cos(6.23102544071d + (195.1398481733d * T))) + (1.64541E-6d * Math.cos(0.4400551752d + (5.4166259714d * T))) + (1.47526E-6d * Math.cos(1.53529320509d + (5.6290742925d * T))) + (1.39666E-6d * Math.cos(4.29450260069d + (21.3406410024d * T))) + (1.31283E-6d * Math.cos(4.06828961903d + (10.2949407385d * T))) + (1.17283E-6d * Math.cos(2.67920400584d + (1155.361157407d * T))) + (1.49299E-6d * Math.cos(5.73594349789d + (52.6901980395d * T))) + (1.22373E-6d * Math.cos(1.97588777199d + (4.665866446d * T))) + (1.13747E-6d * Math.cos(5.59427544714d + (1059.3819301892d * T))) + (1.02702E-6d * Math.cos(1.19748124058d + (1685.0521225016d * T))) + (1.18156E-6d * Math.cos(5.340729339d + (554.0699874828d * T))) + (1.09275E-6d * Math.cos(3.43812715686d + (536.8045120954d * T))) + (1.10399E-6d * Math.cos(0.1660402409d + (1.4844727083d * T))) + (1.24969E-6d * Math.cos(6.27737805832d + (1898.3512179396d * T))) + (8.9949E-7d * Math.cos(5.80392934702d + (114.1384744825d * T))) + (1.03956E-6d * Math.cos(2.19210363069d + (88.865680217d * T))) + (1.12437E-6d * Math.cos(1.10502663534d + (191.2076949102d * T))) + (1.0657E-6d * Math.cos(4.01156608514d + (956.2891559706d * T))) + (9.143E-7d * Math.cos(1.8752157751d + (38.1330356378d * T))) + (8.3791E-7d * Math.cos(5.48810655641d + (0.1118745846d * T))) + (8.3461E-7d * Math.cos(2.28972767279d + (628.8515860501d * T))) + (9.6987E-7d * Math.cos(4.53666595763d + (302.164775655d * T))) + (1.00631E-6d * Math.cos(4.96513666539d + (269.9214467406d * T)));
    }

    private static double SaturnL1(double T) {
        return 0.0d + (213.54295595986d * Math.cos((0.0d * T) + 0.0d)) + (0.01296855005d * Math.cos(1.82820544701d + (213.299095438d * T))) + (0.00564347566d * Math.cos(2.88500136429d + (7.1135470008d * T))) + (9.832303E-4d * Math.cos(1.08070061328d + (426.598190876d * T))) + (0.0010767877d * Math.cos(2.27769911872d + (206.1855484372d * T))) + (4.0254586E-4d * Math.cos(2.0412825709d + (220.4126424388d * T))) + (1.9941734E-4d * Math.cos(1.27954662736d + (103.0927742186d * T))) + (1.0511706E-4d * Math.cos(2.748803928d + (14.2270940016d * T))) + (6.939233E-5d * Math.cos(0.40493079985d + (639.897286314d * T))) + (4.803325E-5d * Math.cos(2.44194097666d + (419.4846438752d * T))) + (4.056325E-5d * Math.cos(2.92166618776d + (110.2063212194d * T))) + (3.76863E-5d * Math.cos(3.6496563146d + (3.9321532631d * T))) + (3.384684E-5d * Math.cos(2.41694251653d + (3.1813937377d * T))) + (3.3022E-5d * Math.cos(1.26256486715d + (433.7117378768d * T))) + (3.071382E-5d * Math.cos(2.3273931775d + (199.0720014364d * T))) + (1.953036E-5d * Math.cos(3.563946833d + (11.0457002639d * T))) + (1.249348E-5d * Math.cos(2.62803737519d + (95.9792272178d * T))) + (9.21683E-6d * Math.cos(1.9608983425d + (227.5261894396d * T))) + (7.05587E-6d * Math.cos(4.4168924933d + (529.6909650946d * T))) + (6.49654E-6d * Math.cos(6.17418093659d + (202.2533951741d * T))) + (6.27603E-6d * Math.cos(6.11088227167d + (309.2783226558d * T))) + (4.86843E-6d * Math.cos(6.03998200305d + (853.196381752d * T))) + (4.68377E-6d * Math.cos(4.61707843907d + (63.7358983034d * T))) + (4.78501E-6d * Math.cos(4.98776987984d + (522.5774180938d * T))) + (4.1701E-6d * Math.cos(2.11708169277d + (323.5054166574d * T))) + (4.0763E-6d * Math.cos(1.29949556676d + (209.3669421749d * T))) + (3.43826E-6d * Math.cos(3.95854178574d + (412.3710968744d * T))) + (3.39724E-6d * Math.cos(3.63396398752d + (316.3918696566d * T))) + (3.35936E-6d * Math.cos(3.77173072712d + (735.8765135318d * T))) + (3.31933E-6d * Math.cos(2.86077699882d + (210.1177017003d * T))) + (3.52489E-6d * Math.cos(2.31707079463d + (632.7837393132d * T))) + (2.89429E-6d * Math.cos(2.73263080235d + (117.3198682202d * T))) + (2.65801E-6d * Math.cos(0.54344631312d + (647.0108333148d * T))) + (2.30493E-6d * Math.cos(1.64428879621d + (216.4804891757d * T))) + (2.80911E-6d * Math.cos(5.74398845416d + (2.4476805548d * T))) + (1.91667E-6d * Math.cos(2.96512946582d + (224.3447957019d * T))) + (1.72891E-6d * Math.cos(4.07695221044d + (846.0828347512d * T))) + (1.67131E-6d * Math.cos(2.59745202658d + (21.3406410024d * T))) + (1.36328E-6d * Math.cos(2.28580246629d + (10.2949407385d * T))) + (1.31364E-6d * Math.cos(3.44108355646d + (742.9900605326d * T))) + (1.27838E-6d * Math.cos(4.09533471247d + (217.2312487011d * T))) + (1.08862E-6d * Math.cos(6.16141072262d + (415.5524906121d * T))) + (9.3909E-7d * Math.cos(3.48397279899d + (1052.2683831884d * T))) + (9.2482E-7d * Math.cos(3.94755499926d + (88.865680217d * T))) + (9.7584E-7d * Math.cos(4.72845436677d + (838.9692877504d * T))) + (8.66E-7d * Math.cos(1.21951325061d + (440.8252848776d * T))) + (8.3463E-7d * Math.cos(3.11269504725d + (625.6701923124d * T))) + (7.7588E-7d * Math.cos(6.24408938835d + (302.164775655d * T))) + (6.1557E-7d * Math.cos(1.82789612597d + (195.1398481733d * T))) + (6.19E-7d * Math.cos(4.29344363385d + (127.4717966068d * T))) + (6.7106E-7d * Math.cos(0.28961738595d + (4.665866446d * T))) + (5.6919E-7d * Math.cos(5.01889578112d + (137.0330241624d * T))) + (5.416E-7d * Math.cos(5.12628572382d + (490.3340891794d * T))) + (5.4585E-7d * Math.cos(0.28356341456d + (74.7815985673d * T))) + (5.1425E-7d * Math.cos(1.45766406064d + (536.8045120954d * T))) + (6.5843E-7d * Math.cos(5.64757042732d + (9.5612275556d * T))) + (5.778E-7d * Math.cos(2.47630552035d + (191.9584544356d * T))) + (4.4444E-7d * Math.cos(2.70873627665d + (5.4166259714d * T))) + (4.6799E-7d * Math.cos(1.1772121105d + (149.5631971346d * T))) + (4.038E-7d * Math.cos(3.88870105683d + (728.762966531d * T))) + (3.7768E-7d * Math.cos(2.53379013859d + (12.5301729722d * T))) + (4.6649E-7d * Math.cos(5.14818326902d + (515.463871093d * T))) + (4.5891E-7d * Math.cos(2.23198878761d + (956.2891559706d * T))) + (4.04E-7d * Math.cos(0.4128152044d + (269.9214467406d * T))) + (3.7191E-7d * Math.cos(3.78239026411d + (2.9207613068d * T))) + (3.3778E-7d * Math.cos(3.21070688046d + (1368.660252845d * T))) + (3.7969E-7d * Math.cos(0.6466596718d + (422.6660376129d * T))) + (3.2857E-7d * Math.cos(0.30063884563d + (351.8165923087d * T))) + (3.305E-7d * Math.cos(5.43038091186d + (1066.49547719d * T))) + (3.0276E-7d * Math.cos(2.84067004928d + (203.0041546995d * T))) + (3.5116E-7d * Math.cos(6.08421794089d + (5.6290742925d * T))) + (2.9667E-7d * Math.cos(3.39052569135d + (1059.3819301892d * T))) + (3.3217E-7d * Math.cos(4.64063092111d + (277.0349937414d * T))) + (3.1876E-7d * Math.cos(4.3862292377d + (1155.361157407d * T))) + (2.8913E-7d * Math.cos(2.02614760507d + (330.6189636582d * T))) + (2.8264E-7d * Math.cos(2.74178953996d + (265.9892934775d * T))) + (3.0089E-7d * Math.cos(6.18684614308d + (284.1485407422d * T))) + (3.1329E-7d * Math.cos(2.43455855525d + (52.6901980395d * T))) + (2.6493E-7d * Math.cos(4.51214170121d + (340.7708920448d * T)));
    }

    private static double SaturnL2(double T) {
        return 0.0d + (0.00116441181d * Math.cos(1.17987850633d + (7.1135470008d * T))) + (9.1920844E-4d * Math.cos(0.07425261094d + (213.299095438d * T))) + (9.0592251E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.5276909E-4d * Math.cos(4.06492007503d + (206.1855484372d * T))) + (1.0631396E-4d * Math.cos(0.25778277414d + (220.4126424388d * T))) + (1.0604979E-4d * Math.cos(5.40963595885d + (426.598190876d * T))) + (4.265368E-5d * Math.cos(1.0459555663d + (14.2270940016d * T))) + (1.215527E-5d * Math.cos(2.91860042123d + (103.0927742186d * T))) + (1.164684E-5d * Math.cos(4.60942128971d + (639.897286314d * T))) + (1.081967E-5d * Math.cos(5.6913035167d + (433.7117378768d * T))) + (1.020079E-5d * Math.cos(0.63369182642d + (3.1813937377d * T))) + (1.044754E-5d * Math.cos(4.04206453611d + (199.0720014364d * T))) + (6.33582E-6d * Math.cos(4.38825410036d + (419.4846438752d * T))) + (5.49329E-6d * Math.cos(5.57303134242d + (3.9321532631d * T))) + (4.56914E-6d * Math.cos(1.26840971349d + (110.2063212194d * T))) + (4.251E-6d * Math.cos(0.20935499279d + (227.5261894396d * T))) + (2.73739E-6d * Math.cos(4.28841011784d + (95.9792272178d * T))) + (1.61571E-6d * Math.cos(1.3813914942d + (11.0457002639d * T))) + (1.29494E-6d * Math.cos(1.5658688417d + (309.2783226558d * T))) + (1.17008E-6d * Math.cos(3.88120915956d + (853.196381752d * T))) + (1.05415E-6d * Math.cos(4.90003203599d + (647.0108333148d * T))) + (1.00967E-6d * Math.cos(0.892704931d + (21.3406410024d * T))) + (9.5227E-7d * Math.cos(5.62561150598d + (412.3710968744d * T))) + (8.1948E-7d * Math.cos(1.02477558315d + (117.3198682202d * T))) + (7.4857E-7d * Math.cos(4.76178468163d + (210.1177017003d * T))) + (8.2727E-7d * Math.cos(6.05030934786d + (216.4804891757d * T))) + (9.5659E-7d * Math.cos(2.91093561539d + (316.3918696566d * T))) + (6.3696E-7d * Math.cos(0.35179804917d + (323.5054166574d * T))) + (8.486E-7d * Math.cos(5.73472777961d + (209.3669421749d * T))) + (6.0647E-7d * Math.cos(4.8751785019d + (632.7837393132d * T))) + (6.6459E-7d * Math.cos(0.48297940601d + (10.2949407385d * T))) + (6.7184E-7d * Math.cos(0.45648612616d + (522.5774180938d * T))) + (5.3281E-7d * Math.cos(2.74730541387d + (529.6909650946d * T))) + (4.5827E-7d * Math.cos(5.69296621745d + (440.8252848776d * T))) + (4.5293E-7d * Math.cos(1.66856699796d + (202.2533951741d * T))) + (4.233E-7d * Math.cos(5.70768187703d + (88.865680217d * T))) + (3.214E-7d * Math.cos(0.07050050346d + (63.7358983034d * T))) + (3.1573E-7d * Math.cos(1.67190022213d + (302.164775655d * T))) + (3.115E-7d * Math.cos(4.16379537691d + (191.9584544356d * T))) + (2.4631E-7d * Math.cos(5.6556472857d + (735.8765135318d * T))) + (2.6558E-7d * Math.cos(0.83256214407d + (224.3447957019d * T))) + (2.0108E-7d * Math.cos(5.94364609981d + (217.2312487011d * T))) + (1.7511E-7d * Math.cos(4.90014736798d + (625.6701923124d * T))) + (1.713E-7d * Math.cos(1.62593421274d + (742.9900605326d * T))) + (1.3744E-7d * Math.cos(3.764971673d + (195.1398481733d * T))) + (1.2236E-7d * Math.cos(4.71789723976d + (203.0041546995d * T))) + (1.194E-7d * Math.cos(0.12620714199d + (234.6397364404d * T))) + (1.604E-7d * Math.cos(0.57886320845d + (515.463871093d * T))) + (1.1154E-7d * Math.cos(5.9221684478d + (536.8045120954d * T))) + (1.4068E-7d * Math.cos(0.206752937d + (838.9692877504d * T))) + (1.1013E-7d * Math.cos(5.60207982774d + (728.762966531d * T))) + (1.1718E-7d * Math.cos(3.12098483554d + (846.0828347512d * T))) + (9.962E-8d * Math.cos(4.15472049127d + (860.3099287528d * T))) + (1.0601E-7d * Math.cos(3.20327613035d + (1066.49547719d * T))) + (1.0072E-7d * Math.cos(0.25709351996d + (330.6189636582d * T))) + (9.49E-8d * Math.cos(0.46379969328d + (956.2891559706d * T))) + (1.024E-7d * Math.cos(4.9873665607d + (422.6660376129d * T))) + (8.287E-8d * Math.cos(2.13990364272d + (269.9214467406d * T))) + (7.238E-8d * Math.cos(5.39724715258d + (1052.2683831884d * T))) + (7.73E-8d * Math.cos(5.24602742309d + (429.7795846137d * T))) + (6.353E-8d * Math.cos(4.46211130731d + (284.1485407422d * T))) + (5.935E-8d * Math.cos(5.40967847103d + (149.5631971346d * T))) + (7.55E-8d * Math.cos(4.03401153929d + (9.5612275556d * T))) + (5.779E-8d * Math.cos(4.2938089111d + (415.5524906121d * T))) + (6.082E-8d * Math.cos(5.93416924841d + (405.2575498736d * T))) + (5.711E-8d * Math.cos(0.01824076994d + (124.433415221d * T))) + (5.676E-8d * Math.cos(6.0223568215d + (223.5940361765d * T)));
    }

    private static double SaturnL3(double T) {
        return 0.0d + (1.6038734E-4d * Math.cos(5.73945377424d + (7.1135470008d * T))) + (4.249793E-5d * Math.cos(4.58539675603d + (213.299095438d * T))) + (1.906524E-5d * Math.cos(4.76082050205d + (220.4126424388d * T))) + (1.465687E-5d * Math.cos(5.91326678323d + (206.1855484372d * T))) + (1.162041E-5d * Math.cos(5.61973132428d + (14.2270940016d * T))) + (1.066581E-5d * Math.cos(3.60816533142d + (426.598190876d * T))) + (2.39377E-6d * Math.cos(3.86088273439d + (433.7117378768d * T))) + (2.36975E-6d * Math.cos(5.76826451465d + (199.0720014364d * T))) + (1.65641E-6d * Math.cos(5.11641150216d + (3.1813937377d * T))) + (1.31409E-6d * Math.cos(4.74327544615d + (227.5261894396d * T))) + (1.51352E-6d * Math.cos(2.73594641861d + (639.897286314d * T))) + (6.163E-7d * Math.cos(4.74287052463d + (103.0927742186d * T))) + (6.3365E-7d * Math.cos(0.22850089497d + (419.4846438752d * T))) + (4.0437E-7d * Math.cos(5.47298059144d + (21.3406410024d * T))) + (4.0205E-7d * Math.cos(5.9642026672d + (95.9792272178d * T))) + (3.8746E-7d * Math.cos(5.83386199529d + (110.2063212194d * T))) + (2.8025E-7d * Math.cos(3.01235311514d + (647.0108333148d * T))) + (2.5029E-7d * Math.cos(0.9880817074d + (3.9321532631d * T))) + (1.8101E-7d * Math.cos(1.02506397063d + (412.3710968744d * T))) + (1.7879E-7d * Math.cos(3.31913418974d + (309.2783226558d * T))) + (1.6208E-7d * Math.cos(3.89825272754d + (440.8252848776d * T))) + (1.5763E-7d * Math.cos(5.61667809625d + (117.3198682202d * T))) + (1.9014E-7d * Math.cos(1.91614237463d + (853.196381752d * T))) + (1.8262E-7d * Math.cos(4.96738415934d + (10.2949407385d * T))) + (1.2947E-7d * Math.cos(1.18068953942d + (88.865680217d * T))) + (1.7919E-7d * Math.cos(4.20376505349d + (216.4804891757d * T))) + (1.1453E-7d * Math.cos(5.57520615096d + (11.0457002639d * T))) + (1.0548E-7d * Math.cos(5.92906266269d + (191.9584544356d * T))) + (1.0389E-7d * Math.cos(3.94838736947d + (209.3669421749d * T))) + (8.65E-8d * Math.cos(3.39335369698d + (302.164775655d * T))) + (7.58E-8d * Math.cos(4.87736913157d + (323.5054166574d * T))) + (6.697E-8d * Math.cos(0.38198725552d + (632.7837393132d * T))) + (5.864E-8d * Math.cos(1.05621157685d + (210.1177017003d * T))) + (5.449E-8d * Math.cos(4.64268475485d + (234.6397364404d * T))) + (6.327E-8d * Math.cos(2.25492722762d + (522.5774180938d * T))) + (3.602E-8d * Math.cos(2.30677010956d + (515.463871093d * T))) + (3.229E-8d * Math.cos(2.20309400066d + (860.3099287528d * T))) + (3.701E-8d * Math.cos(3.14159265359d + (0.0d * T))) + (2.583E-8d * Math.cos(4.93447677059d + (224.3447957019d * T))) + (2.543E-8d * Math.cos(0.42393884183d + (625.6701923124d * T))) + (2.213E-8d * Math.cos(3.19814958289d + (202.2533951741d * T))) + (2.421E-8d * Math.cos(4.76621391814d + (330.6189636582d * T))) + (2.85E-8d * Math.cos(0.5860439501d + (529.6909650946d * T))) + (1.965E-8d * Math.cos(4.39525359412d + (124.433415221d * T))) + (2.154E-8d * Math.cos(1.35488209144d + (405.2575498736d * T))) + (2.296E-8d * Math.cos(3.34809165905d + (429.7795846137d * T))) + (2.018E-8d * Math.cos(3.06693569701d + (654.1243803156d * T))) + (1.979E-8d * Math.cos(1.02981005658d + (728.762966531d * T)));
    }

    private static double SaturnL4(double T) {
        return 0.0d + (1.661894E-5d * Math.cos(3.99826248978d + (7.1135470008d * T))) + (2.57107E-6d * Math.cos(2.98436499013d + (220.4126424388d * T))) + (2.36344E-6d * Math.cos(3.90241428075d + (14.2270940016d * T))) + (1.49418E-6d * Math.cos(2.74110824208d + (213.299095438d * T))) + (1.09598E-6d * Math.cos(1.51515739251d + (206.1855484372d * T))) + (1.13953E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (6.839E-7d * Math.cos(1.72120953337d + (426.598190876d * T))) + (3.7699E-7d * Math.cos(1.23795458356d + (199.0720014364d * T))) + (4.006E-7d * Math.cos(2.04644897412d + (433.7117378768d * T))) + (3.1219E-7d * Math.cos(3.0109418409d + (227.5261894396d * T))) + (1.5111E-7d * Math.cos(0.82897064529d + (639.897286314d * T))) + (9.444E-8d * Math.cos(3.71485300868d + (21.3406410024d * T))) + (5.69E-8d * Math.cos(2.41995290633d + (419.4846438752d * T))) + (4.47E-8d * Math.cos(1.45120818748d + (95.9792272178d * T))) + (5.608E-8d * Math.cos(1.1560709574d + (647.0108333148d * T))) + (4.463E-8d * Math.cos(2.11783225176d + (440.8252848776d * T))) + (3.229E-8d * Math.cos(4.09278077834d + (110.2063212194d * T))) + (2.871E-8d * Math.cos(2.77203153866d + (412.3710968744d * T))) + (2.796E-8d * Math.cos(3.00730249564d + (88.865680217d * T))) + (2.638E-8d * Math.cos(0.00255721254d + (853.196381752d * T))) + (2.574E-8d * Math.cos(0.39246854091d + (103.0927742186d * T))) + (1.862E-8d * Math.cos(5.07955457727d + (309.2783226558d * T))) + (2.225E-8d * Math.cos(3.77689198137d + (117.3198682202d * T))) + (1.769E-8d * Math.cos(5.19176876406d + (302.164775655d * T))) + (1.921E-8d * Math.cos(2.82884328662d + (234.6397364404d * T))) + (1.805E-8d * Math.cos(2.23816036743d + (216.4804891757d * T))) + (1.211E-8d * Math.cos(1.54685246534d + (191.9584544356d * T)));
    }

    private static double SaturnL5(double T) {
        return 0.0d + (1.23615E-6d * Math.cos(2.25923345732d + (7.1135470008d * T))) + (3.419E-7d * Math.cos(2.16250652689d + (14.2270940016d * T))) + (2.7546E-7d * Math.cos(1.19868150215d + (220.4126424388d * T))) + (5.818E-8d * Math.cos(1.21584270184d + (227.5261894396d * T))) + (5.318E-8d * Math.cos(0.23550400093d + (433.7117378768d * T))) + (3.677E-8d * Math.cos(6.22669694355d + (426.598190876d * T))) + (3.057E-8d * Math.cos(2.97372046322d + (199.0720014364d * T))) + (2.861E-8d * Math.cos(4.28710932685d + (206.1855484372d * T))) + (1.617E-8d * Math.cos(6.25265362286d + (213.299095438d * T))) + (1.279E-8d * Math.cos(5.27612561266d + (639.897286314d * T))) + (9.32E-9d * Math.cos(5.56741549127d + (647.0108333148d * T))) + (7.56E-9d * Math.cos(6.17716234487d + (191.9584544356d * T))) + (7.6E-9d * Math.cos(0.69475544472d + (302.164775655d * T))) + (1.038E-8d * Math.cos(0.23516951637d + (440.8252848776d * T))) + (1.007E-8d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double SaturnB0(double T) {
        return 0.0d + (0.0433067804d * Math.cos(3.60284428399d + (213.299095438d * T))) + (0.00240348303d * Math.cos(2.8523848939d + (426.598190876d * T))) + (8.4745939E-4d * Math.cos((0.0d * T) + 0.0d)) + (3.0863357E-4d * Math.cos(3.48441504465d + (220.4126424388d * T))) + (3.4116063E-4d * Math.cos(0.57297307844d + (206.1855484372d * T))) + (1.473407E-4d * Math.cos(2.1184659787d + (639.897286314d * T))) + (9.916668E-5d * Math.cos(5.79003189405d + (419.4846438752d * T))) + (6.993564E-5d * Math.cos(4.73604689179d + (7.1135470008d * T))) + (4.807587E-5d * Math.cos(5.43305315602d + (316.3918696566d * T))) + (4.788392E-5d * Math.cos(4.9651292742d + (110.2063212194d * T))) + (3.432125E-5d * Math.cos(2.73255752123d + (433.7117378768d * T))) + (1.506129E-5d * Math.cos(6.01304536144d + (103.0927742186d * T))) + (1.060298E-5d * Math.cos(5.63099292414d + (529.6909650946d * T))) + (9.69071E-6d * Math.cos(5.20434966103d + (632.7837393132d * T))) + (9.4205E-6d * Math.cos(1.39646678088d + (853.196381752d * T))) + (7.07645E-6d * Math.cos(3.80302329547d + (323.5054166574d * T))) + (5.52313E-6d * Math.cos(5.13149109045d + (202.2533951741d * T))) + (3.99675E-6d * Math.cos(3.35891413961d + (227.5261894396d * T))) + (3.16063E-6d * Math.cos(1.99716764199d + (647.0108333148d * T))) + (3.1938E-6d * Math.cos(3.6257155098d + (209.3669421749d * T))) + (2.84494E-6d * Math.cos(4.88648481625d + (224.3447957019d * T))) + (3.14225E-6d * Math.cos(0.4651027241d + (217.2312487011d * T))) + (2.36442E-6d * Math.cos(2.13887472281d + (11.0457002639d * T))) + (2.15354E-6d * Math.cos(5.94982610103d + (846.0828347512d * T))) + (2.08522E-6d * Math.cos(2.12003893769d + (415.5524906121d * T))) + (1.78958E-6d * Math.cos(2.95361514672d + (63.7358983034d * T))) + (2.07213E-6d * Math.cos(0.73021462851d + (199.0720014364d * T))) + (1.3914E-6d * Math.cos(1.9982199094d + (735.8765135318d * T))) + (1.34884E-6d * Math.cos(5.24500819605d + (742.9900605326d * T))) + (1.40585E-6d * Math.cos(0.64417620299d + (490.3340891794d * T))) + (1.21669E-6d * Math.cos(3.11537140876d + (522.5774180938d * T))) + (1.3924E-6d * Math.cos(4.59535168021d + (14.2270940016d * T))) + (1.15524E-6d * Math.cos(3.10891547171d + (216.4804891757d * T))) + (1.14218E-6d * Math.cos(0.96261442133d + (210.1177017003d * T)));
    }

    private static double SaturnB1(double T) {
        return 0.0d + (0.00397554998d * Math.cos(5.33289992556d + (213.299095438d * T))) + (4.9478641E-4d * Math.cos(3.14159265359d + (0.0d * T))) + (1.8571607E-4d * Math.cos(6.09919206378d + (426.598190876d * T))) + (1.4800587E-4d * Math.cos(2.3058606052d + (206.1855484372d * T))) + (9.643981E-5d * Math.cos(1.6967466012d + (220.4126424388d * T))) + (3.757161E-5d * Math.cos(1.25429514018d + (419.4846438752d * T))) + (2.716647E-5d * Math.cos(5.91166664787d + (639.897286314d * T))) + (1.455309E-5d * Math.cos(0.85161616532d + (433.7117378768d * T))) + (1.290595E-5d * Math.cos(2.9177085709d + (7.1135470008d * T))) + (8.5263E-6d * Math.cos(0.43572078997d + (316.3918696566d * T))) + (2.84386E-6d * Math.cos(1.61881754773d + (227.5261894396d * T))) + (2.92185E-6d * Math.cos(5.3157425127d + (853.196381752d * T))) + (2.7509E-6d * Math.cos(3.88864137336d + (103.0927742186d * T))) + (2.97726E-6d * Math.cos(0.91909206723d + (632.7837393132d * T))) + (1.72359E-6d * Math.cos(0.05215146556d + (647.0108333148d * T))) + (1.27731E-6d * Math.cos(1.20711452525d + (529.6909650946d * T))) + (1.66237E-6d * Math.cos(2.44351613165d + (199.0720014364d * T))) + (1.5822E-6d * Math.cos(5.20850125766d + (110.2063212194d * T))) + (1.09839E-6d * Math.cos(2.45695551627d + (217.2312487011d * T))) + (8.1759E-7d * Math.cos(2.75839171353d + (210.1177017003d * T))) + (8.101E-7d * Math.cos(2.86038377187d + (14.2270940016d * T))) + (6.8658E-7d * Math.cos(1.65537623146d + (202.2533951741d * T))) + (5.9281E-7d * Math.cos(1.82410768234d + (323.5054166574d * T))) + (6.5161E-7d * Math.cos(1.25527521313d + (216.4804891757d * T))) + (6.1024E-7d * Math.cos(1.25273412095d + (209.3669421749d * T))) + (4.6386E-7d * Math.cos(0.81534705304d + (440.8252848776d * T))) + (3.6163E-7d * Math.cos(1.81851057689d + (224.3447957019d * T))) + (3.4041E-7d * Math.cos(2.83971297997d + (117.3198682202d * T))) + (3.2164E-7d * Math.cos(1.18676132343d + (846.0828347512d * T))) + (3.3114E-7d * Math.cos(1.3055708001d + (412.3710968744d * T))) + (2.7282E-7d * Math.cos(4.64744847591d + (1066.49547719d * T))) + (2.2805E-7d * Math.cos(4.12923703368d + (415.5524906121d * T))) + (2.7128E-7d * Math.cos(4.44228739187d + (11.0457002639d * T)));
    }

    private static double SaturnB2(double T) {
        return 0.0d + (2.0629977E-4d * Math.cos(0.50482422817d + (213.299095438d * T))) + (3.719555E-5d * Math.cos(3.99833475829d + (206.1855484372d * T))) + (1.627158E-5d * Math.cos(6.181899395d + (220.4126424388d * T))) + (1.346067E-5d * Math.cos((0.0d * T) + 0.0d)) + (7.05842E-6d * Math.cos(3.03914308836d + (419.4846438752d * T))) + (3.65042E-6d * Math.cos(5.09928680706d + (426.598190876d * T))) + (3.29632E-6d * Math.cos(5.27899210039d + (433.7117378768d * T))) + (2.19335E-6d * Math.cos(3.82841533795d + (639.897286314d * T))) + (1.39393E-6d * Math.cos(1.04272623499d + (7.1135470008d * T))) + (1.0398E-6d * Math.cos(6.15730992966d + (227.5261894396d * T))) + (9.2961E-7d * Math.cos(1.97994412845d + (316.3918696566d * T))) + (7.1242E-7d * Math.cos(4.14754353431d + (199.0720014364d * T))) + (5.1927E-7d * Math.cos(2.88364833898d + (632.7837393132d * T))) + (4.8961E-7d * Math.cos(4.43390206741d + (647.0108333148d * T))) + (4.1373E-7d * Math.cos(3.15927770079d + (853.196381752d * T))) + (2.8602E-7d * Math.cos(4.52978327558d + (210.1177017003d * T))) + (2.3969E-7d * Math.cos(1.11595912146d + (14.2270940016d * T))) + (2.0511E-7d * Math.cos(4.35095844197d + (217.2312487011d * T))) + (1.9532E-7d * Math.cos(5.30779711223d + (440.8252848776d * T))) + (1.8263E-7d * Math.cos(0.85391476786d + (110.2063212194d * T))) + (1.5742E-7d * Math.cos(4.25767226302d + (103.0927742186d * T))) + (1.684E-7d * Math.cos(5.68112084135d + (216.4804891757d * T))) + (1.3613E-7d * Math.cos(2.99904334066d + (412.3710968744d * T))) + (1.1567E-7d * Math.cos(2.5267992841d + (529.6909650946d * T))) + (7.963E-8d * Math.cos(3.3151242392d + (202.2533951741d * T))) + (6.599E-8d * Math.cos(0.28766025146d + (323.5054166574d * T))) + (6.312E-8d * Math.cos(1.16121321336d + (117.3198682202d * T))) + (5.891E-8d * Math.cos(3.58260177246d + (309.2783226558d * T))) + (6.648E-8d * Math.cos(5.55714129949d + (209.3669421749d * T))) + (5.59E-8d * Math.cos(2.47783944511d + (1066.49547719d * T))) + (6.192E-8d * Math.cos(3.61231886519d + (860.3099287528d * T)));
    }

    private static double SaturnB3(double T) {
        return 0.0d + (6.66252E-6d * Math.cos(1.99006340181d + (213.299095438d * T))) + (6.3235E-6d * Math.cos(5.69778316807d + (206.1855484372d * T))) + (3.98051E-6d * Math.cos((0.0d * T) + 0.0d)) + (1.87838E-6d * Math.cos(4.33779804809d + (220.4126424388d * T))) + (9.1884E-7d * Math.cos(4.84104208217d + (419.4846438752d * T))) + (4.2369E-7d * Math.cos(2.38073239056d + (426.598190876d * T))) + (5.1548E-7d * Math.cos(3.42149490328d + (433.7117378768d * T))) + (2.5661E-7d * Math.cos(4.40167213109d + (227.5261894396d * T))) + (2.0551E-7d * Math.cos(5.85313509872d + (199.0720014364d * T))) + (1.8081E-7d * Math.cos(1.99321433229d + (639.897286314d * T))) + (1.0874E-7d * Math.cos(5.37344546547d + (7.1135470008d * T))) + (9.59E-8d * Math.cos(2.54901825866d + (647.0108333148d * T))) + (7.085E-8d * Math.cos(3.45518372721d + (316.3918696566d * T))) + (6.002E-8d * Math.cos(4.80055225135d + (632.7837393132d * T))) + (5.778E-8d * Math.cos(0.01680378777d + (210.1177017003d * T)));
    }

    private static double SaturnB4(double T) {
        return 0.0d + (8.0384E-7d * Math.cos(1.11918414679d + (206.1855484372d * T))) + (3.166E-7d * Math.cos(3.12218745098d + (213.299095438d * T))) + (1.7143E-7d * Math.cos(2.48073200414d + (220.4126424388d * T))) + (1.1844E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (9.005E-8d * Math.cos(0.38441424927d + (419.4846438752d * T))) + (6.164E-8d * Math.cos(1.56186379537d + (433.7117378768d * T))) + (4.66E-8d * Math.cos(1.2823563957d + (199.0720014364d * T))) + (4.775E-8d * Math.cos(2.63498295487d + (227.5261894396d * T))) + (1.487E-8d * Math.cos(1.43096671616d + (426.598190876d * T))) + (1.424E-8d * Math.cos(0.66988083613d + (647.0108333148d * T))) + (1.075E-8d * Math.cos(6.18092274059d + (639.897286314d * T))) + (1.145E-8d * Math.cos(1.72041928134d + (440.8252848776d * T)));
    }

    private static double SaturnB5(double T) {
        return 0.0d + (7.895E-8d * Math.cos(2.81927558645d + (206.1855484372d * T))) + (1.014E-8d * Math.cos(0.5118721027d + (220.4126424388d * T)));
    }

    private static double SaturnR0(double T) {
        return 0.0d + (9.55758135801d * Math.cos((0.0d * T) + 0.0d)) + (0.52921382465d * Math.cos(2.39226219733d + (213.299095438d * T))) + (0.01873679934d * Math.cos(5.23549605091d + (206.1855484372d * T))) + (0.01464663959d * Math.cos(1.64763045468d + (426.598190876d * T))) + (0.00821891059d * Math.cos(5.93520025371d + (316.3918696566d * T))) + (0.00547506899d * Math.cos(5.01532628454d + (103.0927742186d * T))) + (0.00371684449d * Math.cos(2.27114833428d + (220.4126424388d * T))) + (0.00361778433d * Math.cos(3.13904303264d + (7.1135470008d * T))) + (0.00140617548d * Math.cos(5.70406652991d + (632.7837393132d * T))) + (0.00108974737d * Math.cos(3.29313595577d + (110.2063212194d * T))) + (6.9007015E-4d * Math.cos(5.94099622447d + (419.4846438752d * T))) + (6.105335E-4d * Math.cos(0.94037761156d + (639.897286314d * T))) + (4.8913044E-4d * Math.cos(1.55733388472d + (202.2533951741d * T))) + (3.4143794E-4d * Math.cos(0.19518550682d + (277.0349937414d * T))) + (3.2401718E-4d * Math.cos(5.47084606947d + (949.1756089698d * T))) + (2.0936573E-4d * Math.cos(0.46349163993d + (735.8765135318d * T))) + (2.0839118E-4d * Math.cos(1.5210259064d + (433.7117378768d * T))) + (2.0746678E-4d * Math.cos(5.33255667599d + (199.0720014364d * T))) + (1.5298457E-4d * Math.cos(3.05943652881d + (529.6909650946d * T))) + (1.4296479E-4d * Math.cos(2.60433537909d + (323.5054166574d * T))) + (1.1993314E-4d * Math.cos(5.98051421881d + (846.0828347512d * T))) + (1.1380261E-4d * Math.cos(1.73105746566d + (522.5774180938d * T))) + (1.2884128E-4d * Math.cos(1.64892310393d + (138.5174968707d * T))) + (7.752769E-5d * Math.cos(5.85191318903d + (95.9792272178d * T))) + (9.796061E-5d * Math.cos(5.20475863996d + (1265.5674786264d * T))) + (6.465967E-5d * Math.cos(0.17733160145d + (1052.2683831884d * T))) + (6.770621E-5d * Math.cos(3.00433479284d + (14.2270940016d * T))) + (5.850443E-5d * Math.cos(1.45519636076d + (415.5524906121d * T))) + (5.307481E-5d * Math.cos(0.5973753405d + (63.7358983034d * T))) + (4.695746E-5d * Math.cos(2.14919036956d + (227.5261894396d * T))) + (4.043988E-5d * Math.cos(1.64010323863d + (209.3669421749d * T))) + (3.688132E-5d * Math.cos(0.7801613317d + (412.3710968744d * T))) + (3.376457E-5d * Math.cos(3.69528478828d + (224.3447957019d * T))) + (2.885348E-5d * Math.cos(1.38764077631d + (838.9692877504d * T))) + (2.976033E-5d * Math.cos(5.68467931117d + (210.1177017003d * T))) + (3.419551E-5d * Math.cos(4.94549148887d + (1581.959348283d * T))) + (3.460943E-5d * Math.cos(1.85088802878d + (175.1660598002d * T))) + (3.400616E-5d * Math.cos(0.55386747515d + (350.3321196004d * T))) + (2.50763E-5d * Math.cos(3.53851863255d + (742.9900605326d * T))) + (2.448325E-5d * Math.cos(6.18412386316d + (1368.660252845d * T))) + (2.406138E-5d * Math.cos(2.96559220267d + (117.3198682202d * T))) + (2.881181E-5d * Math.cos(0.17960757891d + (853.196381752d * T))) + (2.173959E-5d * Math.cos(0.01508587396d + (340.7708920448d * T))) + (2.024483E-5d * Math.cos(5.05411271271d + (11.0457002639d * T)));
    }

    private static double SaturnR1(double T) {
        return 0.0d + (0.06182981282d * Math.cos(0.25843515034d + (213.299095438d * T))) + (0.00506577574d * Math.cos(0.71114650941d + (206.1855484372d * T))) + (0.00341394136d * Math.cos(5.7963577396d + (426.598190876d * T))) + (0.00188491375d * Math.cos(0.47215719444d + (220.4126424388d * T))) + (0.0018626154d * Math.cos(3.14159265359d + (0.0d * T))) + (0.00143891176d * Math.cos(1.40744864239d + (7.1135470008d * T))) + (4.9621111E-4d * Math.cos(6.0174446958d + (103.0927742186d * T))) + (2.0928189E-4d * Math.cos(5.0924565447d + (639.897286314d * T))) + (1.9952612E-4d * Math.cos(1.17560125007d + (419.4846438752d * T))) + (1.8839639E-4d * Math.cos(1.60819563173d + (110.2063212194d * T))) + (1.2892827E-4d * Math.cos(5.94330258435d + (433.7117378768d * T))) + (1.3876565E-4d * Math.cos(0.75886204364d + (199.0720014364d * T))) + (5.396699E-5d * Math.cos(1.28852405908d + (14.2270940016d * T))) + (4.869308E-5d * Math.cos(0.86793894213d + (323.5054166574d * T))) + (4.247455E-5d * Math.cos(0.39299384543d + (227.5261894396d * T))) + (3.252084E-5d * Math.cos(1.25853470491d + (95.9792272178d * T))) + (2.856006E-5d * Math.cos(2.16731405366d + (735.8765135318d * T))) + (2.909411E-5d * Math.cos(4.60679154788d + (202.2533951741d * T))) + (3.081408E-5d * Math.cos(3.43662557418d + (522.5774180938d * T))) + (1.987689E-5d * Math.cos(2.45054204795d + (412.3710968744d * T))) + (1.941309E-5d * Math.cos(6.02393385142d + (209.3669421749d * T))) + (1.581446E-5d * Math.cos(1.29191789712d + (210.1177017003d * T))) + (1.339511E-5d * Math.cos(4.30801821806d + (853.196381752d * T))) + (1.31559E-5d * Math.cos(1.25296446023d + (117.3198682202d * T))) + (1.203085E-5d * Math.cos(1.86654673794d + (316.3918696566d * T))) + (1.091088E-5d * Math.cos(0.07527246854d + (216.4804891757d * T))) + (9.54403E-6d * Math.cos(5.15173410519d + (647.0108333148d * T))) + (9.66012E-6d * Math.cos(0.47991379141d + (632.7837393132d * T))) + (8.81827E-6d * Math.cos(1.88471724478d + (1052.2683831884d * T))) + (8.74215E-6d * Math.cos(1.40224683864d + (224.3447957019d * T))) + (8.97512E-6d * Math.cos(0.98343776092d + (529.6909650946d * T))) + (7.84866E-6d * Math.cos(3.06377517461d + (838.9692877504d * T))) + (7.39892E-6d * Math.cos(1.38225356694d + (625.6701923124d * T))) + (6.12961E-6d * Math.cos(3.03307306767d + (63.7358983034d * T))) + (6.5821E-6d * Math.cos(4.1436293098d + (309.2783226558d * T))) + (6.496E-6d * Math.cos(1.7248948616d + (742.9900605326d * T))) + (5.99236E-6d * Math.cos(2.54924174765d + (217.2312487011d * T))) + (5.02886E-6d * Math.cos(2.12958819475d + (3.9321532631d * T)));
    }

    private static double SaturnR2(double T) {
        return 0.0d + (0.00436902464d * Math.cos(4.78671673044d + (213.299095438d * T))) + (7.192276E-4d * Math.cos(2.50069994874d + (206.1855484372d * T))) + (4.9766792E-4d * Math.cos(4.9716815087d + (220.4126424388d * T))) + (4.3220894E-4d * Math.cos(3.86940443794d + (426.598190876d * T))) + (2.9645554E-4d * Math.cos(5.96310264282d + (7.1135470008d * T))) + (4.14165E-5d * Math.cos(4.10670940823d + (433.7117378768d * T))) + (4.720909E-5d * Math.cos(2.47527992423d + (199.0720014364d * T))) + (3.78937E-5d * Math.cos(3.09771025067d + (639.897286314d * T))) + (2.96399E-5d * Math.cos(1.37206248846d + (103.0927742186d * T))) + (2.556363E-5d * Math.cos(2.85065721526d + (419.4846438752d * T))) + (2.208457E-5d * Math.cos(6.27588858707d + (110.2063212194d * T))) + (2.187621E-5d * Math.cos(5.85545832218d + (14.2270940016d * T))) + (1.956896E-5d * Math.cos(4.92448618045d + (227.5261894396d * T))) + (2.326801E-5d * Math.cos((0.0d * T) + 0.0d)) + (9.2384E-6d * Math.cos(5.46392422737d + (323.5054166574d * T))) + (7.05936E-6d * Math.cos(2.97081280098d + (95.9792272178d * T))) + (5.46115E-6d * Math.cos(4.12854181522d + (412.3710968744d * T))) + (3.73838E-6d * Math.cos(5.83435991809d + (117.3198682202d * T))) + (3.60882E-6d * Math.cos(3.27703082368d + (647.0108333148d * T))) + (3.5635E-6d * Math.cos(3.19152043942d + (210.1177017003d * T))) + (3.90627E-6d * Math.cos(4.48106176893d + (216.4804891757d * T))) + (4.31485E-6d * Math.cos(5.17825414612d + (522.5774180938d * T))) + (3.25598E-6d * Math.cos(2.26867601656d + (853.196381752d * T))) + (4.05018E-6d * Math.cos(4.17294157872d + (209.3669421749d * T))) + (2.04494E-6d * Math.cos(0.0877484859d + (202.2533951741d * T))) + (2.06854E-6d * Math.cos(4.02188336738d + (735.8765135318d * T))) + (1.78474E-6d * Math.cos(4.09716541453d + (440.8252848776d * T))) + (1.80143E-6d * Math.cos(3.59704903955d + (632.7837393132d * T))) + (1.53656E-6d * Math.cos(3.13470530382d + (625.6701923124d * T))) + (1.47779E-6d * Math.cos(0.13614300541d + (302.164775655d * T))) + (1.23189E-6d * Math.cos(4.18895309647d + (88.865680217d * T))) + (1.33076E-6d * Math.cos(2.5935046942d + (191.9584544356d * T))) + (1.00367E-6d * Math.cos(5.46056190585d + (3.1813937377d * T))) + (1.31975E-6d * Math.cos(5.93293968941d + (309.2783226558d * T)));
    }

    private static double SaturnR3(double T) {
        return 0.0d + (2.0315005E-4d * Math.cos(3.02186626038d + (213.299095438d * T))) + (8.923581E-5d * Math.cos(3.19144205755d + (220.4126424388d * T))) + (6.908677E-5d * Math.cos(4.35174889353d + (206.1855484372d * T))) + (4.087129E-5d * Math.cos(4.22406927376d + (7.1135470008d * T))) + (3.879041E-5d * Math.cos(2.01056445995d + (426.598190876d * T))) + (1.070788E-5d * Math.cos(4.20360341236d + (199.0720014364d * T))) + (9.07332E-6d * Math.cos(2.28344368029d + (433.7117378768d * T))) + (6.06121E-6d * Math.cos(3.17458570534d + (227.5261894396d * T))) + (5.96639E-6d * Math.cos(4.13455753351d + (14.2270940016d * T))) + (4.83181E-6d * Math.cos(1.17345973258d + (639.897286314d * T))) + (3.93174E-6d * Math.cos((0.0d * T) + 0.0d)) + (2.29472E-6d * Math.cos(4.69838526383d + (419.4846438752d * T))) + (1.8825E-6d * Math.cos(4.59003889007d + (110.2063212194d * T))) + (1.49508E-6d * Math.cos(3.201994444d + (103.0927742186d * T))) + (1.21442E-6d * Math.cos(3.76831374104d + (323.5054166574d * T))) + (1.01215E-6d * Math.cos(5.81884137755d + (412.3710968744d * T))) + (1.02146E-6d * Math.cos(4.70974422803d + (95.9792272178d * T))) + (9.3078E-7d * Math.cos(1.43531270909d + (647.0108333148d * T))) + (7.2601E-7d * Math.cos(4.15395598507d + (117.3198682202d * T))) + (8.4347E-7d * Math.cos(2.63462379693d + (216.4804891757d * T))) + (6.2198E-7d * Math.cos(2.31239345505d + (440.8252848776d * T))) + (4.5145E-7d * Math.cos(4.37317047297d + (191.9584544356d * T))) + (4.9536E-7d * Math.cos(2.38854232908d + (209.3669421749d * T))) + (5.4829E-7d * Math.cos(0.30526468471d + (853.196381752d * T))) + (4.0498E-7d * Math.cos(1.83836569765d + (302.164775655d * T))) + (3.8089E-7d * Math.cos(5.94455115525d + (88.865680217d * T))) + (3.2243E-7d * Math.cos(4.01146349387d + (21.3406410024d * T))) + (4.0671E-7d * Math.cos(0.6884518321d + (522.5774180938d * T)));
    }

    private static double SaturnR4(double T) {
        return 0.0d + (1.20205E-5d * Math.cos(1.41499446465d + (220.4126424388d * T))) + (7.07796E-6d * Math.cos(1.16153570102d + (213.299095438d * T))) + (5.16121E-6d * Math.cos(6.2397356833d + (206.1855484372d * T))) + (4.26664E-6d * Math.cos(2.46924890293d + (7.1135470008d * T))) + (2.67736E-6d * Math.cos(0.18659206741d + (426.598190876d * T))) + (1.70171E-6d * Math.cos(5.95926972384d + (199.0720014364d * T))) + (1.45113E-6d * Math.cos(1.44211060143d + (227.5261894396d * T))) + (1.50339E-6d * Math.cos(0.4797016714d + (433.7117378768d * T))) + (1.21033E-6d * Math.cos(2.40527320817d + (14.2270940016d * T))) + (4.7332E-7d * Math.cos(5.56857488676d + (639.897286314d * T))) + (1.5745E-7d * Math.cos(2.90112466278d + (110.2063212194d * T))) + (1.6668E-7d * Math.cos(0.52920774279d + (440.8252848776d * T))) + (1.8954E-7d * Math.cos(5.85626429118d + (647.0108333148d * T))) + (1.4074E-7d * Math.cos(1.30343550656d + (412.3710968744d * T))) + (1.2708E-7d * Math.cos(2.09349305926d + (323.5054166574d * T))) + (1.4724E-7d * Math.cos(0.29905316786d + (419.4846438752d * T))) + (1.1133E-7d * Math.cos(2.4630482599d + (117.3198682202d * T))) + (1.132E-7d * Math.cos(0.21785507019d + (95.9792272178d * T))) + (9.233E-8d * Math.cos(2.28127318068d + (21.3406410024d * T))) + (9.246E-8d * Math.cos(1.5649631283d + (88.865680217d * T)));
    }

    private static double SaturnR5(double T) {
        return 0.0d + (1.28612E-6d * Math.cos(5.91282565136d + (220.4126424388d * T))) + (3.2273E-7d * Math.cos(0.69256228602d + (7.1135470008d * T))) + (2.6698E-7d * Math.cos(5.91428528629d + (227.5261894396d * T))) + (1.9923E-7d * Math.cos(0.67370653385d + (14.2270940016d * T))) + (2.0223E-7d * Math.cos(4.95136801768d + (433.7117378768d * T))) + (1.3537E-7d * Math.cos(1.45669521408d + (199.0720014364d * T))) + (1.4097E-7d * Math.cos(2.67074280191d + (206.1855484372d * T))) + (1.3364E-7d * Math.cos(4.5882699637d + (426.598190876d * T))) + (7.257E-8d * Math.cos(4.62966127155d + (213.299095438d * T))) + (4.876E-8d * Math.cos(3.61448275002d + (639.897286314d * T))) + (3.136E-8d * Math.cos(4.65661021909d + (191.9584544356d * T))) + (2.917E-8d * Math.cos(0.48665273315d + (323.5054166574d * T))) + (3.759E-8d * Math.cos(4.89624165044d + (440.8252848776d * T))) + (3.303E-8d * Math.cos(4.07190859545d + (647.0108333148d * T))) + (2.883E-8d * Math.cos(3.18003019204d + (419.4846438752d * T))) + (2.338E-8d * Math.cos(3.69553554327d + (88.865680217d * T))) + (1.95E-8d * Math.cos(5.3272924778d + (302.164775655d * T))) + (2.052E-8d * Math.cos(3.31663577368d + (95.9792272178d * T))) + (1.591E-8d * Math.cos(2.67009215574d + (853.196381752d * T))) + (2.028E-8d * Math.cos(0.56025552769d + (117.3198682202d * T)));
    }

    private static double UranusL0(double T) {
        return 0.0d + (5.48129294299d * Math.cos((0.0d * T) + 0.0d)) + (0.09260408252d * Math.cos(0.8910642153d + (74.7815985673d * T))) + (0.01504247826d * Math.cos(3.62719262195d + (1.4844727083d * T))) + (0.00365981718d * Math.cos(1.89962189068d + (73.297125859d * T))) + (0.00272328132d * Math.cos(3.35823710524d + (149.5631971346d * T))) + (7.0328499E-4d * Math.cos(5.39254431993d + (63.7358983034d * T))) + (6.8892609E-4d * Math.cos(6.09292489045d + (76.2660712756d * T))) + (6.1998592E-4d * Math.cos(2.26952040469d + (2.9689454166d * T))) + (6.1950714E-4d * Math.cos(2.85098907565d + (11.0457002639d * T))) + (2.6468869E-4d * Math.cos(3.14152087888d + (71.8126531507d * T))) + (2.5710505E-4d * Math.cos(6.11379842935d + (454.9093665273d * T))) + (2.1078897E-4d * Math.cos(4.36059465144d + (148.0787244263d * T))) + (1.7818665E-4d * Math.cos(1.74436982544d + (36.6485629295d * T))) + (1.4613471E-4d * Math.cos(4.73732047977d + (3.9321532631d * T))) + (1.1162535E-4d * Math.cos(5.82681993692d + (224.3447957019d * T))) + (1.0997934E-4d * Math.cos(0.48865493179d + (138.5174968707d * T))) + (9.527487E-5d * Math.cos(2.95516893093d + (35.1640902212d * T))) + (7.545543E-5d * Math.cos(5.23626440666d + (109.9456887885d * T))) + (4.22017E-5d * Math.cos(3.23328535514d + (70.8494453042d * T))) + (4.05185E-5d * Math.cos(2.27754158724d + (151.0476698429d * T))) + (3.354607E-5d * Math.cos(1.06549008887d + (4.4534181249d * T))) + (2.926671E-5d * Math.cos(4.62903695486d + (9.5612275556d * T))) + (3.490352E-5d * Math.cos(5.48305567292d + (146.594251718d * T))) + (3.144093E-5d * Math.cos(4.75199307603d + (77.7505439839d * T))) + (2.92241E-5d * Math.cos(5.3523674338d + (85.8272988312d * T))) + (2.27279E-5d * Math.cos(4.36600802756d + (70.3281804424d * T))) + (2.051209E-5d * Math.cos(1.51773563459d + (0.1118745846d * T))) + (2.148599E-5d * Math.cos(0.60745800902d + (38.1330356378d * T))) + (1.991726E-5d * Math.cos(4.92437290826d + (277.0349937414d * T))) + (1.376208E-5d * Math.cos(2.04281409054d + (65.2203710117d * T))) + (1.66691E-5d * Math.cos(3.62744580852d + (380.12776796d * T))) + (1.284183E-5d * Math.cos(3.11346336879d + (202.2533951741d * T))) + (1.150416E-5d * Math.cos(0.93344454002d + (3.1813937377d * T))) + (1.533223E-5d * Math.cos(2.58593414266d + (52.6901980395d * T))) + (1.281641E-5d * Math.cos(0.54269869505d + (222.8603229936d * T))) + (1.3721E-5d * Math.cos(4.19641615561d + (111.4301614968d * T))) + (1.220998E-5d * Math.cos(0.19901396193d + (108.4612160802d * T))) + (9.46195E-6d * Math.cos(1.19249463066d + (127.4717966068d * T))) + (1.150993E-5d * Math.cos(4.17898207045d + (33.6796175129d * T))) + (1.244342E-5d * Math.cos(0.91612680579d + (2.4476805548d * T))) + (1.072008E-5d * Math.cos(0.23564502877d + (62.2514255951d * T))) + (1.090461E-5d * Math.cos(1.77501638912d + (12.5301729722d * T))) + (7.07875E-6d * Math.cos(5.18285226584d + (213.299095438d * T))) + (6.53401E-6d * Math.cos(0.96586909116d + (78.7137518304d * T))) + (6.27562E-6d * Math.cos(0.18210181975d + (984.6003316219d * T))) + (5.24495E-6d * Math.cos(2.01276706996d + (299.1263942692d * T))) + (5.5937E-6d * Math.cos(3.35776737704d + (0.5212648618d * T))) + (6.06827E-6d * Math.cos(5.43209728952d + (529.6909650946d * T))) + (4.04891E-6d * Math.cos(5.98689011389d + (8.0767548473d * T))) + (4.67211E-6d * Math.cos(0.41484068933d + (145.1097790097d * T))) + (4.71288E-6d * Math.cos(1.40664336447d + (184.7272873558d * T))) + (4.83219E-6d * Math.cos(2.10553990154d + (0.9632078465d * T))) + (3.95614E-6d * Math.cos(5.87039580949d + (351.8165923087d * T))) + (4.33532E-6d * Math.cos(5.52142978255d + (183.2428146475d * T))) + (3.09885E-6d * Math.cos(5.83301304674d + (145.6310438715d * T))) + (3.78609E-6d * Math.cos(2.34975805006d + (56.6223513026d * T))) + (3.98996E-6d * Math.cos(0.33810765436d + (415.5524906121d * T))) + (3.00379E-6d * Math.cos(5.64353974146d + (22.0914005278d * T))) + (2.49229E-6d * Math.cos(4.74617120584d + (225.8292684102d * T))) + (2.39334E-6d * Math.cos(2.35045874708d + (137.0330241624d * T))) + (2.94172E-6d * Math.cos(5.83916826225d + (39.6175083461d * T))) + (2.1648E-6d * Math.cos(4.77847481363d + (340.7708920448d * T))) + (2.51792E-6d * Math.cos(1.63696775578d + (221.3758502853d * T))) + (2.19621E-6d * Math.cos(1.92212987979d + (67.6680515665d * T))) + (2.01963E-6d * Math.cos(1.29693040865d + (0.0481841098d * T))) + (2.24097E-6d * Math.cos(0.51574863468d + (84.3428261229d * T))) + (2.16549E-6d * Math.cos(6.14211862702d + (5.9378908332d * T))) + (2.22588E-6d * Math.cos(2.84309380331d + (0.2606324309d * T))) + (2.07828E-6d * Math.cos(5.5802057004d + (68.8437077341d * T))) + (1.87474E-6d * Math.cos(1.31924326253d + (0.1600586944d * T))) + (1.58028E-6d * Math.cos(0.73811997211d + (54.1746707478d * T))) + (1.99146E-6d * Math.cos(0.9563415501d + (152.5321425512d * T))) + (1.68648E-6d * Math.cos(5.87874000882d + (18.1592472647d * T))) + (1.703E-6d * Math.cos(3.67717520688d + (5.4166259714d * T))) + (1.93652E-6d * Math.cos(1.88800122606d + (456.3938392356d * T))) + (1.92998E-6d * Math.cos(0.91616058506d + (453.424893819d * T))) + (1.81934E-6d * Math.cos(3.53624029238d + (79.2350166922d * T))) + (1.73145E-6d * Math.cos(1.53860728054d + (160.6088973985d * T))) + (1.64588E-6d * Math.cos(1.42379714838d + (106.9767433719d * T))) + (1.71968E-6d * Math.cos(5.67952685533d + (219.891377577d * T))) + (1.62792E-6d * Math.cos(3.05029377666d + (112.9146342051d * T))) + (1.46653E-6d * Math.cos(1.26300172265d + (59.8037450403d * T))) + (1.39453E-6d * Math.cos(5.385977234d + (32.1951448046d * T))) + (1.38585E-6d * Math.cos(4.25994786673d + (909.8187330546d * T))) + (1.43058E-6d * Math.cos(1.29995487555d + (35.4247226521d * T))) + (1.2384E-6d * Math.cos(1.37359990336d + (7.1135470008d * T))) + (1.04414E-6d * Math.cos(5.02820888813d + (0.7507595254d * T))) + (1.03277E-6d * Math.cos(0.68095301267d + (14.977853527d * T))) + (9.4741E-7d * Math.cos(0.90674090409d + (74.6697239827d * T))) + (8.2978E-7d * Math.cos(2.92828718445d + (265.9892934775d * T))) + (1.10163E-6d * Math.cos(2.02685778976d + (554.0699874828d * T))) + (9.4226E-7d * Math.cos(3.9426632826d + (74.8934731519d * T))) + (7.9858E-7d * Math.cos(1.0144682918d + (6.592282139d * T))) + (1.09376E-6d * Math.cos(5.70581833286d + (77.962992305d * T)));
    }

    private static double UranusL1(double T) {
        return 0.0d + (75.02543121646d * Math.cos((0.0d * T) + 0.0d)) + (0.00154458244d * Math.cos(5.24201658072d + (74.7815985673d * T))) + (2.4456413E-4d * Math.cos(1.71255705309d + (1.4844727083d * T))) + (9.257828E-5d * Math.cos(0.42844639064d + (11.0457002639d * T))) + (8.265977E-5d * Math.cos(1.5022003511d + (63.7358983034d * T))) + (7.841715E-5d * Math.cos(1.31983607251d + (149.5631971346d * T))) + (3.899105E-5d * Math.cos(0.46483574024d + (3.9321532631d * T))) + (2.283777E-5d * Math.cos(4.17367533997d + (76.2660712756d * T))) + (1.9266E-5d * Math.cos(0.53013080152d + (2.9689454166d * T))) + (1.232727E-5d * Math.cos(1.58634458237d + (70.8494453042d * T))) + (7.91206E-6d * Math.cos(5.43641224143d + (3.1813937377d * T))) + (7.66954E-6d * Math.cos(1.99555409575d + (73.297125859d * T))) + (4.81671E-6d * Math.cos(2.98401996914d + (85.8272988312d * T))) + (4.49798E-6d * Math.cos(4.13826237508d + (138.5174968707d * T))) + (4.456E-6d * Math.cos(3.72300400331d + (224.3447957019d * T))) + (4.26554E-6d * Math.cos(4.73126059388d + (71.8126531507d * T))) + (3.47735E-6d * Math.cos(2.45372261286d + (9.5612275556d * T))) + (3.53752E-6d * Math.cos(2.58324496886d + (148.0787244263d * T))) + (3.17084E-6d * Math.cos(5.57855232072d + (52.6901980395d * T))) + (1.7992E-6d * Math.cos(5.68367730922d + (12.5301729722d * T))) + (1.71084E-6d * Math.cos(3.00060075287d + (78.7137518304d * T))) + (2.05585E-6d * Math.cos(2.36263144251d + (2.4476805548d * T))) + (1.58029E-6d * Math.cos(2.90931969498d + (0.9632078465d * T))) + (1.89068E-6d * Math.cos(4.20242881378d + (56.6223513026d * T))) + (1.5467E-6d * Math.cos(5.59083925605d + (4.4534181249d * T))) + (1.83762E-6d * Math.cos(0.28371004654d + (151.0476698429d * T))) + (1.43464E-6d * Math.cos(2.59049246726d + (62.2514255951d * T))) + (1.51984E-6d * Math.cos(2.9421732689d + (77.7505439839d * T))) + (1.53515E-6d * Math.cos(4.65186885939d + (35.1640902212d * T))) + (1.21452E-6d * Math.cos(4.1483920492d + (127.4717966068d * T))) + (1.15546E-6d * Math.cos(3.73224603791d + (65.2203710117d * T))) + (1.02022E-6d * Math.cos(4.18754517993d + (145.6310438715d * T))) + (1.01718E-6d * Math.cos(6.03385875009d + (0.1118745846d * T))) + (8.8202E-7d * Math.cos(3.99035787994d + (18.1592472647d * T))) + (8.7549E-7d * Math.cos(6.15520787584d + (202.2533951741d * T))) + (8.053E-7d * Math.cos(2.64124743934d + (22.0914005278d * T))) + (7.2047E-7d * Math.cos(6.04545933578d + (70.3281804424d * T))) + (6.857E-7d * Math.cos(4.05071895264d + (77.962992305d * T))) + (5.9173E-7d * Math.cos(3.70413919082d + (67.6680515665d * T))) + (4.7267E-7d * Math.cos(3.54312460519d + (351.8165923087d * T))) + (4.2534E-7d * Math.cos(5.72357370899d + (5.4166259714d * T))) + (4.4339E-7d * Math.cos(5.90865821911d + (7.1135470008d * T))) + (3.5605E-7d * Math.cos(3.29197259183d + (8.0767548473d * T))) + (3.5524E-7d * Math.cos(3.32784616138d + (71.6002048296d * T))) + (3.6116E-7d * Math.cos(5.89964278801d + (33.6796175129d * T))) + (3.0608E-7d * Math.cos(5.46414592601d + (160.6088973985d * T))) + (3.1454E-7d * Math.cos(5.62015632303d + (984.6003316219d * T))) + (3.8544E-7d * Math.cos(4.91519003848d + (222.8603229936d * T))) + (3.4996E-7d * Math.cos(5.08034112149d + (38.1330356378d * T))) + (3.0811E-7d * Math.cos(5.49591403863d + (59.8037450403d * T))) + (2.8947E-7d * Math.cos(4.51867390414d + (84.3428261229d * T))) + (2.6627E-7d * Math.cos(5.54127301037d + (131.4039498699d * T))) + (2.9866E-7d * Math.cos(1.65980844667d + (447.7958195265d * T))) + (2.9206E-7d * Math.cos(1.14722640419d + (462.0229135281d * T))) + (2.5753E-7d * Math.cos(4.99362028417d + (137.0330241624d * T))) + (2.5373E-7d * Math.cos(5.73584678604d + (380.12776796d * T))) + (2.1672E-7d * Math.cos(2.80556379586d + (69.3649725959d * T))) + (2.6605E-7d * Math.cos(6.14640604128d + (299.1263942692d * T)));
    }

    private static double UranusL2(double T) {
        return 0.0d + (5.3033277E-4d * Math.cos((0.0d * T) + 0.0d)) + (2.357636E-5d * Math.cos(2.26014661705d + (74.7815985673d * T))) + (7.69129E-6d * Math.cos(4.52561041823d + (11.0457002639d * T))) + (5.51533E-6d * Math.cos(3.25814281023d + (63.7358983034d * T))) + (5.41532E-6d * Math.cos(2.27573907424d + (3.9321532631d * T))) + (5.29473E-6d * Math.cos(4.92348433826d + (1.4844727083d * T))) + (2.57521E-6d * Math.cos(3.69059216858d + (3.1813937377d * T))) + (2.38835E-6d * Math.cos(5.85806638405d + (149.5631971346d * T))) + (1.81904E-6d * Math.cos(6.21763603405d + (70.8494453042d * T))) + (4.9401E-7d * Math.cos(6.03101301723d + (56.6223513026d * T))) + (5.3504E-7d * Math.cos(1.44225240953d + (76.2660712756d * T))) + (3.8222E-7d * Math.cos(1.78467827781d + (52.6901980395d * T))) + (4.4753E-7d * Math.cos(3.90904910523d + (2.4476805548d * T))) + (4.453E-7d * Math.cos(0.81152639478d + (85.8272988312d * T))) + (3.7403E-7d * Math.cos(4.46228598032d + (2.9689454166d * T))) + (3.3029E-7d * Math.cos(0.86388149962d + (9.5612275556d * T))) + (2.4292E-7d * Math.cos(2.10702559049d + (18.1592472647d * T))) + (2.9423E-7d * Math.cos(5.09818697708d + (73.297125859d * T))) + (2.2135E-7d * Math.cos(4.81730808582d + (78.7137518304d * T))) + (2.2491E-7d * Math.cos(5.99320728691d + (138.5174968707d * T))) + (1.7226E-7d * Math.cos(2.53537183199d + (145.6310438715d * T))) + (2.1392E-7d * Math.cos(2.39880709309d + (77.962992305d * T))) + (2.0578E-7d * Math.cos(2.16918786539d + (224.3447957019d * T))) + (1.6777E-7d * Math.cos(3.46631344086d + (12.5301729722d * T))) + (1.2012E-7d * Math.cos(0.01941361902d + (22.0914005278d * T))) + (1.0466E-7d * Math.cos(4.45556032593d + (62.2514255951d * T))) + (1.101E-7d * Math.cos(0.0849627437d + (127.4717966068d * T))) + (8.668E-8d * Math.cos(4.25550086984d + (7.1135470008d * T))) + (1.0476E-7d * Math.cos(5.16453084068d + (71.6002048296d * T))) + (7.16E-8d * Math.cos(1.24903906391d + (5.4166259714d * T))) + (8.387E-8d * Math.cos(5.50115930045d + (67.6680515665d * T))) + (6.087E-8d * Math.cos(5.44611674384d + (65.2203710117d * T))) + (6.013E-8d * Math.cos(4.51836836347d + (151.0476698429d * T))) + (5.718E-8d * Math.cos(1.8293391534d + (202.2533951741d * T))) + (6.109E-8d * Math.cos(3.36320161279d + (447.7958195265d * T))) + (6.003E-8d * Math.cos(5.72500086735d + (462.0229135281d * T)));
    }

    private static double UranusL3(double T) {
        return 0.0d + (1.20936E-6d * Math.cos(0.02418789918d + (74.7815985673d * T))) + (6.8064E-7d * Math.cos(4.12084267733d + (3.9321532631d * T))) + (5.2828E-7d * Math.cos(2.3896406126d + (11.0457002639d * T))) + (4.3754E-7d * Math.cos(2.95965039734d + (1.4844727083d * T))) + (4.53E-7d * Math.cos(2.0442379841d + (3.1813937377d * T))) + (4.5806E-7d * Math.cos((0.0d * T) + 0.0d)) + (2.4969E-7d * Math.cos(4.88741307918d + (63.7358983034d * T))) + (2.1061E-7d * Math.cos(4.54511486862d + (70.8494453042d * T))) + (1.9897E-7d * Math.cos(2.31320314136d + (149.5631971346d * T))) + (8.901E-8d * Math.cos(1.57548871761d + (56.6223513026d * T))) + (4.271E-8d * Math.cos(0.22777319552d + (18.1592472647d * T))) + (3.613E-8d * Math.cos(5.39244611308d + (76.2660712756d * T))) + (3.488E-8d * Math.cos(4.97622811775d + (85.8272988312d * T))) + (3.479E-8d * Math.cos(4.12969359977d + (52.6901980395d * T))) + (3.572E-8d * Math.cos(0.95052448578d + (77.962992305d * T))) + (2.328E-8d * Math.cos(0.85770961794d + (145.6310438715d * T))) + (2.696E-8d * Math.cos(0.37287796344d + (78.7137518304d * T))) + (1.946E-8d * Math.cos(2.67997393431d + (7.1135470008d * T))) + (2.156E-8d * Math.cos(5.65647821519d + (9.5612275556d * T)));
    }

    private static double UranusL4(double T) {
        return 0.0d + (1.13855E-6d * Math.cos(3.14159265359d + (0.0d * T))) + (5.599E-8d * Math.cos(4.57882424417d + (74.7815985673d * T))) + (3.203E-8d * Math.cos(0.34623003207d + (11.0457002639d * T))) + (1.217E-8d * Math.cos(3.42199121826d + (56.6223513026d * T)));
    }

    private static double UranusB0(double T) {
        return 0.0d + (0.01346277639d * Math.cos(2.61877810545d + (74.7815985673d * T))) + (6.2341405E-4d * Math.cos(5.08111175856d + (149.5631971346d * T))) + (6.1601203E-4d * Math.cos(3.14159265359d + (0.0d * T))) + (9.963744E-5d * Math.cos(1.61603876357d + (76.2660712756d * T))) + (9.926151E-5d * Math.cos(0.57630387917d + (73.297125859d * T))) + (3.259455E-5d * Math.cos(1.2611938596d + (224.3447957019d * T))) + (2.972318E-5d * Math.cos(2.24367035538d + (1.4844727083d * T))) + (2.010257E-5d * Math.cos(6.05550401088d + (148.0787244263d * T))) + (1.522172E-5d * Math.cos(0.27960386377d + (63.7358983034d * T))) + (9.24055E-6d * Math.cos(4.03822927853d + (151.0476698429d * T))) + (7.60624E-6d * Math.cos(6.14000431923d + (71.8126531507d * T))) + (4.20265E-6d * Math.cos(5.21279984788d + (11.0457002639d * T))) + (4.30668E-6d * Math.cos(3.55445034854d + (213.299095438d * T))) + (4.36843E-6d * Math.cos(3.38082524317d + (529.6909650946d * T))) + (5.22309E-6d * Math.cos(3.3208519477d + (138.5174968707d * T))) + (4.34625E-6d * Math.cos(0.34065281858d + (77.7505439839d * T))) + (4.6263E-6d * Math.cos(0.74256727574d + (85.8272988312d * T))) + (2.32649E-6d * Math.cos(2.25716421383d + (222.8603229936d * T))) + (2.15838E-6d * Math.cos(1.5912170494d + (38.1330356378d * T))) + (2.44698E-6d * Math.cos(0.78795150326d + (2.9689454166d * T))) + (1.79935E-6d * Math.cos(3.72487952673d + (299.1263942692d * T))) + (1.74895E-6d * Math.cos(1.23550262213d + (146.594251718d * T))) + (1.73667E-6d * Math.cos(1.93654269131d + (380.12776796d * T))) + (1.60368E-6d * Math.cos(5.33635436463d + (111.4301614968d * T))) + (1.44064E-6d * Math.cos(5.96239326415d + (35.1640902212d * T))) + (1.02049E-6d * Math.cos(2.61876256513d + (78.7137518304d * T))) + (1.16363E-6d * Math.cos(5.73877190007d + (70.8494453042d * T))) + (1.06441E-6d * Math.cos(0.94103112994d + (70.3281804424d * T)));
    }

    private static double UranusB1(double T) {
        return 0.0d + (0.00206366162d * Math.cos(4.12394311407d + (74.7815985673d * T))) + (8.56323E-5d * Math.cos(0.33819986165d + (149.5631971346d * T))) + (1.725703E-5d * Math.cos(2.12193159895d + (73.297125859d * T))) + (1.36886E-5d * Math.cos(3.06861722047d + (76.2660712756d * T))) + (1.374449E-5d * Math.cos((0.0d * T) + 0.0d)) + (3.99847E-6d * Math.cos(2.84767037795d + (224.3447957019d * T))) + (4.50639E-6d * Math.cos(3.77656180977d + (1.4844727083d * T))) + (3.07214E-6d * Math.cos(1.25456766737d + (148.0787244263d * T))) + (1.54336E-6d * Math.cos(3.78575467747d + (63.7358983034d * T))) + (1.10888E-6d * Math.cos(5.32888676461d + (138.5174968707d * T))) + (1.12432E-6d * Math.cos(5.57299891505d + (151.0476698429d * T))) + (8.3493E-7d * Math.cos(3.59152795558d + (71.8126531507d * T))) + (5.5573E-7d * Math.cos(3.40135416354d + (85.8272988312d * T))) + (4.1377E-7d * Math.cos(4.45476669141d + (78.7137518304d * T))) + (5.369E-7d * Math.cos(1.70455769943d + (77.7505439839d * T))) + (4.1912E-7d * Math.cos(1.21476607434d + (11.0457002639d * T))) + (3.1959E-7d * Math.cos(3.77446207748d + (222.8603229936d * T))) + (3.0297E-7d * Math.cos(2.56371683644d + (2.9689454166d * T))) + (2.6977E-7d * Math.cos(5.33695500294d + (213.299095438d * T))) + (2.6222E-7d * Math.cos(0.41620628369d + (380.12776796d * T)));
    }

    private static double UranusB2(double T) {
        return 0.0d + (9.211656E-5d * Math.cos(5.80044305785d + (74.7815985673d * T))) + (5.56926E-6d * Math.cos((0.0d * T) + 0.0d)) + (2.86265E-6d * Math.cos(2.17729776353d + (149.5631971346d * T))) + (9.4969E-7d * Math.cos(3.84237569809d + (73.297125859d * T))) + (4.5419E-7d * Math.cos(4.87822046064d + (76.2660712756d * T))) + (2.0107E-7d * Math.cos(5.46264485369d + (1.4844727083d * T))) + (1.4793E-7d * Math.cos(0.87983715652d + (138.5174968707d * T))) + (1.3963E-7d * Math.cos(5.07234043994d + (63.7358983034d * T))) + (1.4261E-7d * Math.cos(2.84517742687d + (148.0787244263d * T))) + (1.0122E-7d * Math.cos(5.00290894862d + (224.3447957019d * T))) + (8.299E-8d * Math.cos(6.26655615197d + (78.7137518304d * T)));
    }

    private static double UranusB3(double T) {
        return 0.0d + (2.67832E-6d * Math.cos(1.25097888291d + (74.7815985673d * T))) + (1.1048E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (6.154E-8d * Math.cos(4.00663614486d + (149.5631971346d * T))) + (3.361E-8d * Math.cos(5.77804694935d + (73.297125859d * T))) + (1.602E-8d * Math.cos(1.05657834344d + (63.7358983034d * T)));
    }

    private static double UranusB4(double T) {
        return 0.0d + (5.719E-8d * Math.cos(2.85499529315d + (74.7815985673d * T)));
    }

    private static double UranusR0(double T) {
        return 0.0d + (19.21264847881d * Math.cos((0.0d * T) + 0.0d)) + (0.88784984055d * Math.cos(5.60377526994d + (74.7815985673d * T))) + (0.03440835545d * Math.cos(0.32836098991d + (73.297125859d * T))) + (0.02055653495d * Math.cos(1.78295170028d + (149.5631971346d * T))) + (0.00649321851d * Math.cos(4.52247298119d + (76.2660712756d * T))) + (0.00602248144d * Math.cos(3.86003820462d + (63.7358983034d * T))) + (0.00496404171d * Math.cos(1.40139934716d + (454.9093665273d * T))) + (0.00338525522d * Math.cos(1.58002682946d + (138.5174968707d * T))) + (0.00243508222d * Math.cos(1.57086595074d + (71.8126531507d * T))) + (0.00190521915d * Math.cos(1.99809364502d + (1.4844727083d * T))) + (0.00161858251d * Math.cos(2.79137863469d + (148.0787244263d * T))) + (0.00143705902d * Math.cos(1.38368574483d + (11.0457002639d * T))) + (9.3192359E-4d * Math.cos(0.17437193645d + (36.6485629295d * T))) + (7.1424265E-4d * Math.cos(4.24509327405d + (224.3447957019d * T))) + (8.9805842E-4d * Math.cos(3.66105366329d + (109.9456887885d * T))) + (3.9009624E-4d * Math.cos(1.66971128869d + (70.8494453042d * T))) + (4.6677322E-4d * Math.cos(1.39976563936d + (35.1640902212d * T))) + (3.9025681E-4d * Math.cos(3.36234710692d + (277.0349937414d * T))) + (3.675516E-4d * Math.cos(3.88648934736d + (146.594251718d * T))) + (3.0348875E-4d * Math.cos(0.70100446346d + (151.0476698429d * T))) + (2.9156264E-4d * Math.cos(3.18056174556d + (77.7505439839d * T))) + (2.0471584E-4d * Math.cos(1.555889615d + (202.2533951741d * T))) + (2.562036E-4d * Math.cos(5.25656292802d + (380.12776796d * T))) + (2.5785805E-4d * Math.cos(3.78537741503d + (85.8272988312d * T))) + (2.2637152E-4d * Math.cos(0.72519137745d + (529.6909650946d * T))) + (2.0473163E-4d * Math.cos(2.79639811626d + (70.3281804424d * T))) + (1.7900561E-4d * Math.cos(0.55455488605d + (2.9689454166d * T))) + (1.2328151E-4d * Math.cos(5.96039150918d + (127.4717966068d * T))) + (1.4701566E-4d * Math.cos(4.90434406648d + (108.4612160802d * T))) + (1.1494701E-4d * Math.cos(0.43774027872d + (65.2203710117d * T))) + (1.5502809E-4d * Math.cos(5.35405037603d + (38.1330356378d * T))) + (1.0792699E-4d * Math.cos(1.42104858472d + (213.299095438d * T))) + (1.1696085E-4d * Math.cos(3.29825599114d + (3.9321532631d * T))) + (1.1959355E-4d * Math.cos(1.75044072173d + (984.6003316219d * T))) + (1.2896507E-4d * Math.cos(2.62154018241d + (111.4301614968d * T))) + (1.1852996E-4d * Math.cos(0.99342814582d + (52.6901980395d * T))) + (9.111446E-5d * Math.cos(4.99638600045d + (62.2514255951d * T))) + (8.42055E-5d * Math.cos(5.25350716616d + (222.8603229936d * T))) + (7.449125E-5d * Math.cos(0.79491905956d + (351.8165923087d * T))) + (8.402147E-5d * Math.cos(5.03877516489d + (415.5524906121d * T))) + (6.04637E-5d * Math.cos(5.67960948357d + (78.7137518304d * T))) + (5.524133E-5d * Math.cos(3.11499484161d + (9.5612275556d * T))) + (7.329454E-5d * Math.cos(3.9727752784d + (183.2428146475d * T))) + (5.444878E-5d * Math.cos(5.10575635361d + (145.1097790097d * T))) + (5.238103E-5d * Math.cos(2.62960141797d + (33.6796175129d * T))) + (4.079167E-5d * Math.cos(3.22064788674d + (340.7708920448d * T))) + (3.801606E-5d * Math.cos(6.10985558505d + (184.7272873558d * T))) + (3.919476E-5d * Math.cos(4.25015288873d + (39.6175083461d * T))) + (2.940492E-5d * Math.cos(2.14637460319d + (137.0330241624d * T))) + (3.781219E-5d * Math.cos(3.45840272873d + (456.3938392356d * T))) + (2.942239E-5d * Math.cos(0.42393808854d + (299.1263942692d * T))) + (3.686787E-5d * Math.cos(2.48718116535d + (453.424893819d * T))) + (3.101743E-5d * Math.cos(4.14031063896d + (219.891377577d * T))) + (2.962641E-5d * Math.cos(0.82977991995d + (56.6223513026d * T))) + (2.937799E-5d * Math.cos(3.6765745093d + (140.001969579d * T))) + (2.865128E-5d * Math.cos(0.30996903761d + (12.5301729722d * T))) + (2.538032E-5d * Math.cos(4.85457831993d + (131.4039498699d * T))) + (1.96251E-5d * Math.cos(5.24342224065d + (84.3428261229d * T))) + (2.36355E-5d * Math.cos(0.44253328372d + (554.0699874828d * T))) + (1.979394E-5d * Math.cos(6.12836181686d + (106.9767433719d * T))) + (2.182572E-5d * Math.cos(2.94040431638d + (305.3461693927d * T)));
    }

    private static double UranusR1(double T) {
        return 0.0d + (0.0147989637d * Math.cos(3.67205705317d + (74.7815985673d * T))) + (7.1212085E-4d * Math.cos(6.22601006675d + (63.7358983034d * T))) + (6.8626972E-4d * Math.cos(6.13411265052d + (149.5631971346d * T))) + (2.0857262E-4d * Math.cos(5.24625494219d + (11.0457002639d * T))) + (2.1468152E-4d * Math.cos(2.6017670427d + (76.2660712756d * T))) + (2.4059649E-4d * Math.cos(3.14159265359d + (0.0d * T))) + (1.1405346E-4d * Math.cos(0.01848461561d + (70.8494453042d * T))) + (7.496775E-5d * Math.cos(0.42360033283d + (73.297125859d * T))) + (4.2438E-5d * Math.cos(1.41692350371d + (85.8272988312d * T))) + (3.505936E-5d * Math.cos(2.58354048851d + (138.5174968707d * T))) + (3.228835E-5d * Math.cos(5.25499602896d + (3.9321532631d * T))) + (3.926694E-5d * Math.cos(3.15513991323d + (71.8126531507d * T))) + (3.06001E-5d * Math.cos(0.15321893225d + (1.4844727083d * T))) + (3.578446E-5d * Math.cos(2.31160668309d + (224.3447957019d * T))) + (2.564251E-5d * Math.cos(0.98076846352d + (148.0787244263d * T))) + (2.429445E-5d * Math.cos(3.99440122468d + (52.6901980395d * T))) + (1.644719E-5d * Math.cos(2.65349313124d + (127.4717966068d * T))) + (1.583766E-5d * Math.cos(1.43045619196d + (78.7137518304d * T))) + (1.413112E-5d * Math.cos(4.57461892062d + (202.2533951741d * T))) + (1.489525E-5d * Math.cos(2.67559167316d + (56.6223513026d * T))) + (1.403237E-5d * Math.cos(1.36985349744d + (77.7505439839d * T))) + (1.22822E-5d * Math.cos(1.04703640149d + (62.2514255951d * T))) + (1.508028E-5d * Math.cos(5.05996325425d + (151.0476698429d * T))) + (9.92085E-6d * Math.cos(2.17168865909d + (65.2203710117d * T))) + (1.032731E-5d * Math.cos(0.26459059027d + (131.4039498699d * T))) + (8.61867E-6d * Math.cos(5.05530802218d + (351.8165923087d * T))) + (7.44445E-6d * Math.cos(3.07640148939d + (35.1640902212d * T))) + (6.04362E-6d * Math.cos(0.90717667985d + (984.6003316219d * T))) + (6.46851E-6d * Math.cos(4.4729042291d + (70.3281804424d * T))) + (5.7471E-6d * Math.cos(3.23070708457d + (447.7958195265d * T))) + (6.8747E-6d * Math.cos(2.49912565674d + (77.962992305d * T))) + (6.23602E-6d * Math.cos(0.8625307382d + (9.5612275556d * T))) + (5.27794E-6d * Math.cos(5.15136007084d + (2.9689454166d * T))) + (5.61839E-6d * Math.cos(2.7177815898d + (462.0229135281d * T))) + (5.30364E-6d * Math.cos(5.91655309045d + (213.299095438d * T)));
    }

    private static double UranusR2(double T) {
        return 0.0d + (2.2439904E-4d * Math.cos(0.6995311876d + (74.7815985673d * T))) + (4.727037E-5d * Math.cos(1.69901641488d + (63.7358983034d * T))) + (1.681903E-5d * Math.cos(4.64833551727d + (70.8494453042d * T))) + (1.433755E-5d * Math.cos(3.52119917947d + (149.5631971346d * T))) + (1.649559E-5d * Math.cos(3.0966007898d + (11.0457002639d * T))) + (7.70188E-6d * Math.cos((0.0d * T) + 0.0d)) + (4.61009E-6d * Math.cos(0.76676632849d + (3.9321532631d * T))) + (5.00429E-6d * Math.cos(6.17229032223d + (76.2660712756d * T))) + (3.90371E-6d * Math.cos(4.49605283502d + (56.6223513026d * T))) + (3.89945E-6d * Math.cos(5.52673426377d + (85.8272988312d * T))) + (2.92097E-6d * Math.cos(0.20389012095d + (52.6901980395d * T))) + (2.72898E-6d * Math.cos(3.84707823651d + (138.5174968707d * T))) + (2.86579E-6d * Math.cos(3.5335768327d + (73.297125859d * T))) + (2.05449E-6d * Math.cos(3.24758017121d + (78.7137518304d * T))) + (2.19674E-6d * Math.cos(1.96418942891d + (131.4039498699d * T))) + (2.15788E-6d * Math.cos(0.84812474187d + (77.962992305d * T))) + (1.28834E-6d * Math.cos(2.08146849515d + (3.1813937377d * T))) + (1.48554E-6d * Math.cos(4.89840863841d + (127.4717966068d * T)));
    }

    private static double UranusR3(double T) {
        return 0.0d + (1.164382E-5d * Math.cos(4.73453291602d + (74.7815985673d * T))) + (2.12367E-6d * Math.cos(3.34255734999d + (63.7358983034d * T))) + (1.96408E-6d * Math.cos(2.98004616318d + (70.8494453042d * T))) + (1.04527E-6d * Math.cos(0.95807937648d + (11.0457002639d * T))) + (7.1681E-7d * Math.cos(0.02528455665d + (56.6223513026d * T))) + (7.254E-7d * Math.cos(0.99701907912d + (149.5631971346d * T))) + (5.4875E-7d * Math.cos(2.59436811267d + (3.9321532631d * T))) + (3.4029E-7d * Math.cos(3.81553325635d + (76.2660712756d * T))) + (3.2081E-7d * Math.cos(3.5982517784d + (131.4039498699d * T))) + (2.9641E-7d * Math.cos(3.44111535957d + (85.8272988312d * T))) + (3.6377E-7d * Math.cos(5.65035573017d + (77.962992305d * T)));
    }

    private static double UranusR4(double T) {
        return 0.0d + (5.2996E-7d * Math.cos(3.00838033088d + (74.7815985673d * T))) + (9.887E-8d * Math.cos(1.91399083603d + (56.6223513026d * T)));
    }

    private static double NeptuneL0(double T) {
        return 0.0d + (5.31188633047d * Math.cos((0.0d * T) + 0.0d)) + (0.01798475509d * Math.cos(2.9010127305d + (38.1330356378d * T))) + (0.01019727662d * Math.cos(0.4858092366d + (1.4844727083d * T))) + (0.00124531845d * Math.cos(4.83008090682d + (36.6485629295d * T))) + (4.206445E-4d * Math.cos(5.41054991607d + (2.9689454166d * T))) + (3.7714589E-4d * Math.cos(6.09221834946d + (35.1640902212d * T))) + (3.3784734E-4d * Math.cos(1.24488865578d + (76.2660712756d * T))) + (1.6482741E-4d * Math.cos(7.729261E-5d + (491.5579294568d * T))) + (9.198582E-5d * Math.cos(4.93747059924d + (39.6175083461d * T))) + (8.994249E-5d * Math.cos(0.27462142569d + (175.1660598002d * T))) + (4.216235E-5d * Math.cos(1.98711914364d + (73.297125859d * T))) + (3.364818E-5d * Math.cos(1.03590121818d + (33.6796175129d * T))) + (2.2848E-5d * Math.cos(4.20606932559d + (4.4534181249d * T))) + (1.433512E-5d * Math.cos(2.78340432711d + (74.7815985673d * T))) + (9.0024E-6d * Math.cos(2.07606702418d + (109.9456887885d * T))) + (7.44996E-6d * Math.cos(3.19032530145d + (71.8126531507d * T))) + (5.06206E-6d * Math.cos(5.74785370252d + (114.3991069134d * T))) + (3.99552E-6d * Math.cos(0.34972342569d + (1021.2488945514d * T))) + (3.45195E-6d * Math.cos(3.46186210169d + (41.1019810544d * T))) + (3.06338E-6d * Math.cos(0.49684039897d + (0.5212648618d * T))) + (2.87322E-6d * Math.cos(4.50523446022d + (0.0481841098d * T))) + (3.23004E-6d * Math.cos(2.24815188609d + (32.1951448046d * T))) + (3.40323E-6d * Math.cos(3.30369900416d + (77.7505439839d * T))) + (2.66605E-6d * Math.cos(4.88932609483d + (0.9632078465d * T))) + (2.27079E-6d * Math.cos(1.79713054538d + (453.424893819d * T))) + (2.44722E-6d * Math.cos(1.24693337933d + (9.5612275556d * T))) + (2.32887E-6d * Math.cos(2.50459795017d + (137.0330241624d * T))) + (2.8217E-6d * Math.cos(2.24565579693d + (146.594251718d * T))) + (2.51941E-6d * Math.cos(5.78166597292d + (388.4651552382d * T))) + (1.5018E-6d * Math.cos(2.99706110414d + (5.9378908332d * T))) + (1.70404E-6d * Math.cos(3.3239063065d + (108.4612160802d * T))) + (1.51401E-6d * Math.cos(2.1915309428d + (33.9402499438d * T))) + (1.48295E-6d * Math.cos(0.85948986145d + (111.4301614968d * T))) + (1.18672E-6d * Math.cos(3.67706204305d + (2.4476805548d * T))) + (1.01821E-6d * Math.cos(5.70539236951d + (0.1118745846d * T))) + (9.7873E-7d * Math.cos(2.80518260528d + (8.0767548473d * T))) + (1.03054E-6d * Math.cos(4.40441222d + (70.3281804424d * T))) + (1.03305E-6d * Math.cos(0.04078966679d + (0.2606324309d * T))) + (1.093E-6d * Math.cos(2.41599378049d + (183.2428146475d * T)));
    }

    private static double NeptuneL1(double T) {
        return 0.0d + (38.37687716731d * Math.cos((0.0d * T) + 0.0d)) + (1.6604187E-4d * Math.cos(4.86319129565d + (1.4844727083d * T))) + (1.5807148E-4d * Math.cos(2.27923488532d + (38.1330356378d * T))) + (3.334701E-5d * Math.cos(3.6819967602d + (76.2660712756d * T))) + (1.30584E-5d * Math.cos(3.67320813491d + (2.9689454166d * T))) + (6.04832E-6d * Math.cos(1.50477747549d + (35.1640902212d * T))) + (1.78623E-6d * Math.cos(3.45318524147d + (39.6175083461d * T))) + (1.06537E-6d * Math.cos(2.45126138334d + (4.4534181249d * T))) + (1.05747E-6d * Math.cos(2.7547932655d + (33.6796175129d * T))) + (7.2684E-7d * Math.cos(5.48724732699d + (36.6485629295d * T))) + (5.7069E-7d * Math.cos(5.2164980497d + (0.5212648618d * T))) + (5.7355E-7d * Math.cos(1.85767603384d + (114.3991069134d * T))) + (3.5368E-7d * Math.cos(4.51676827545d + (74.7815985673d * T))) + (3.2216E-7d * Math.cos(5.9041148968d + (77.7505439839d * T))) + (2.9871E-7d * Math.cos(3.67043294114d + (388.4651552382d * T))) + (2.8866E-7d * Math.cos(5.16877529164d + (9.5612275556d * T))) + (2.8742E-7d * Math.cos(5.16732589024d + (2.4476805548d * T))) + (2.5507E-7d * Math.cos(5.24526281928d + (168.0525127994d * T)));
    }

    private static double NeptuneL2(double T) {
        return 0.0d + (5.3892649E-4d * Math.cos((0.0d * T) + 0.0d)) + (2.81251E-6d * Math.cos(1.19084538887d + (38.1330356378d * T))) + (2.95693E-6d * Math.cos(1.85520292248d + (1.4844727083d * T))) + (2.7019E-6d * Math.cos(5.72143228148d + (76.2660712756d * T))) + (2.3023E-7d * Math.cos(1.21035596452d + (2.9689454166d * T))) + (7.333E-8d * Math.cos(0.5403330683d + (2.4476805548d * T))) + (9.057E-8d * Math.cos(4.42544992035d + (35.1640902212d * T)));
    }

    private static double NeptuneL3(double T) {
        return 0.0d + (3.1254E-7d * Math.cos((0.0d * T) + 0.0d)) + (1.2461E-7d * Math.cos(6.04431418812d + (1.4844727083d * T))) + (1.4541E-7d * Math.cos(1.35337075856d + (76.2660712756d * T))) + (1.1547E-7d * Math.cos(6.11257808366d + (38.1330356378d * T)));
    }

    private static double NeptuneL4(double T) {
        return 0.0d + (1.13998E-6d * Math.cos(3.14159265359d + (0.0d * T)));
    }

    private static double NeptuneB0(double T) {
        return 0.0d + (0.03088622933d * Math.cos(1.44104372626d + (38.1330356378d * T))) + (2.7780087E-4d * Math.cos(5.91271882843d + (76.2660712756d * T))) + (2.7623609E-4d * Math.cos((0.0d * T) + 0.0d)) + (1.535549E-4d * Math.cos(2.52123799481d + (36.6485629295d * T))) + (1.5448133E-4d * Math.cos(3.50877080888d + (39.6175083461d * T))) + (1.999919E-5d * Math.cos(1.50998669505d + (74.7815985673d * T))) + (1.96754E-5d * Math.cos(4.37778195768d + (1.4844727083d * T))) + (1.015137E-5d * Math.cos(3.21561035875d + (35.1640902212d * T))) + (6.05767E-6d * Math.cos(2.80246601405d + (73.297125859d * T))) + (5.94878E-6d * Math.cos(2.12892708114d + (41.1019810544d * T))) + (5.88805E-6d * Math.cos(3.18655882497d + (2.9689454166d * T))) + (4.0183E-6d * Math.cos(4.16883287237d + (114.3991069134d * T))) + (2.54333E-6d * Math.cos(3.27120499438d + (453.424893819d * T))) + (2.61647E-6d * Math.cos(3.76722704749d + (213.299095438d * T))) + (2.79964E-6d * Math.cos(1.68165309699d + (77.7505439839d * T))) + (2.0559E-6d * Math.cos(4.25652348864d + (529.6909650946d * T))) + (1.40455E-6d * Math.cos(3.52969556376d + (137.0330241624d * T)));
    }

    private static double NeptuneB1(double T) {
        return 0.0d + (0.00227279214d * Math.cos(3.8079308987d + (38.1330356378d * T))) + (1.80312E-5d * Math.cos(1.97576485377d + (76.2660712756d * T))) + (1.385733E-5d * Math.cos(4.82555548018d + (36.6485629295d * T))) + (1.4333E-5d * Math.cos(3.14159265359d + (0.0d * T))) + (1.073298E-5d * Math.cos(6.08054240712d + (39.6175083461d * T))) + (1.47903E-6d * Math.cos(3.85766231348d + (74.7815985673d * T))) + (1.36448E-6d * Math.cos(0.47764957338d + (1.4844727083d * T))) + (7.0285E-7d * Math.cos(6.18782052139d + (35.1640902212d * T))) + (5.1899E-7d * Math.cos(5.05221791891d + (73.297125859d * T))) + (3.7273E-7d * Math.cos(4.89476629246d + (41.1019810544d * T))) + (4.2568E-7d * Math.cos(0.30721737205d + (114.3991069134d * T))) + (3.7104E-7d * Math.cos(5.75999349109d + (2.9689454166d * T))) + (2.6399E-7d * Math.cos(5.21566335936d + (213.299095438d * T)));
    }

    private static double NeptuneB2(double T) {
        return 0.0d + (9.690766E-5d * Math.cos(5.57123750291d + (38.1330356378d * T))) + (7.8815E-7d * Math.cos(3.62705474219d + (76.2660712756d * T))) + (7.1523E-7d * Math.cos(0.4547668858d + (36.6485629295d * T))) + (5.8646E-7d * Math.cos(3.14159265359d + (0.0d * T))) + (2.9915E-7d * Math.cos(1.60671721861d + (39.6175083461d * T))) + (6.472E-8d * Math.cos(5.60736756575d + (74.7815985673d * T))) + (5.8E-8d * Math.cos(2.25341847151d + (1.4844727083d * T)));
    }

    private static double NeptuneB3(double T) {
        return 0.0d + (2.73423E-6d * Math.cos(1.01688979072d + (38.1330356378d * T))) + (2.274E-8d * Math.cos(2.36805657126d + (36.6485629295d * T))) + (2.029E-8d * Math.cos(5.33364321342d + (76.2660712756d * T))) + (2.393E-8d * Math.cos((0.0d * T) + 0.0d));
    }

    private static double NeptuneB4(double T) {
        return 0.0d + (5.728E-8d * Math.cos(2.66872693322d + (38.1330356378d * T)));
    }

    private static double NeptuneR0(double T) {
        return 0.0d + (30.07013206102d * Math.cos((0.0d * T) + 0.0d)) + (0.2706225949d * Math.cos(1.3299945893d + (38.1330356378d * T))) + (0.01691764281d * Math.cos(3.25186138896d + (36.6485629295d * T))) + (0.00807830737d * Math.cos(5.18592836167d + (1.4844727083d * T))) + (0.00537760613d * Math.cos(4.52113902845d + (35.1640902212d * T))) + (0.00495725642d * Math.cos(1.57105654815d + (491.5579294568d * T))) + (0.0027457197d * Math.cos(1.84552256801d + (175.1660598002d * T))) + (0.00135134095d * Math.cos(3.37220607384d + (39.6175083461d * T))) + (0.00121801825d * Math.cos(5.79754444303d + (76.2660712756d * T))) + (0.00100895397d * Math.cos(0.37702748681d + (73.297125859d * T))) + (6.9791722E-4d * Math.cos(3.79617226928d + (2.9689454166d * T))) + (4.6687838E-4d * Math.cos(5.74937810094d + (33.6796175129d * T))) + (2.4593778E-4d * Math.cos(0.50801728204d + (109.9456887885d * T))) + (1.6939242E-4d * Math.cos(1.59422166991d + (71.8126531507d * T))) + (1.4229686E-4d * Math.cos(1.07786112902d + (74.7815985673d * T))) + (1.2011825E-4d * Math.cos(1.92062131635d + (1021.2488945514d * T))) + (8.394731E-5d * Math.cos(0.67816895547d + (146.594251718d * T))) + (7.5718E-5d * Math.cos(1.07149263431d + (388.4651552382d * T))) + (5.720852E-5d * Math.cos(2.59059512267d + (4.4534181249d * T))) + (4.839672E-5d * Math.cos(1.9068599107d + (41.1019810544d * T))) + (4.483492E-5d * Math.cos(2.90573457534d + (529.6909650946d * T))) + (4.270202E-5d * Math.cos(3.41343865825d + (453.424893819d * T))) + (4.35379E-5d * Math.cos(0.6798566237d + (32.1951448046d * T))) + (4.420804E-5d * Math.cos(1.74993796503d + (108.4612160802d * T))) + (2.881063E-5d * Math.cos(1.98600105123d + (137.0330241624d * T))) + (2.635535E-5d * Math.cos(3.09755943422d + (213.299095438d * T))) + (3.38093E-5d * Math.cos(0.84810683275d + (183.2428146475d * T))) + (2.878942E-5d * Math.cos(3.67415901855d + (350.3321196004d * T))) + (2.306293E-5d * Math.cos(2.80962935724d + (70.3281804424d * T))) + (2.530149E-5d * Math.cos(5.79839567009d + (490.0734567485d * T))) + (2.523132E-5d * Math.cos(0.48630800015d + (493.0424021651d * T))) + (2.087303E-5d * Math.cos(0.61858378281d + (33.9402499438d * T)));
    }

    private static double NeptuneR1(double T) {
        return 0.0d + (0.00236338502d * Math.cos(0.70498011235d + (38.1330356378d * T))) + (1.3220279E-4d * Math.cos(3.32015499895d + (1.4844727083d * T))) + (8.621863E-5d * Math.cos(6.2162895163d + (35.1640902212d * T))) + (2.70174E-5d * Math.cos(1.88140666779d + (39.6175083461d * T))) + (2.15315E-5d * Math.cos(5.16873840979d + (76.2660712756d * T))) + (2.154735E-5d * Math.cos(2.09431198086d + (2.9689454166d * T))) + (1.463924E-5d * Math.cos(1.18417031047d + (33.6796175129d * T))) + (1.603165E-5d * Math.cos((0.0d * T) + 0.0d)) + (1.135773E-5d * Math.cos(3.91891199655d + (36.6485629295d * T))) + (8.9765E-6d * Math.cos(5.24122933533d + (388.4651552382d * T))) + (7.89908E-6d * Math.cos(0.5331548458d + (168.0525127994d * T))) + (7.6003E-6d * Math.cos(0.02051033644d + (182.279606801d * T))) + (6.07183E-6d * Math.cos(1.0770650035d + (1021.2488945514d * T))) + (5.71622E-6d * Math.cos(3.40060785432d + (484.444382456d * T))) + (5.6079E-6d * Math.cos(2.88685815667d + (498.6714764576d * T)));
    }

    private static double NeptuneR2(double T) {
        return 0.0d + (4.247412E-5d * Math.cos(5.89910679117d + (38.1330356378d * T))) + (2.1757E-6d * Math.cos(0.3458182908d + (1.4844727083d * T))) + (1.63025E-6d * Math.cos(2.2387294713d + (168.0525127994d * T))) + (1.56285E-6d * Math.cos(4.59414467342d + (182.279606801d * T))) + (1.1794E-6d * Math.cos(5.10295026024d + (484.444382456d * T))) + (1.12429E-6d * Math.cos(1.19000583596d + (498.6714764576d * T))) + (1.27141E-6d * Math.cos(2.84786298079d + (35.1640902212d * T))) + (9.9467E-7d * Math.cos(3.41578558739d + (175.1660598002d * T)));
    }

    private static double NeptuneR3(double T) {
        return 0.0d + (1.66297E-6d * Math.cos(4.55243893489d + (38.1330356378d * T)));
    }

    private static double MercuryOppositionCorrection(double T, double M) {
        return 0.0d + 0.0545d + (2.0E-4d * T) + ((-6.2008d + (0.0074d * T) + (3.0E-5d * T * T)) * MathExt.sin(M)) + (((-3.275d - (0.0197d * T)) + (1.0E-5d * T * T)) * MathExt.cos(M)) + (((0.4737d - (0.0052d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + ((0.8111d + (0.0033d * T) + (2.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + ((0.0037d + (0.0018d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((-0.1768d + (0.0d * T) + (1.0E-5d * T * T)) * MathExt.cos(3.0d * M)) + (((-0.0211d - (4.0E-4d * T)) - ((0.0d * T) * T)) * MathExt.sin(4.0d * M)) + (((0.0326d - (3.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + (((0.0083d - (1.0E-4d * T)) - ((0.0d * T) * T)) * MathExt.sin(5.0d * M)) + ((-0.004d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MercuryConjunctionCorrection(double T, double M) {
        return 0.0d + (-0.0548d - (2.0E-4d * T)) + (((7.3894d + (0.01d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(M)) + (((3.22d + (0.0197d * T)) - ((1.0E-5d * T) * T)) * MathExt.cos(M)) + (((0.8383d - (0.0064d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + (((0.9666d + (0.0039d * T)) - ((3.0E-5d * T) * T)) * MathExt.cos(2.0d * M)) + (((0.077d - (0.0026d * T)) - ((0.0d * T) * T)) * MathExt.sin(3.0d * M)) + (((0.2758d + (2.0E-4d * T)) - ((2.0E-5d * T) * T)) * MathExt.cos(3.0d * M)) + (((-0.0128d - (8.0E-4d * T)) - ((0.0d * T) * T)) * MathExt.sin(4.0d * M)) + (((0.0734d - (4.0E-4d * T)) + (1.0E-5d * T * T)) * MathExt.cos(4.0d * M)) + (((-0.0122d - (2.0E-4d * T)) - ((0.0d * T) * T)) * MathExt.sin(5.0d * M)) + (((0.0173d - (2.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MercuryEasternElongationCorrection(double T, double M) {
        return 0.0d + -21.6101d + (2.0E-4d * T) + (((-1.9803d - (0.006d * T)) + (1.0E-5d * T * T)) * MathExt.sin(M)) + (((1.4151d - (0.0072d * T)) - ((1.0E-5d * T) * T)) * MathExt.cos(M)) + (((0.5528d - (5.0E-4d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + ((0.2905d + (0.0034d * T) + (1.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((-0.1121d - (1.0E-4d * T)) + (1.0E-4d * T * T)) * MathExt.sin(3.0d * M)) + (((-0.0098d - (0.0015d * T)) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + ((0.0192d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(4.0d * M)) + ((0.0111d + (4.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + ((-0.0061d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(5.0d * M)) + (((-0.0032d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MercuryEasternElongation(double T, double M) {
        return 0.0d + 22.4697d + ((-4.2666d + (0.0054d * T) + (2.0E-5d * T * T)) * MathExt.sin(M)) + (((-1.8537d - (0.0137d * T)) + (0.0d * T * T)) * MathExt.cos(M)) + (((0.3598d + (8.0E-4d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + ((-0.068d + (0.0026d * T) + (0.0d * T * T)) * MathExt.cos(2.0d * M)) + (((-0.0524d - (3.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + (((0.0052d - (6.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + ((0.0107d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(4.0d * M)) + ((-0.0013d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + ((-0.0021d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(5.0d * M)) + ((3.0E-4d + (0.0d * T) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MercuryWesternElongationCorrection(double T, double M) {
        return 0.0d + (21.6249d - (2.0E-4d * T)) + ((0.1306d + (0.0065d * T) + (0.0d * T * T)) * MathExt.sin(M)) + (((-2.7661d - (0.0011d * T)) + (1.0E-5d * T * T)) * MathExt.cos(M)) + (((0.2438d - (0.0024d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + ((0.5767d + (0.0023d * T) + (0.0d * T * T)) * MathExt.cos(2.0d * M)) + ((0.1041d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((-0.0184d + (7.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + (((-0.0051d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(4.0d * M)) + ((0.0048d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + ((0.0026d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(5.0d * M)) + ((0.0037d + (0.0d * T) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MercuryWesternElongation(double T, double M) {
        return 0.0d + (22.4143d - (1.0E-4d * T)) + (((4.3651d - (0.0048d * T)) - ((2.0E-5d * T) * T)) * MathExt.sin(M)) + (((2.3787d - (0.0121d * T)) - ((1.0E-5d * T) * T)) * MathExt.cos(M)) + ((0.2674d + (0.0022d * T) + (0.0d * T * T)) * MathExt.sin(2.0d * M)) + ((-0.3873d + (8.0E-4d * T) + (1.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((-0.0369d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + (((0.0017d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + ((0.0059d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(4.0d * M)) + ((0.0061d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + ((7.0E-4d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(5.0d * M)) + ((-0.0011d + (0.0d * T) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double VenusOppositionCorrection(double T, double M) {
        return 0.0d + ((-0.0096d + (2.0E-4d * T)) - ((1.0E-5d * T) * T)) + (((2.0009d - (0.0033d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(M)) + (((0.598d - (0.0104d * T)) + (1.0E-5d * T * T)) * MathExt.cos(M)) + (((0.0967d - (0.0018d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + (((0.0913d + (9.0E-4d * T)) - ((2.0E-5d * T) * T)) * MathExt.cos(2.0d * M)) + (((0.0046d - (2.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((0.0079d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(3.0d * M));
    }

    private static double VenusConjunctionCorrection(double T, double M) {
        return 0.0d + ((0.0099d - (2.0E-4d * T)) - ((1.0E-5d * T) * T)) + (((4.1991d - (0.0121d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(M)) + (((-0.5095d + (0.0102d * T)) - ((2.0E-5d * T) * T)) * MathExt.cos(M)) + (((0.25d - (0.0028d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + (((0.0063d + (0.0025d * T)) - ((2.0E-5d * T) * T)) * MathExt.cos(2.0d * M)) + (((0.0232d - (5.0E-4d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(3.0d * M)) + ((0.0031d + (4.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(3.0d * M));
    }

    private static double VenusEasternElongationCorrection(double T, double M) {
        return 0.0d + ((-70.76d + (2.0E-4d * T)) - ((1.0E-5d * T) * T)) + (((1.0282d - (0.001d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(M)) + (((0.2761d - (0.006d * T)) + (0.0d * T * T)) * MathExt.cos(M)) + (((-0.0438d - (0.0023d * T)) + (2.0E-5d * T * T)) * MathExt.sin(2.0d * M)) + (((0.166d - (0.0037d * T)) - ((4.0E-5d * T) * T)) * MathExt.cos(2.0d * M)) + ((0.0036d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((-0.0011d + (0.0d * T) + (1.0E-5d * T * T)) * MathExt.cos(3.0d * M));
    }

    private static double VenusEasternElongation(double T, double M) {
        return 0.0d + 46.3173d + (1.0E-4d * T) + (((0.6916d - (0.0024d * T)) + (0.0d * T * T)) * MathExt.sin(M)) + (((0.6676d - (0.0045d * T)) + (0.0d * T * T)) * MathExt.cos(M)) + (((0.0309d - (2.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(2.0d * M)) + (((0.0036d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(2.0d * M));
    }

    private static double VenusWesternElongationCorrection(double T, double M) {
        return 0.0d + ((70.7462d + (0.0d * T)) - ((1.0E-5d * T) * T)) + (((1.1218d - (0.0025d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(M)) + (((0.4538d - (0.0066d * T)) + (0.0d * T * T)) * MathExt.cos(M)) + (((0.132d + (0.002d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + ((-0.0702d + (0.0022d * T) + (4.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((0.0062d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((0.0015d + (0.0d * T) + (1.0E-5d * T * T)) * MathExt.cos(3.0d * M));
    }

    private static double VenusWesternElongation(double T, double M) {
        return 0.0d + 46.3245d + (((-0.5366d - (3.0E-4d * T)) + (1.0E-5d * T * T)) * MathExt.sin(M)) + (((0.3097d + (0.0016d * T)) - ((1.0E-5d * T) * T)) * MathExt.cos(M)) + ((-0.0163d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(2.0d * M)) + ((-0.0075d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(2.0d * M));
    }

    private static double MarsOppositionCorrection(double T, double M) {
        return 0.0d + -0.3088d + (2.0E-5d * T * T) + ((-17.6965d + (0.0363d * T) + (5.0E-5d * T * T)) * MathExt.sin(M)) + (((18.3131d + (0.0467d * T)) - ((6.0E-5d * T) * T)) * MathExt.cos(M)) + (((-0.2162d - (0.0198d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + (((-4.5028d - (0.0019d * T)) + (7.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((0.8987d + (0.0058d * T)) - ((2.0E-5d * T) * T)) * MathExt.sin(3.0d * M)) + (((0.7666d + (0.005d * T)) - ((3.0E-5d * T) * T)) * MathExt.cos(3.0d * M)) + (((-0.3636d - (1.0E-4d * T)) + (2.0E-5d * T * T)) * MathExt.sin(4.0d * M)) + ((0.0402d + (0.0032d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + (((0.0737d - (8.0E-4d * T)) - ((0.0d * T) * T)) * MathExt.sin(5.0d * M)) + (((-0.098d - (0.0011d * T)) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double MarsConjunctionCorrection(double T, double M) {
        return 0.0d + (0.3102d - (1.0E-4d * T)) + (1.0E-5d * T * T) + (((9.7273d - (0.0156d * T)) + (1.0E-5d * T * T)) * MathExt.sin(M)) + (((-18.3195d - (0.0467d * T)) + (9.0E-5d * T * T)) * MathExt.cos(M)) + (((-1.6488d - (0.0133d * T)) + (1.0E-5d * T * T)) * MathExt.sin(2.0d * M)) + (((-2.6117d - (0.002d * T)) + (4.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((-0.6827d - (0.0026d * T)) + (1.0E-5d * T * T)) * MathExt.sin(3.0d * M)) + ((0.0281d + (0.0035d * T) + (1.0E-5d * T * T)) * MathExt.cos(3.0d * M)) + ((-0.0823d + (6.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(4.0d * M)) + ((0.1584d + (0.0013d * T) + (0.0d * T * T)) * MathExt.cos(4.0d * M)) + ((0.027d + (5.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(5.0d * M)) + ((0.0433d + (0.0d * T) + (0.0d * T * T)) * MathExt.cos(5.0d * M));
    }

    private static double JupiterOppositionCorrection(double T, double M) {
        double a = 82.74d + (40.76d * T);
        return 0.0d + (-0.1029d - ((9.0E-5d * T) * T)) + (((-1.9658d - (0.0056d * T)) + (7.0E-5d * T * T)) * MathExt.sin(M)) + (((6.1537d + (0.021d * T)) - ((6.0E-5d * T) * T)) * MathExt.cos(M)) + (((-0.2081d - (0.0013d * T)) + (0.0d * T * T)) * MathExt.sin(2.0d * M)) + (((-0.1116d - (0.001d * T)) + (0.0d * T * T)) * MathExt.cos(2.0d * M)) + ((0.0074d + (1.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + (((-0.0097d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + (((0.0d + (0.0144d * T)) - ((8.0E-5d * T) * T)) * MathExt.sin(a)) + (((0.3642d - (0.0019d * T)) - ((2.9E-4d * T) * T)) * MathExt.cos(a));
    }

    private static double JupiterConjunctionCorrection(double T, double M) {
        double a = 82.74d + (40.76d * T);
        return 0.0d + ((0.1027d + (2.0E-4d * T)) - ((9.0E-5d * T) * T)) + (((-2.2637d + (0.0163d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(M)) + (((-6.154d - (0.021d * T)) + (8.0E-5d * T * T)) * MathExt.cos(M)) + (((-0.2021d - (0.0017d * T)) + (1.0E-5d * T * T)) * MathExt.sin(2.0d * M)) + (((0.131d - (8.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(2.0d * M)) + ((0.0086d + (0.0d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((0.0087d + (2.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + (((0.0d + (0.0144d * T)) - ((8.0E-5d * T) * T)) * MathExt.sin(a)) + (((0.3642d - (0.0019d * T)) - ((2.9E-4d * T) * T)) * MathExt.cos(a));
    }

    private static double SaturnOppositionCorrection(double T, double M) {
        double a = 82.74d + (40.76d * T);
        double b = 29.86d + (1181.36d * T);
        double c2 = 14.13d + (590.68d * T);
        double d = 220.02d + (1262.87d * T);
        return 0.0d + -0.0209d + (6.0E-4d * T) + (2.3E-4d * T * T) + (((4.5795d - (0.0312d * T)) - ((1.7E-4d * T) * T)) * MathExt.sin(M)) + (((1.1462d - (0.0351d * T)) + (1.1E-4d * T * T)) * MathExt.cos(M)) + (((0.0985d - (0.0015d * T)) + (0.0d * T * T)) * MathExt.sin(2.0d * M)) + (((0.0733d - (0.0031d * T)) + (1.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + (((0.0025d - (1.0E-4d * T)) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + (((0.005d - (2.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + (((0.0d - (0.0337d * T)) + (1.8E-4d * T * T)) * MathExt.sin(a)) + ((-0.851d + (0.0044d * T) + (6.8E-4d * T * T)) * MathExt.cos(a)) + (((0.0d - (0.0064d * T)) + (4.0E-5d * T * T)) * MathExt.sin(b)) + (((0.2397d - (0.0012d * T)) - ((8.0E-5d * T) * T)) * MathExt.cos(b)) + (((0.0d - (0.001d * T)) + (0.0d * T * T)) * MathExt.sin(c2)) + (((0.1245d - (6.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(c2)) + (((0.0d + (0.0024d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(d)) + (((0.0477d - (5.0E-4d * T)) - ((6.0E-5d * T) * T)) * MathExt.cos(d));
    }

    private static double SaturnConjunctionCorrection(double T, double M) {
        double a = 82.74d + (40.76d * T);
        double b = 29.86d + (1181.36d * T);
        double c2 = 14.13d + (590.68d * T);
        double d = 220.02d + (1262.87d * T);
        return 0.0d + (0.01272d - (6.0E-4d * T)) + (2.3E-4d * T * T) + ((-8.5885d + (0.0411d * T) + (2.0E-4d * T * T)) * MathExt.sin(M)) + (((-1.147d + (0.0352d * T)) - ((1.1E-4d * T) * T)) * MathExt.cos(M)) + (((0.3331d - (0.0034d * T)) - ((1.0E-5d * T) * T)) * MathExt.sin(2.0d * M)) + (((0.1145d - (0.0045d * T)) + (2.0E-5d * T * T)) * MathExt.cos(2.0d * M)) + ((0.0169d + (2.0E-4d * T) + (0.0d * T * T)) * MathExt.sin(3.0d * M)) + ((-0.0109d + (4.0E-4d * T) + (0.0d * T * T)) * MathExt.cos(3.0d * M)) + (((0.0d - (0.0337d * T)) + (1.8E-4d * T * T)) * MathExt.sin(a)) + ((-0.851d + (0.0044d * T) + (6.8E-4d * T * T)) * MathExt.cos(a)) + (((0.0d - (0.0064d * T)) + (4.0E-5d * T * T)) * MathExt.sin(b)) + (((0.2397d - (0.0012d * T)) - ((8.0E-5d * T) * T)) * MathExt.cos(b)) + (((0.0d - (0.001d * T)) + (0.0d * T * T)) * MathExt.sin(c2)) + (((0.1245d - (6.0E-4d * T)) + (0.0d * T * T)) * MathExt.cos(c2)) + (((0.0d + (0.0024d * T)) - ((3.0E-5d * T) * T)) * MathExt.sin(d)) + (((0.0477d - (5.0E-4d * T)) - ((6.0E-5d * T) * T)) * MathExt.cos(d));
    }

    private static double UranusOppositionCorrection(double T, double M) {
        return 0.0d + (0.0844d - (6.0E-4d * T)) + ((-0.1048d + (0.0246d * T)) * MathExt.sin(M)) + ((-5.1221d + (0.0104d * T) + (3.0E-5d * T * T)) * MathExt.cos(M)) + ((-0.1428d + (5.0E-4d * T)) * MathExt.sin(2.0d * M)) + ((-0.0148d - (0.0013d * T)) * MathExt.cos(2.0d * M)) + (0.0d * MathExt.sin(3.0d * M)) + (0.0055d * MathExt.cos(3.0d * M)) + (0.885d * MathExt.sin(207.83d + (8.51d * T))) + (0.2153d * MathExt.cos(108.84d + (419.96d * T)));
    }

    private static double UranusConjunctionCorrection(double T, double M) {
        return 0.0d + -0.0844d + (3.0E-4d * T) + (((-3.8179d - (0.0148d * T)) + (3.0E-5d * T * T)) * MathExt.sin(M)) + (((5.1228d - (0.0105d * T)) - ((2.0E-5d * T) * T)) * MathExt.cos(M)) + ((-0.0803d + (0.0011d * T)) * MathExt.sin(2.0d * M)) + ((0.1905d - (6.0E-4d * T)) * MathExt.cos(2.0d * M)) + ((0.0088d + (1.0E-4d * T)) * MathExt.sin(3.0d * M)) + (0.0d * MathExt.cos(3.0d * M)) + (0.885d * MathExt.sin(207.83d + (8.51d * T))) + (0.2153d * MathExt.cos(108.84d + (419.96d * T)));
    }

    private static double NeptuneOppositionCorrection(double T, double M) {
        return 0.0d + -0.014d + (1.0E-5d * T * T) + ((-1.3486d + (0.001d * T) + (1.0E-5d * T * T)) * MathExt.sin(M)) + ((0.8597d + (0.0037d * T)) * MathExt.cos(M)) + (((0.0082d - (2.0E-4d * T)) + (1.0E-5d * T * T)) * MathExt.sin(2.0d * M)) + ((0.0037d - (3.0E-4d * T)) * MathExt.cos(2.0d * M)) + (-0.5964d * MathExt.sin(207.83d + (8.51d * T))) + (0.0728d * MathExt.cos(276.74d + (209.98d * T)));
    }

    private static double NeptuneConjunctionCorrection(double T, double M) {
        return 0.0d + 0.0168d + ((-2.5606d + (0.0088d * T) + (2.0E-5d * T * T)) * MathExt.sin(M)) + (((-0.8611d - (0.0037d * T)) + (2.0E-5d * T * T)) * MathExt.cos(M)) + (((0.0118d - (4.0E-4d * T)) + (1.0E-5d * T * T)) * MathExt.sin(2.0d * M)) + ((0.0307d - (3.0E-4d * T)) * MathExt.cos(2.0d * M)) + (-0.5964d * MathExt.sin(207.83d + (8.51d * T))) + (0.0728d * MathExt.cos(276.74d + (209.98d * T)));
    }
}
