package com.example.superheores.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * Clase de datos que representa a un superhéroe. Cada instancia contiene
 * las referencias a los recursos (strings y drawable) que se usan para
 * dibujar el elemento de la lista en la interfaz de Compose.
 */
public class Hero {

    @StringRes
    private final int nameRes;

    @StringRes
    private final int descriptionRes;

    @DrawableRes
    private final int imageRes;

    public Hero(@StringRes int nameRes, @StringRes int descriptionRes, @DrawableRes int imageRes) {
        this.nameRes = nameRes;
        this.descriptionRes = descriptionRes;
        this.imageRes = imageRes;
    }

    @StringRes
    public int getNameRes() {
        return nameRes;
    }

    @StringRes
    public int getDescriptionRes() {
        return descriptionRes;
    }

    @DrawableRes
    public int getImageRes() {
        return imageRes;
    }
}
