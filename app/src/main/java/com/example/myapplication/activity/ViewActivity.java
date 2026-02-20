package com.example.myapplication.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ZoomControls;
import com.example.myapplication.R;

public class ViewActivity extends AppCompatActivity {
    ImageView imageView;
    ZoomControls zoomControls;
    public static Bitmap MY_BITMAP = null;
    float x,y;
    ScaleGestureDetector gestureDetector;
    float FACTOR = 1.0f;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view);
        imageView = findViewById(R.id.imageView);


        if(MY_BITMAP != null) imageView.setImageBitmap(MY_BITMAP);

        /*zoomControls = findViewById(R.id.zoomControls);
        zoomControls.setOnZoomInClickListener(v -> {
            x = imageView.getScaleX();
            y = imageView.getScaleY();

            if (x<5 && y<5){
                imageView.setScaleX((float) (x + 0.5));
                imageView.setScaleY((float) (y + 0.5));
            }else{
                Toast.makeText(this, "won't zoom in anymore", Toast.LENGTH_SHORT).show();
            }
        });
        zoomControls.setOnZoomOutClickListener(v -> {
            x = imageView.getScaleX();
            y = imageView.getScaleY();

            if (x>1 && y>1){
                imageView.setScaleX((float) (x - 0.5));
                imageView.setScaleY((float) (y - 0.5));
            }else{
                Toast.makeText(this, "won't zoom out anymore", Toast.LENGTH_SHORT).show();
            }
        });*/
        gestureDetector = new ScaleGestureDetector(this, new ScaleListener());
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        gestureDetector.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener{
        @Override
        public boolean onScale(@NonNull ScaleGestureDetector detector) {
            FACTOR *= detector.getScaleFactor();
            FACTOR = Math.max(0.1f, Math.min(FACTOR,10.f));
            if(FACTOR > 1.0f){
                imageView.setScaleX(FACTOR);
                imageView.setScaleY(FACTOR);
            }else{
                Toast.makeText(ViewActivity.this, "won't zoom out anymore", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
       /* @Override
        public boolean onScaleBegin(@NonNull ScaleGestureDetector detector) {
            FACTOR = 1.0f;
            return true;
            //return super.onScaleBegin(detector);
        }*/
    }
}