package com.example.currencyconverter.UI;

import android.content.res.Configuration;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.currencyconverter.R;
import com.example.currencyconverter.db.Masseg;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.viewHolder> {
    ArrayList<Masseg> chat;

    public CustomAdapter(ArrayList<Masseg> l)
    {
        this.chat=l;
    }

    public static class viewHolder extends RecyclerView.ViewHolder {
    TextView name , message , date;
        public viewHolder(@NonNull View itemView) {
            super(itemView);
            name=itemView.findViewById(R.id.Name_Row);
            message=itemView.findViewById(R.id.Masseg_Row);
            date=itemView.findViewById(R.id.Date_Row);
        }
    }
    @NonNull
    @Override
    public CustomAdapter.viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_xml,parent,false);
        return new viewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomAdapter.viewHolder holder, int position) {
        holder.name.setText(chat.get(position).user_name);
        holder.message.setText(chat.get(position).text);
        holder.date.setText(chat.get(position).getYmdDate());
//  tayeb hon mn context fye osal llresource (color ..) ,m resource brh aal configuration(mode ,lang..)
//        ui mode brje3 no3 ya3ne tablet aw tlphone ma3 eza dark mode aw la  bn3ml & ma3 dark lye5dle bs
//        bitet l dark mode  wb nshyek eza yes or not and edit :)
        int nightModeFlags =
                holder.itemView.getContext().getResources().getConfiguration().uiMode &
                        Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
//            change view color here
            holder.itemView.setBackgroundColor(Color.parseColor("#121212")); // dark color
        } else {
            holder.itemView.setBackgroundColor(Color.parseColor("#FFFFFF")); // light color
        }
    }

    @Override
    public int getItemCount() {
        return chat.size();
    }


}
