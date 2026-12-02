// Fixed application.js: talks to the Spring Boot backend instead of localStorage.
// The login page must save the token:  localStorage.setItem("token", data.token);

const API = "http://localhost:8080";
const form = document.getElementById("applicationForm");
const message = document.getElementById("message");
const applicationList = document.getElementById("applicationList");
const jobSelect = document.getElementById("job");

const STATUS_LABELS = {
    APPLIED: "Applied",
    UNDER_REVIEW: "Under Review",
    SHORTLISTED: "Shortlisted",
    SELECTED: "Selected",
    REJECTED: "Rejected"
};

function authHeader() {
    const token = localStorage.getItem("token");
    return token ? { Authorization: "Bearer " + token } : {};
}

function showMessage(text, type) {
    message.textContent = text;
    message.className = type;
}

// Fill the dropdown from the database (value = job id, not the job name)
async function loadJobs() {
    try {
        const res = await fetch(API + "/api/jobs");
        const jobs = await res.json();
        jobSelect.innerHTML = '<option value="">Choose an opportunity</option>';
        jobs.forEach(function (job) {
            const option = document.createElement("option");
            option.value = job.id;
            option.textContent = job.title + " - " + job.companyName;
            jobSelect.appendChild(option);
        });
    } catch (e) {
        showMessage("Could not load opportunities. Is the server running?", "error");
    }
}

async function displayApplications() {
    applicationList.innerHTML = "";
    if (!localStorage.getItem("token")) {
        applicationList.innerHTML = '<tr><td colspan="4">Please log in to see your applications.</td></tr>';
        return;
    }
    const res = await fetch(API + "/api/student/applications", { headers: authHeader() });
    if (!res.ok) {
        applicationList.innerHTML = '<tr><td colspan="4">Please log in again.</td></tr>';
        return;
    }
    const apps = await res.json();
    if (apps.length === 0) {
        applicationList.innerHTML = '<tr><td colspan="4">No applications submitted yet.</td></tr>';
        return;
    }
    apps.forEach(function (app) {
        const row = document.createElement("tr");
        [app.jobTitle, app.applicantName, app.appliedDate, app.status].forEach(function (value, index) {
            const cell = document.createElement("td");
            if (index === 3) {
                const badge = document.createElement("span");
                badge.className = "status";
                badge.textContent = STATUS_LABELS[value] || value;
                cell.appendChild(badge);
            } else {
                cell.textContent = value;
            }
            row.appendChild(cell);
        });
        applicationList.appendChild(row);
    });
}

form.addEventListener("submit", async function (event) {
    event.preventDefault();

    const phone = document.getElementById("phone").value.trim();
    const college = document.getElementById("college").value.trim();
    const jobId = jobSelect.value;
    const skills = document.getElementById("skills").value.trim();
    const resume = document.getElementById("resume").files[0];

    if (!phone || !college || !jobId || !skills || !resume) {
        showMessage("Please fill all required fields.", "error");
        return;
    }
    if (!/^[0-9]{10}$/.test(phone)) {
        showMessage("Enter a valid 10-digit phone number.", "error");
        return;
    }
    if (!resume.name.toLowerCase().endsWith(".pdf")) {
        showMessage("Please upload a PDF resume.", "error");
        return;
    }

    // Name and email come from the logged-in account, so only these fields are sent
    const data = new FormData();
    data.append("jobId", jobId);
    data.append("phone", phone);
    data.append("college", college);
    data.append("skills", skills);
    data.append("resume", resume);

    const res = await fetch(API + "/api/student/applications", {
        method: "POST",
        headers: authHeader(),
        body: data
    });

    if (res.ok) {
        showMessage("Application submitted successfully!", "success");
        form.reset();
        await displayApplications();
        document.getElementById("tracking").scrollIntoView({ behavior: "smooth" });
    } else if (res.status === 401 || res.status === 403) {
        showMessage("Please log in as a student to apply.", "error");
    } else {
        const err = await res.json().catch(function () { return {}; });
        showMessage(err.message || "Could not submit the application.", "error");
    }
});

loadJobs();
displayApplications();
