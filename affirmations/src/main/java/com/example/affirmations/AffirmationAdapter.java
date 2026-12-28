package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationHolder> {
    private final List<Affirmation> affirmations;

    public AffirmationAdapter(List<Affirmation> affirmations) {
        this.affirmations = affirmations;
    }

    @NonNull
    @Override
    public AffirmationHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new AffirmationHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationHolder holder, int position) {
        Affirmation affirmation = affirmations.get(position);
        holder.image.setImageResource(affirmation.getImage());
        holder.text.setText(affirmation.getText());
    }

    @Override
    public int getItemCount() {
        return affirmations.size();
    }

    public static class AffirmationHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView text;

        public AffirmationHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.affirmationImage);
            text = itemView.findViewById(R.id.affirmationText);
        }
    }
}
