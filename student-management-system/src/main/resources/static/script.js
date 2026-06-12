function addStudent() {
    alert("Button Click Working");
}
// Student save karne wala function
function addStudent() {

    // HTML input fields se value lena
    const student = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        course: document.getElementById("course").value,
        phone: document.getElementById("phone").value
    };

    // Backend API call
    fetch("http://localhost:8080/students", {

        // POST request bhej rahe hain
        method: "POST",

        // Data JSON format me bhejna hai
        headers: {
            "Content-Type": "application/json"
        },

        // JavaScript object ko JSON me convert karna
        body: JSON.stringify(student)

    })
    .then(response => response.json())
    .then(data => {

        console.log("Student Saved:", data);

        alert("Student Saved Successfully");

    })
    .catch(error => {

        console.error(error);

        alert("Error Saving Student");

    });
}