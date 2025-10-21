import requests

url = "https://orange-memory-9gj95xw4j79h759p-8000.app.github.dev/api/v1/hackrx/run"

headers = {
    "Authorization": "Bearer ae9387b740ab3874d2c13e66d28dacda078d27a3f02aff271c793e2d1034b6cc",
    "Content-Type": "application/json"
}

payload = {
    "documents": "https://hackrx.blob.core.windows.net/assets/policy.pdf?sv=2023-01-03&st=2025-07-04T09%3A11%3A24Z&se=2027-07-05T09%3A11%3A00Z&sr=b&sp=r&sig=N4a9OU0w0QXO6AOIBiu4bpl7AXvEZogeT%2FjUHNO7HzQ%3D",
    "questions": [
        "What is the grace period for premium payment under the National Parivar Mediclaim Plus Policy?"
    ]
}

response = requests.post(url, headers=headers, json=payload)

print("Status code:", response.status_code)
print("Response:", response.json())