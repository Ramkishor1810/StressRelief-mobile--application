package com.example.stressreliefapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class BubblePopView extends View {

    private class Bubble {
        float x, y, radius, speedX, speedY;
        int color;

        Bubble(float x, float y, float radius, float speedX, float speedY, int color) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.speedX = speedX;
            this.speedY = speedY;
            this.color = color;
        }
    }

    private Paint paint;
    private List<Bubble> bubbles;
    private Random random;
    private MediaPlayer popSound;

    public BubblePopView(Context context) {
        super(context);
        init(context);
    }

    public BubblePopView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);

        bubbles = new ArrayList<>();
        random = new Random();

        popSound = MediaPlayer.create(context, R.raw.pop_bubble); // Ensure this sound is available
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        generateInitialBubbles();
    }

    private void generateInitialBubbles() {
        bubbles.clear();
        int bubbleCount = 10 + random.nextInt(5); // Decrease bubbles count to 10-15

        for (int i = 0; i < bubbleCount; i++) {
            float radius = random.nextInt(50) + 80; // Increase radius size to 80-130
            float startX = random.nextInt(getWidth() - (int) radius * 2) + radius; // Randomize X start position within bounds
            float startY = random.nextInt(getHeight() - (int) radius * 2) + radius; // Randomize Y start position within bounds
            float speedX = (random.nextFloat() - 0.5f) * 8; // Increase speed slightly
            float speedY = (random.nextFloat() - 0.5f) * 8; // Increase speed slightly
            int color = getRandomLightColor();

            bubbles.add(new Bubble(startX, startY, radius, speedX, speedY, color));
        }
    }

    private int getRandomLightColor() {
        int r = 200 + random.nextInt(56);
        int g = 200 + random.nextInt(56);
        int b = 200 + random.nextInt(56);
        return Color.argb(150, r, g, b);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Update position for each bubble
        for (Bubble bubble : bubbles) {
            // Update position based on constant speed
            bubble.x += bubble.speedX;
            bubble.y += bubble.speedY;

            // Ensure bubbles don't get stuck at the edges or center by adjusting position and reversing direction when touching edges
            if (bubble.x - bubble.radius < 0 || bubble.x + bubble.radius > getWidth()) {
                bubble.speedX = -bubble.speedX; // Reverse direction when hitting horizontal edges
            }

            if (bubble.y - bubble.radius < 0 || bubble.y + bubble.radius > getHeight()) {
                bubble.speedY = -bubble.speedY; // Reverse direction when hitting vertical edges
            }

            // Draw the bubble
            paint.setColor(bubble.color);
            canvas.drawCircle(bubble.x, bubble.y, bubble.radius, paint);
        }

        // Redraw the view for smooth animation
        invalidate();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            float touchX = event.getX();
            float touchY = event.getY();

            Iterator<Bubble> iterator = bubbles.iterator();
            while (iterator.hasNext()) {
                Bubble bubble = iterator.next();
                if (Math.hypot(bubble.x - touchX, bubble.y - touchY) <= bubble.radius) {
                    popSound.start(); // Ensure pop sound is played
                    iterator.remove();
                    break;
                }
            }

            // Generate new bubbles when all are popped
            if (bubbles.isEmpty()) {
                generateInitialBubbles();
            }
        }
        return true;
    }

    public void resetGame() {
        generateInitialBubbles();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (popSound != null) {
            popSound.release();
            popSound = null;
        }
    }
}
