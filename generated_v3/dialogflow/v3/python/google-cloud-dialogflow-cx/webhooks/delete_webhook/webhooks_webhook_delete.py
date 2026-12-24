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

# [START dialogflow_v3_webhooks_webhook_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def delete_webhook(
    project_id: str, location_id: str, agent_id: str, webhook_id: str
) -> None:
    """Deletes a webhook from a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: ID of the Agent (for example, 'example-agent-id').
        webhook_id: ID of the Webhook (for example, 'example-webhook-id').
    """
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    client = dialogflowcx_v3.WebhooksClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/webhooks/{webhook_id}"

    request = dialogflowcx_v3.DeleteWebhookRequest(
        name=name,
    )

    try:
        client.delete_webhook(request=request)
        print(f"Deleted webhook: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete webhook {webhook_id} in agent {agent_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_webhooks_webhook_delete]