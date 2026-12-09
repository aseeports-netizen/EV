package com.easyvictory.mods;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;

import android.content.res.*;
import android.graphics.*;

public class HwMods4 extends HwMods3 {

    private Matrix mMatrix;
    private float mTranslate;
    private float colorSpeed;
    private float colorSpace;
    // All seven rainbow stops use the same light-cyan shade.
    private int[] colors = {0xFF80DEFF, 0xFF80DEFF, 0xFF80DEFF, 0xFF80DEFF, 0xFF80DEFF, 0xFF80DEFF, 0xFF80DEFF};
    private LinearGradient mLinearGradient;

    public HwMods4(Context context) {
        this(context, null);
    }

    public HwMods4(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HwMods4(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs, defStyleAttr);
    }

    @Override
    public void setAnimationListener(HwMods1 listener) {
        throw new UnsupportedOperationException("Invalid operation for rainbow");
    }

    private void init(AttributeSet attrs, int defStyleAttr) {
        int[] tp = {0x7f010000, 0x7f010001};
        TypedArray typedArray = getContext().obtainStyledAttributes(attrs,tp);
        colorSpace = typedArray.getDimension(1, HwMods2.dp2px(100));
        colorSpeed = typedArray.getDimension(1, HwMods2.dp2px(9));
        typedArray.recycle();

        mMatrix = new Matrix();
        initPaint();
    }

    public float getColorSpace() {
        return colorSpace;
    }

    public void setColorSpace(float colorSpace) {
        this.colorSpace = colorSpace;
    }

    public float getColorSpeed() {
        return colorSpeed;
    }

    public void setColorSpeed(float colorSpeed) {
        this.colorSpeed = colorSpeed;
    }

    public void setColors(int... colors) {
        this.colors = colors;
        initPaint();
    }

    private void initPaint() {
        mLinearGradient = new LinearGradient(0, 0, colorSpace, 0, colors, null, Shader.TileMode.MIRROR);
        getPaint().setShader(mLinearGradient);
    }

    @Override
    public void setProgress(float progress) {
    }

    @Override
    public void animateText(CharSequence text) {
        setText(text);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (mMatrix == null) {
            mMatrix = new Matrix();
        }
        mTranslate += colorSpeed;
        mMatrix.setTranslate(mTranslate, 0);
        mLinearGradient.setLocalMatrix(mMatrix);
        super.onDraw(canvas);
        postInvalidateDelayed(100);
    }
}
