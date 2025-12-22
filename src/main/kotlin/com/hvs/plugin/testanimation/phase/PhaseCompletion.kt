package com.hvs.plugin.testanimation.phase

enum class PhaseCompletion {
    NEXT,      // proceed to next phase
    HOLD,      // stop here (idle, infinite)
    TERMINATE  // end animation sequence
}
