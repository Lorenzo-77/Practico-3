package com.example.practico3.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.practico3.R;
import com.example.practico3.model.Producto;

public class ProductAdapter extends ListAdapter<Producto, ProductAdapter.VH> {

    protected ProductAdapter() {
        super(DIFF);
    }

    private static final DiffUtil.ItemCallback<Producto> DIFF = new DiffUtil.ItemCallback<Producto>() {
        @Override
        public boolean areItemsTheSame(@NonNull Producto oldItem, @NonNull Producto newItem) {
            return oldItem.getCodigo().equals(newItem.getCodigo());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Producto oldItem, @NonNull Producto newItem) {
            return oldItem.equals(newItem);
        }
    };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        holder.bind(getItem(position));
    }

    static class VH extends RecyclerView.ViewHolder {
        private final TextView tvDescripcion, tvCodigo, tvPrecio;
        VH(@NonNull View itemView) {
            super(itemView);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvCodigo = itemView.findViewById(R.id.tvCodigo);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }

        void bind(Producto p) {
            tvDescripcion.setText(p.getDescripcion());
            tvCodigo.setText("Código: " + p.getCodigo());
            tvPrecio.setText(String.format("Precio: $%.2f", p.getPrecio()));
        }
    }
}
