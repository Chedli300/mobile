package com.example.mobile.reservation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.mobile.R;

import java.util.List;

public class ReservationAdapter extends ArrayAdapter<Reservation> {

    public interface MenuListener {
        void onModifier(Reservation r);
        void onSupprimer(Reservation r);
    }

    private final MenuListener listener;

    public ReservationAdapter(Context context, List<Reservation> data, MenuListener listener) {
        super(context, 0, data);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_reservation, parent, false);
        }
        Reservation r = getItem(position);
        TextView tvClient = convertView.findViewById(R.id.tvClient);
        TextView tvDetails = convertView.findViewById(R.id.tvDetails);
        TextView tvMenu = convertView.findViewById(R.id.tvMenu);

        tvClient.setText(r.getClient());
        tvDetails.setText(r.getSalle() + "  •  " + r.getDate());

        tvMenu.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(getContext(), v);
            popup.getMenu().add(0, 1, 0, R.string.res_modifier);
            popup.getMenu().add(0, 2, 1, R.string.res_supprimer);
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) listener.onModifier(r);
                else listener.onSupprimer(r);
                return true;
            });
            popup.show();
        });
        return convertView;
    }
}