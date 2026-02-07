package com.example.pruebatecnica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pruebatecnica.data.repository.CoreBankRepositoryImpl
import com.example.pruebatecnica.data.repository.PromoBankRepositoryImpl
import com.example.pruebatecnica.data.repository.TransactionsRepositoryImpl
import com.example.pruebatecnica.domain.section.BalanceSection
import com.example.pruebatecnica.domain.section.DashboardSection
import com.example.pruebatecnica.domain.section.PromoSection
import com.example.pruebatecnica.domain.section.TransactionsSection
import com.example.pruebatecnica.ui.render.BalanceRenderer
import com.example.pruebatecnica.ui.render.LoadingRenderer
import com.example.pruebatecnica.ui.render.PromoCarouselRenderer
import com.example.pruebatecnica.ui.render.RendererRegistry
import com.example.pruebatecnica.ui.render.TransactionsRenderer
import com.example.pruebatecnica.ui.theme.PruebaTecnicaTheme
import com.example.pruebatecnica.ui.view.BankUiScreen
import com.example.pruebatecnica.ui.vm.BankVm

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PruebaTecnicaTheme {

                val registry = remember {
                    RendererRegistry(
                        listOf(
                            LoadingRenderer(),
                            BalanceRenderer(),
                            PromoCarouselRenderer(),
                            TransactionsRenderer()
                        )
                    )
                }

                val sections: List<DashboardSection> = remember {
                    listOf(
                        BalanceSection(CoreBankRepositoryImpl()),
                        PromoSection(PromoBankRepositoryImpl()),
                        TransactionsSection(TransactionsRepositoryImpl())
                    )
                }

                val vm: BankVm = viewModel(
                    factory = DashboardViewModelFactory(sections)
                )

                BankUiScreen(vm = vm, registry = registry)
            }
        }
    }
}

class DashboardViewModelFactory(
    private val sections: List<DashboardSection>
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BankVm::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BankVm(sections) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}