package com.example.trymart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

// Custom BaseAdapter connects product data with the ListView rows.
public class ProductAdapter extends BaseAdapter {
    public interface PopupClickListener { void onPopupClick(View anchor, Product product); }
    private final Context context;
    private final List<Product> originalProducts;
    private final ArrayList<Product> visibleProducts = new ArrayList<>();
    private final PopupClickListener popupListener;

    public ProductAdapter(Context context, List<Product> products, PopupClickListener listener) {
        this.context = context;
        this.originalProducts = products;
        this.popupListener = listener;
        visibleProducts.addAll(products);
    }
    public void filter(String category) {
        visibleProducts.clear();
        for (Product product : originalProducts) {
            if (category.equals("All") || product.getCategory().equals(category)) visibleProducts.add(product);
        }
        notifyDataSetChanged();
    }
    public void removeProduct(Product product) { visibleProducts.remove(product); notifyDataSetChanged(); }
    @Override public int getCount() { return visibleProducts.size(); }
    @Override public Product getItem(int position) { return visibleProducts.get(position); }
    @Override public long getItemId(int position) { return position; }
    @Override public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) row = LayoutInflater.from(context).inflate(R.layout.row_product, parent, false);
        Product product = getItem(position);
        TextView name = row.findViewById(R.id.tvProductName);
        TextView category = row.findViewById(R.id.tvProductCategory);
        TextView price = row.findViewById(R.id.tvProductPrice);
        TextView description = row.findViewById(R.id.tvProductDescription);
        View more = row.findViewById(R.id.btnProductMore);
        name.setText(product.getName());
        category.setText(product.getCategory());
        price.setText(product.getPrice());
        description.setText(product.getDescription());
        more.setOnClickListener(v -> popupListener.onPopupClick(v, product));
        return row;
    }
}
