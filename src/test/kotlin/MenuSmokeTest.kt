import ui.AdminMenu
import ui.StudentMenu
import kotlin.test.Test

// just checking the menus dont crash, will add proper tests later
class MenuSmokeTest {
    @Test
    fun studentMenuWorks() {
        StudentMenu().show()
    }

    @Test
    fun adminMenuWorks() {
        AdminMenu().show()
    }
}
