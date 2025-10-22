package com.todo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

import com.todos.page.TodoPage;
import com.todos.utlis.Setup;

public class AddTodoTests extends Setup {

	public AddTodoTests() throws IOException {
		super();
	}

	TodoPage todoPage;

	@Test(priority = 1)
	public void iAddTodo() throws IOException {

		todoPage = new TodoPage();

		// step 1
		boolean fieldTodo = todoPage.isElementDisplayed(TodoPage.inputFiled);
		Assert.assertTrue(fieldTodo);

		// step 2
		todoPage.submitTodo(prop.getProperty("todo1"));

		// step 3
		String todoText = todoPage.checkElementContain(TodoPage.textTodo);
		Assert.assertTrue(todoText.contains(prop.getProperty("todo1")));

		// step 4
		boolean box = todoPage.isElementSelected(TodoPage.checkbox);
		Assert.assertFalse(box);

	}
}
