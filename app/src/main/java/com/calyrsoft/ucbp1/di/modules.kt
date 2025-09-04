package com.calyrsoft.ucbp1.di

import com.calyrsoft.ucbp1.features.forgot.data.ForgotPasswordRepositoryImpl
import com.calyrsoft.ucbp1.features.forgot.domain.repository.ForgotPasswordRepository
import com.calyrsoft.ucbp1.features.forgot.domain.usecase.SendPasswordResetUseCase
import com.calyrsoft.ucbp1.features.forgot.presentation.ForgotPasswordViewModel
import com.calyrsoft.ucbp1.features.github.data.repository.GithubRepository
import com.calyrsoft.ucbp1.features.github.domain.repository.IGithubRepository
import com.calyrsoft.ucbp1.features.github.domain.usecase.FindByNickNameUseCase
import com.calyrsoft.ucbp1.features.github.presentation.GithubViewModel
import com.calyrsoft.ucbp1.features.login.data.repository.LoginRepositoryImpl
import com.calyrsoft.ucbp1.features.login.domain.repository.LoginRepository
import com.calyrsoft.ucbp1.features.login.domain.usercase.DoLoginUseCase
import com.calyrsoft.ucbp1.presentation.login.LoginViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<IGithubRepository>{ GithubRepository() }
    factory { FindByNickNameUseCase(get()) }
    viewModel { GithubViewModel(get()) }

    single<LoginRepository> { LoginRepositoryImpl() }
    factory { DoLoginUseCase(get()) }
    viewModel { LoginViewModel(get()) }

    single<ForgotPasswordRepository>{ ForgotPasswordRepositoryImpl() }
    factory { SendPasswordResetUseCase(get()) }
    viewModel{ForgotPasswordViewModel(get())}

}