## Project Structure

The project’s source code resides in the `student_management_system` package.  Important files include:

- `Main.java` – entry point launching the login interface.
- `LoginFrame.java` – GUI for user authentication; initialises a default admin account if none exists.
- `AdminDashboard.java`, `InstructorDashboard.java`, `StudentDashboard.java` – dashboards for each role.
- Various `*Frame.java` files providing dialog windows (e.g. adding students or viewing transcripts).
- Text data files are created in the application working directory:
  - `login.txt`
  - `students.txt`
  - `instructors.txt`
  - `courses.txt`
  - `enrollments.txt`
  

## Building and Running

1. **Compile the source**:

   ```bash
   javac *.java
   ```

2. **Run the application**:

   ```bash
   java Main
   ```

3. On first launch, the application generates `login.txt` with the input user provides. From next run, the system follows the admin account saved in `login.txt` to authenticate the user.
   
   
## Example Workflow

1. Admin logs in (admin/admin) and registers new students and instructors.
2. Admin creates courses and assigns instructors when creating courses.
3. Admin enrolls students in courses by selecting a student, a course and specifying a semester.
4. Instructor logs in, views their courses and enrolled students, and assigns grades.
5. Student logs in to view their profile, check enrolled courses and see their transcript with semester GPAs and overall CGPA.