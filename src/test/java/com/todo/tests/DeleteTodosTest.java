package com.todo.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.todos.page.TodoPage;
import com.todos.utlis.Setup;

public class DeleteTodosTest extends Setup {

	public DeleteTodosTest() throws IOException {
		super();
	}

	TodoPage todoPage;

	@Test(priority = 1)

	public void iRemoveToDo() throws IOException {

		todoPage = new TodoPage();
		todoPage.submitTodo(prop.getProperty("todo1"));

		todoPage.click(TodoPage.checkbox);
		todoPage.click(TodoPage.removeBTN);

		String pagesource = todoPage.getPageSource();
		Assert.assertFalse(pagesource.contains(prop.getProperty("todo1")));

	}
}
