package com.shilpakala

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shilpakala.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private var selectedCategory = "Painting"
    private var photoPath: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        photoPath = arguments?.getString("photoPath") ?: ""

        // Show thumbnail of captured photo
        if (photoPath.isNotEmpty()) {
            val bitmap = BitmapFactory.decodeFile(photoPath)
            if (bitmap != null) {
                binding.ivPhotoThumb.setImageBitmap(bitmap)
            } else {
                binding.ivPhotoThumb.setBackgroundResource(R.drawable.ic_launcher_background)
            }
        }

        // Category selection logic
        val chips = listOf(
            binding.chipPainting to "Painting",
            binding.chipCraftWorks to "Craft Works",
            binding.chipGombeMaker to "Gombe Maker"
        )

        chips.forEach { (chip, category) ->
            chip.setOnClickListener {
                // Clear other selections
                chips.forEach { (c, _) -> c.isChecked = false }
                chip.isChecked = true
                selectedCategory = category
            }
        }
        
        // Initial state
        binding.chipPainting.isChecked = true

        binding.btnGeneratePhoto.setOnClickListener {
            val artisanName = binding.etArtisanName.text.toString().trim()
            val productName = binding.etProductName.text.toString().trim()
            val price = binding.etPrice.text.toString().trim()

            // Validation
            if (artisanName.isEmpty()) {
                binding.etArtisanName.error = getString(R.string.artisan_name_label)
                binding.etArtisanName.requestFocus()
                return@setOnClickListener
            }
            if (productName.isEmpty()) {
                binding.etProductName.error = getString(R.string.product_title_label)
                binding.etProductName.requestFocus()
                return@setOnClickListener
            }
            if (price.isEmpty()) {
                binding.etPrice.error = getString(R.string.price_label)
                binding.etPrice.requestFocus()
                return@setOnClickListener
            }
            if (photoPath.isEmpty()) {
                Toast.makeText(requireContext(), "No photo found. Please capture a photo first.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val bundle = Bundle().apply {
                putString("photoPath", photoPath)
                putString("artisanName", artisanName)
                putString("productName", productName)
                putString("woodType", selectedCategory)
                putString("price", price)
            }
            findNavController().navigate(R.id.action_details_to_preview, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
