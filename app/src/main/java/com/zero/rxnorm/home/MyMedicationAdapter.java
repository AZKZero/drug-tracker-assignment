package com.zero.rxnorm.home;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.VhMyMedicationBinding;

import java.util.ArrayList;
import java.util.List;

public class MyMedicationAdapter extends RecyclerView.Adapter<MyMedicationAdapter.MyMedicationViewHolder> {

    private final MyMedicationAdapterCallback callback;

    public MyMedicationAdapter(MyMedicationAdapterCallback callback) {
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
    public MyMedicationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyMedicationViewHolder(VhMyMedicationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false), callback);
    }

    @Override
    public void onBindViewHolder(@NonNull MyMedicationViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void attachGestureCallbackToRecyclerView(RecyclerView recyclerView) {
        getSwipeToDeleteCallback().attachToRecyclerView(recyclerView);
    }
    private ItemTouchHelper getSwipeToDeleteCallback() {
        return new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView,
                                  @NonNull RecyclerView.ViewHolder viewHolder,
                                  @NonNull RecyclerView.ViewHolder target) {
                return false; // we only support swipe
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getBindingAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    var drug = items.get(position);
                    callback.onDeleteSwiped(drug);
                }
            }

            @Override
            public void onChildDraw(@NonNull Canvas c,
                                    @NonNull RecyclerView recyclerView,
                                    @NonNull RecyclerView.ViewHolder viewHolder,
                                    float dX, float dY,
                                    int actionState, boolean isCurrentlyActive) {

                if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE) {
                    MyMedicationViewHolder vh = (MyMedicationViewHolder) viewHolder;
                    View foreground = vh.getForeground();

                    // Let ItemTouchHelper draw the foreground sliding away
                    getDefaultUIUtil().onDraw(c, recyclerView, foreground, dX, dY,
                            actionState, isCurrentlyActive);
                }
            }

            @Override
            public void clearView(@NonNull RecyclerView recyclerView,
                                  @NonNull RecyclerView.ViewHolder viewHolder) {
                MyMedicationViewHolder vh = (MyMedicationViewHolder) viewHolder;
                getDefaultUIUtil().clearView(vh.getForeground());
            }
        });
    }




    public class MyMedicationViewHolder extends RecyclerView.ViewHolder {
        private final VhMyMedicationBinding binding;
        private final MyMedicationAdapterCallback callback;

        public View getForeground() {
            return binding.foregroundLayout;
        }

        public float getPeekWidth() {
            return binding.btnDelete.getWidth();
        }

        public View getBackground() {
            return binding.backgroundLayout;
        }

        public MyMedicationViewHolder(VhMyMedicationBinding binding, MyMedicationAdapterCallback callback) {
            super(binding.getRoot());
            this.binding = binding;
            this.callback = callback;
        }

        void bind(Drug drug) {
            binding.name.setText(drug.getName());
            binding.rxcui.setText("Rxcui "+drug.getRxcui());
            binding.btnDelete.setOnClickListener(v -> callback.onDeleteSwiped(drug));
            binding.foregroundLayout.setOnClickListener(v -> callback.onDrugClicked(drug));
        }
    }

    public interface MyMedicationAdapterCallback {
        void onDeleteSwiped(Drug drug);

        void onDrugClicked(Drug drug);
    }
}
