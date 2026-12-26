package com.example.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// ادابتر لقائمة اصدارات الاندرويد
public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private final Context mContext;
    private final List<AndroidVersion> mVersions;

    public AndroidVersionAdapter(Context context, List<AndroidVersion> versions) {
        this.mContext = context;
        this.mVersions = versions;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = mVersions.get(position);

        holder.mImageLogo.setImageResource(item.getImageResId());
        holder.mImageLogo.setContentDescription(item.getCodeName());
        holder.mTextCodeName.setText(item.getCodeName());
        holder.mTextVersion.setText(mContext.getString(R.string.version_label, item.getVersion()));

        // لون مختلف للسطر الزوجي والفردي عشان القراءة تصير اسهل
        int bgColor = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        holder.mCardView.setCardBackgroundColor(ContextCompat.getColor(mContext, bgColor));

        // لما نضغط على الكرت بطلع Toast باسم الاصدار ورقمه
        holder.mCardView.setOnClickListener(v -> {
            String message = mContext.getString(
                    R.string.selected_message,
                    item.getCodeName(),
                    item.getVersion()
            );
            Toast.makeText(mContext, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return mVersions.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        final CardView mCardView;
        final ImageView mImageLogo;
        final TextView mTextCodeName;
        final TextView mTextVersion;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            mCardView = itemView.findViewById(R.id.card_version);
            mImageLogo = itemView.findViewById(R.id.image_version_logo);
            mTextCodeName = itemView.findViewById(R.id.text_code_name);
            mTextVersion = itemView.findViewById(R.id.text_version_number);
        }
    }
}
