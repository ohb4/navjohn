package com.example.navigations

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.navigations.databinding.FragmentAddNewProfileBinding


class AddNewProfileFragment : Fragment() {
    private lateinit var binding: FragmentAddNewProfileBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding= FragmentAddNewProfileBinding.inflate(inflater,container,false )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView()
    }
    override fun onResume() {
        super.onResume()
        (requireActivity() as MainActivity).setBottomNavigationBarVisibility(false)
    }
    private fun setupView(){


    }
}