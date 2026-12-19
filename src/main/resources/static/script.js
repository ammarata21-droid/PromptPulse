const API = "http://localhost:8082/api";
document.addEventListener("DOMContentLoaded", () => {
    loadEngineers();
    loadModels();
    loadQuotas();
    loadUsages();
	loadStatistics();
});
async function loadEngineers() {
    const container = document.getElementById("engineers-list");

    try {
        const response = await fetch(`${API}/engineers`);
        if (!response.ok) throw new Error("Erreur HTTP " + response.status);

        const engineers = await response.json();

        container.innerHTML = engineers.map(engineer => `
            <div class="item">
                <h3>${escapeHTML(engineer.fullName)}</h3>
                <p>Team: ${escapeHTML(engineer.team)}</p>
                <p>Monthly limit: ${engineer.monthlyTokenLimit.toLocaleString()} tokens</p>
                <p>Status: ${engineer.active ? "Active" : "Inactive"}</p>
            </div>
        `).join("");
    } catch (error) {
        container.textContent = "Error loading engineers: " + error.message;
    }
}
async function loadModels() {
    const container = document.getElementById("models-list");

    try {
        const response = await fetch(`${API}/models`);
        if (!response.ok) throw new Error("Erreur HTTP " + response.status);

        const models = await response.json();

        container.innerHTML = models.map(model => `
            <div class="item">
                <h3>${escapeHTML(model.modelName)}</h3>
                <p>Provider: ${escapeHTML(model.provider)}</p>
                <p>Status: ${model.active ? "Active" : "Inactive"}</p>
            </div>
        `).join("");
    } catch (error) {
        container.textContent = "Error loading models: " + error.message;
    }
}

async function loadQuotas() {

    const container = document.getElementById("quotas-list");

    try {
        const response = await fetch(`${API}/engineers`);
        if (!response.ok) throw new Error("Erreur HTTP " + response.status);

        const engineers = await response.json();

        const quotas = await Promise.all(
            engineers.map(async engineer => {
                const res = await fetch(`${API}/engineers/${engineer.id}/quota`);
                if (!res.ok) throw new Error("Erreur quota ingénieur " + engineer.id);

                return {
                    engineer,
                    quota: await res.json()
                };
            })
        );

        container.innerHTML = quotas.map(({ engineer, quota }) => {

            const percentage = Math.min(
                Math.max(Number(quota.usagePercentage) || 0, 0),
                100
            );

            return `
                <div class="item">
                    <h3>${escapeHTML(engineer.fullName)}</h3>

                    <p>Used tokens: ${quota.usedTokens ?? 0}</p>
                    <p>Monthly limit: ${quota.monthlyTokenLimit ?? engineer.monthlyTokenLimit}</p>
                    <p>Remaining: ${quota.remainingTokens ?? "N/A"}</p>
                    <p>Usage: ${percentage}%</p>

                    <div class="progress-track">
                        <div class="progress-fill"
                             style="width: ${percentage}%">
                        </div>
                    </div>

                    <p>Status: ${escapeHTML(quota.status ?? "N/A")}</p>
                </div>
            `;
        }).join("");

    } catch (error) {
        container.textContent = "Error loading quotas: " + error.message;
    }
}


async function loadUsages() {

    const container = document.getElementById("usages-list");

    try {
        const response = await fetch(`${API}/usages`);

        if (!response.ok) {
            throw new Error("Erreur HTTP " + response.status);
        }

        const usages = await response.json();

        container.innerHTML = `
            <div class="table-container">
                <table class="usage-table">
                    <thead>
                        <tr>
                            <th>Engineer</th>
                            <th>AI Model</th>
                            <th>Input Tokens</th>
                            <th>Output Tokens</th>
                            <th>Total Tokens</th>
                            <th>Purpose</th>
                            <th>Date</th>
                        </tr>
                    </thead>

                    <tbody>
                        ${usages.map(usage => {
                            const input = Number(usage.inputTokens) || 0;
                            const output = Number(usage.outputTokens) || 0;

                            return `
                                <tr>
                                    <td>${escapeHTML(usage.engineer?.fullName ?? "Unknown")}</td>
                                    <td>${escapeHTML(usage.model?.modelName ?? "Unknown")}</td>
                                    <td>${input.toLocaleString()}</td>
                                    <td>${output.toLocaleString()}</td>
                                    <td><strong>${(input + output).toLocaleString()}</strong></td>
                                    <td>${escapeHTML(usage.purpose ?? "")}</td>
                                    <td>${escapeHTML(usage.usedAt ?? "")}</td>
                                </tr>
                            `;
                        }).join("")}
                    </tbody>
                </table>
            </div>
        `;

    } catch (error) {
        container.textContent =
            "Error loading usage history: " + error.message;
    }
}

async function askAI() {
    const questionInput = document.getElementById("question");
    const answer = document.getElementById("answer");
    const question = questionInput.value.trim();

    if (!question) {
        answer.textContent = "Please enter a question.";
        return;
    }

    answer.textContent = "Thinking...";

    try {
        const response = await fetch(`${API}/ai/ask`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                question: question,
                conversationId: "dashboard-session"
            })
        });

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }
        const data = await response.text();

        answer.textContent = data;

    } catch (error) {
        answer.textContent = "AI Assistant error: " + error.message;
    }
}

async function loadStatistics() {
    try {
        const [engineersResponse, modelsResponse, usagesResponse] =
            await Promise.all([
                fetch(`${API}/engineers`),
                fetch(`${API}/models`),
                fetch(`${API}/usages`)
            ]);

        if (!engineersResponse.ok || !modelsResponse.ok || !usagesResponse.ok) {
            throw new Error("Unable to load statistics");
        }

        const engineers = await engineersResponse.json();
        const models = await modelsResponse.json();
        const usages = await usagesResponse.json();

        const totalTokens = usages.reduce(
            (total, usage) =>
                total + Number(usage.inputTokens) + Number(usage.outputTokens),
            0
        );

        document.getElementById("total-engineers").textContent = engineers.length;
        document.getElementById("total-models").textContent = models.length;
        document.getElementById("total-usages").textContent = usages.length;
        document.getElementById("total-tokens").textContent =
            totalTokens.toLocaleString();

    } catch (error) {
        console.error("Statistics error:", error);
    }
}

function escapeHTML(value) {
    return String(value).replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}
