package com.labtech.autoplanning.domain

object RegroupementNatif {
    init { System.loadLibrary("autoplanning") }

    external fun regrouper(garages: IntArray, dates: LongArray, fenetreJours: Int): LongArray
}