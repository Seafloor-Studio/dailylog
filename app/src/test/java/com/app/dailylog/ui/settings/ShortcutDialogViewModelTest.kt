package com.app.dailylog.ui.settings

import com.app.dailylog.repository.RepositoryInterface
import junit.framework.TestCase
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class ShortcutDialogViewModelTest : TestCase() {

    fun testIsLabelValidDelegates() {
        val repository = mock(RepositoryInterface::class.java)
        val viewModel = ShortcutDialogViewModel(repository)
        viewModel.isLabelValid("myLabel", "id1")
        verify(repository).isLabelValid("myLabel", "id1")
    }

    fun testIsTextValidDelegates() {
        val repository = mock(RepositoryInterface::class.java)
        val viewModel = ShortcutDialogViewModel(repository)
        viewModel.isTextValid("someText")
        verify(repository).isTextValid("someText")
    }
}