package com.brijbymgt.ui.oreport

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.brijbymgt.R
import com.brijbymgt.databinding.FragmentOReportBinding

class OReportFragment : Fragment() {

    private var _binding: FragmentOReportBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardOReportCwn.setOnClickListener {
            val bundle = Bundle().apply {
                putString("scheme", "CWN")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportMinority.setOnClickListener {
            val bundle = Bundle().apply {
                putString("caste", "MINORITY")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportSt.setOnClickListener {
            val bundle = Bundle().apply {
                putString("caste", "ST")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportNoAadhar.setOnClickListener {
            val bundle = Bundle().apply {
                putString("scheme", "NO_AADHAR")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportNoApaar.setOnClickListener {
            val bundle = Bundle().apply {
                putString("scheme", "NO_APAAR")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportNoDbt.setOnClickListener {
            val bundle = Bundle().apply {
                putString("scheme", "NO_DBT")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }

        binding.cardOReportAadhaarYesApaarNo.setOnClickListener {
            val bundle = Bundle().apply {
                putString("scheme", "AADHAAR_YES_APAAR_NO")
            }
            findNavController().navigate(R.id.nav_student_list, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
