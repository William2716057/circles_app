package com.example.randomcircles

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import kotlin.random.Random

class RandomCirclesView(context: Context) : View(context) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private data class Circle(
        val x: Float,
        val y: Float,
        val radius: Float,
        val color: Int
    )

    private val circles = mutableListOf<Circle>()

    init {
        setBackgroundColor(Color.rgb(25, 25, 35))
    }

    private fun generateCircles() {
        circles.clear()

        repeat(5) {
            val radius = Random.nextInt(30, 100).toFloat()

            val x = Random.nextFloat() *
                    (width - radius * 2) + radius

            val y = Random.nextFloat() *
                    (height - radius * 2) + radius

            val color = Color.rgb(
                Random.nextInt(256),
                Random.nextInt(256),
                Random.nextInt(256)
            )

            circles.add(Circle(x, y, radius, color))
        }
    }

    override fun onSizeChanged(
        w: Int, h: Int, oldw: Int, oldh: Int
    ) {
        super.onSizeChanged(w, h, oldw, oldh)
        generateCircles()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        for (circle in circles) {
            paint.color = circle.color

            canvas.drawCircle(
                circle.x,
                circle.y,
                circle.radius,
                paint
            )
        }
    }

    override fun performClick(): Boolean {
        super.performClick()
        generateCircles()
        invalidate()
        return true
    }

    override fun onTouchEvent(event: android.view.MotionEvent): Boolean {
        if (event.action == android.view.MotionEvent.ACTION_UP) {
            performClick()
            return true
        }
        return true
    }
}