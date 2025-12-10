async function main() {
    const productName = document.getElementById("productName");
    const problemDescription = document.getElementById("problemDescription");
    const reportDate = document.getElementById("reportDate");
    let mensaje  = document.getElementById("mensaje");

    mensaje.innerHTML = "";

    const response = await fetch("/report", {
        method: "POST",
        body: JSON.stringify({
            productName,
            problemDescription,
            reportDate,
        })
    })
    .then(response => response.json())
    .then(data => {
        console.log(data)
        productName.innerText = data.productName;
    })
    .catch(error => {
        console.log(error)
    })
    if (!productName.ok) {
        mensaje.innerText = "No se encontraron el producto";
    }
    if (!problemDescription.innerText) {
        problemDescription.innerText = "No se encuentraron el problema";
    }
    if (!reportDate.innerText) {
        reportDate.innerText = "No se encuentraron el report";
    }
}