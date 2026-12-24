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

# [START dialogflow_v3beta1_webhooks_webhook_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.WebhooksClient()


def get_webhook(project_id: str, location_id: str, agent_id: str, webhook_id: str) -> None:
    """Retrieve a Dialogflow CX webhook.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '11111111-2222-3333-4444-555555555555').
        webhook_id: The server-generated ID of the Webhook (for example, 'aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/webhooks/{webhook_id}"
    )

    request = dialogflowcx_v3beta1.GetWebhookRequest(name=name)

    # Route requests to the regional endpoint if the agent is not global.
    target_client = client
    if location_id != "global":
        target_client = dialogflowcx_v3beta1.WebhooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    try:
        response = target_client.get_webhook(request=request)
        print(f"Display Name: {response.display_name}")
        print(f"Webhook Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get webhook {webhook_id} in agent {agent_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_webhooks_webhook_get]