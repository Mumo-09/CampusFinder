
package com.example.campusfinder;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {

    private MapView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configure OpenStreetMap
        Configuration.getInstance().setUserAgentValue(
                "CampusFinder/1.0 (com.example.campusfinder)"
        );

        setContentView(R.layout.activity_main);

        // Connect MapView
        map = findViewById(R.id.map);

        // Set OpenStreetMap tile source
        map.setTileSource(TileSourceFactory.MAPNIK);

        // Enable zoom controls
        map.setMultiTouchControls(true);

        // Example Nairobi coordinates
        GeoPoint campus = new GeoPoint(-1.2864, 36.8172);

        // Set map zoom and centre
        map.getController().setZoom(16.0);
        map.getController().setCenter(campus);

        // Create campus marker
        Marker marker = new Marker(map);

        marker.setPosition(campus);
        marker.setTitle("Campus Location");
        marker.setSnippet("Welcome to CampusFinder");

        map.getOverlays().add(marker);

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (map != null) {
            map.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (map != null) {
            map.onPause();
        }
    }
}
