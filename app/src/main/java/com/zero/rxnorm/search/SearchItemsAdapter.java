package com.zero.rxnorm.search;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.VhSearchItemBinding;

import java.util.ArrayList;
import java.util.List;

public class SearchItemsAdapter extends RecyclerView.Adapter<SearchItemsAdapter.SearchItemsViewHolder> {

    private final SearchItemsAdapterCallback callback;

    public SearchItemsAdapter(SearchItemsAdapterCallback callback) {
        this.callback = callback;
    }

    private final List<Drug> items = new ArrayList<>();

    public void setItems(List<Drug> items) {
        this.items.clear();
        this.items.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SearchItemsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SearchItemsViewHolder(VhSearchItemBinding.inflate(LayoutInflater.from(parent.getContext())), callback);
    }

    @Override
    public void onBindViewHolder(@NonNull SearchItemsViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class SearchItemsViewHolder extends RecyclerView.ViewHolder {
        private final VhSearchItemBinding binding;
        private final SearchItemsAdapterCallback callback;

        public SearchItemsViewHolder(VhSearchItemBinding binding, SearchItemsAdapterCallback callback) {
            super(binding.getRoot());
            this.binding = binding;
            this.callback = callback;
        }

        void bind(Drug drug) {
            binding.name.setText(drug.getName());
            binding.getRoot().setOnClickListener(v -> callback.onItemClicked(drug));
        }
    }

    public interface SearchItemsAdapterCallback {
        void onItemClicked(Drug drug);
    }
}
