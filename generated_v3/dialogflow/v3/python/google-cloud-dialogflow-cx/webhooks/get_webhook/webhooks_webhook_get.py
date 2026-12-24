# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START dialogflow_v3_webhooks_webhook_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.WebhooksClient()


def get_webhook(project_id: str, location_id: str, agent_id: str, webhook_id: str) -> None:
    """Retrieves the specified webhook for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: ID of the Agent (for example, 'example-agent-id').
        webhook_id: The server-generated ID of the webhook to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/webhooks/{webhook_id}"

    # Route requests to the appropriate regional endpoint when not using global.
    webhook_client = client
    if location_id != "global":
        webhook_client = dialogflowcx_v3.WebhooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    request = dialogflowcx_v3.GetWebhookRequest(name=name)

    try:
        response = webhook_client.get_webhook(request=request)
        print(f"Retrieved webhook: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get webhook {webhook_id} in project {project_id}, "
            f"location {location_id}, agent {agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_webhooks_webhook_get]