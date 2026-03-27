function showCourses() {
    fetch("http://localhost:8080/course")
        .then(response => response.json())
        .then(courses => {
            const dataTable = document.getElementById("coursetable");

            dataTable.innerHTML = ""; // clear old data

            courses.forEach(course => {
                let row = `<tr>
                    <td>${course.courseId}</td>
                    <td>${course.courseName}</td>
                    <td>${course.trainer}</td>
                    <td>${course.durationInWeek}</td>
                </tr>`;

                dataTable.innerHTML += row;
            });
        });
}