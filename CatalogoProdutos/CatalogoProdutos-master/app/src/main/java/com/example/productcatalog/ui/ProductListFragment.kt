package com.example.productcatalog.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.productcatalog.adapter.ProductAdapter
import com.example.productcatalog.databinding.FragmentProductListBinding
import com.example.productcatalog.model.Category
import com.example.productcatalog.model.Product
import com.example.productcatalog.model.ProductRepository
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.NumberFormat
import java.util.Locale

class ProductListFragment : Fragment() {

    private var _binding: FragmentProductListBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ProductAdapter
    private lateinit var category: Category

    companion object {
        private const val ARG_CATEGORY = "category"

        fun newInstance(category: Category): ProductListFragment {
            return ProductListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_CATEGORY, category.name)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        category = Category.valueOf(
            arguments?.getString(ARG_CATEGORY) ?: Category.ALL.name
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadProducts()
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter { product ->
            showProductDetail(product)
        }
        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@ProductListFragment.adapter
        }
    }

    private fun loadProducts() {
        val products = ProductRepository.getByCategory(category)
        adapter.submitList(products)

        if (products.isEmpty()) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.tvEmpty.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

    private fun showProductDetail(product: Product) {
        val price = NumberFormat.getCurrencyInstance(Locale("pt", "BR")).format(product.price)
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(product.name)
            .setMessage("💰 Preço: $price\n\n📝 ${product.description}")
            .setPositiveButton("Adicionar ao Carrinho") { _, _ -> }
            .setNegativeButton("Fechar", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
