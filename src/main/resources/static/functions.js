let chart;

window.onload = function() {
    
    chart = new CanvasJS.Chart("chartContainer", {
        animationEnabled: true,
        theme: "light2",
        axisY: { title: "Liczba osób w poczekalni", minimum: 0 },
        axisX: { interval: 1 },
        data: [{
            type: "column",
            dataPoints: [
                { label: "Gabinet 101 (Kardiolog)", y: 0 },
                { label: "Gabinet 102 (Stomatolog)", y: 0 },
                { label: "Gabinet 103 (Ortopeda)", y: 0 },
                { label: "Gabinet 104 (Laryngolog)", y: 0 },
                { label: "Gabinet 105 (Neurolog)", y: 0 },
                { label: "Gabinet 106 (Dermatolog)", y: 0 }
            ]
        }]
    });
    chart.render();

    let loc = window.location;
    let wsUri = (loc.protocol === "https:") ? "wss://" : "ws://";
    wsUri += loc.host + contextPath + "stats-ws";

    let websocket = new WebSocket(wsUri);

    websocket.onopen = function() {
        document.getElementById("ws-status").innerText = "CONNECTED";
        document.getElementById("ws-status").className = "badge bg-success";
    };

    websocket.onmessage = function(evt){
        let data = JSON.parse(evt.data);
        document.getElementById("live-total-counter").innerText = data.total + " pacjentów";
        chart.options.data[0].dataPoints[0].y = data.room101;
        chart.options.data[0].dataPoints[1].y = data.room102;
        chart.options.data[0].dataPoints[2].y = data.room103;
        chart.options.data[0].dataPoints[3].y = data.room104;
        chart.options.data[0].dataPoints[4].y = data.room105;
        chart.options.data[0].dataPoints[5].y = data.room106;
        chart.render();
    };

    websocket.onerror = function(){
        document.getElementById("ws-status").innerText = "Socket ERROR";
        document.getElementById("ws-status").className = "badge bg-danger";
    };

    loadPatientsTable();
};

function loadPatientsTable(){
    fetch(contextPath + 'api/patients')
        .then(response => response.json())
        .then(data => {
            let tbody = document.getElementById("patients-table-body");
            tbody.innerHTML = "";
            data.forEach(p => {
                tbody.innerHTML += `
                    <tr>
                        <td>${p.id}</td>
                        <td><input type="text" id="edit-name-${p.id}" class="form-control form-control-sm" value="${p.name}"/></td>
                        <td><input type="text" id="edit-surname-${p.id}" class="form-control form-control-sm" value="${p.surname}"/></td>
                        <td><input type="text" id="edit-illness-${p.id}" class="form-control form-control-sm" value="${p.illnessDescription}"/></td>
                        <td><span class="badge bg-secondary">Gabinet ${p.roomNumber}</span></td>
                        <td class="text-center">
                            <button onclick="updatePatient(${p.id})" class="btn btn-sm btn-primary mr-1" title="Zapisz zmiany"><i class="fas fa-save"></i></button>
                            <button onclick="deletePatient(${p.id})" class="btn btn-sm btn-danger" title="Usuń pacjenta"><i class="fas fa-trash"></i></button>
                        </td>
                    </tr>
                `;
            });
        });
}

function addPatient(){
    let name = document.getElementById("p-name").value;
    let surname = document.getElementById("p-surname").value;
    let illness = document.getElementById("p-illness").value;
    let room = document.getElementById("p-room").value;
    
    if(!name || !surname){ alert("Imię i nazwisko są wymagane!"); return; }
    
    fetch(contextPath + 'api/patients', {
        method: "POST",
        headers: {'Content-Type': 'application/json' },
        body: JSON.stringify({ name: name, surname: surname, illnessDescription: illness, roomNumber: parseInt(room)})
    }).then(() => {
        document.getElementById("p-name").value = "";
        document.getElementById("p-surname").value = "";
        document.getElementById("p-illness").value = "";
        loadPatientsTable();
    });
}

function updatePatient(id){
    let name = document.getElementById(`edit-name-${id}`).value;
    let surname = document.getElementById(`edit-surname-${id}`).value;
    let illness = document.getElementById(`edit-illness-${id}`).value;
    
    fetch(contextPath + 'api/patients/' + id, {
        method: 'PUT',
        headers: {'Content-Type': 'application/json' },
        body: JSON.stringify({name: name, surname: surname, illnessDescription: illness})
    }).then(response => {
        if(response.ok) { alert("Dane pacjenta zostały zaktualizowane!"); loadPatientsTable(); }
    });
}

function deletePatient(id){
    if(confirm("Czy na pewno chcesz wyrejestrować tego pacjenta?")){
        fetch(contextPath + 'api/patients/' + id, { method: 'DELETE'})
            .then(() => loadPatientsTable());
    }
}