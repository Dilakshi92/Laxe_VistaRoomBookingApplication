package com.example.luxevistaresortapp20;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TableAdapter extends RecyclerView.Adapter<TableAdapter.TableViewHolder> {

    private Context context;
    private List<Table> tables;
    private Table selectedTable;

    public TableAdapter(Context context, List<Table> tables) {
        this.context = context;
        this.tables = tables;
    }

    @Override
    public TableViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_table, parent, false);
        return new TableViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(TableViewHolder holder, int position) {
        Table table = tables.get(position);
        holder.tableNumber.setText("Table " + table.getTableNumber());
        holder.tableStatus.setText(table.getStatus());
        holder.tableCapacity.setText(table.getCapacity());

        holder.tableCheckbox.setChecked(table == selectedTable);
        holder.tableCheckbox.setOnClickListener(v -> {
            if (holder.tableCheckbox.isChecked()) {
                selectedTable = table;
            } else {
                selectedTable = null;
            }
        });
    }

    @Override
    public int getItemCount() {
        return tables.size();
    }

    public Table getSelectedTable() {
        return selectedTable;
    }

    public static class TableViewHolder extends RecyclerView.ViewHolder {
        TextView tableNumber, tableStatus, tableCapacity;
        CheckBox tableCheckbox;

        public TableViewHolder(View itemView) {
            super(itemView);
            tableNumber = itemView.findViewById(R.id.tableNumber);
            tableStatus = itemView.findViewById(R.id.tableStatus);
            tableCapacity = itemView.findViewById(R.id.tableCapacity);
            tableCheckbox = itemView.findViewById(R.id.tableCheckbox);
        }
    }
}
