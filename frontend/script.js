async function loadDashboard() {

    const response =
        await fetch("http://localhost:8081/dashboard");

    const data = await response.json();

    document.getElementById("totalGoals")
        .innerText = data.totalGoals;

    document.getElementById("approvedGoals")
        .innerText = data.approvedGoals;

    document.getElementById("pendingGoals")
        .innerText = data.pendingGoals;

    document.getElementById("averageProgress")
        .innerText =
            data.averageProgress.toFixed(2) + "%";
}

loadDashboard();
async function loadChart() {

    const response =
        await fetch("http://localhost:8081/dashboard");

    const data = await response.json();

    const ctx =
        document.getElementById('goalChart');

    new Chart(ctx, {

        type: 'pie',

        data: {

            labels: [
                'Approved Goals',
                'Pending Goals'
            ],

            datasets: [{

                data: [
                    data.approvedGoals,
                    data.pendingGoals
                ]

            }]
        }
    });
}

loadChart();