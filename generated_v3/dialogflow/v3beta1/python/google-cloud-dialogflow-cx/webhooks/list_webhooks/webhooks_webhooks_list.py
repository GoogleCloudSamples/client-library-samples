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

# [START dialogflow_v3beta1_webhooks_webhooks_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.WebhooksClient()


def list_webhooks(project_id: str, location_id: str, agent_id: str) -> None:
    """List webhooks for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-123456789abc').
    """
    webhooks_client = client
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        webhooks_client = dialogflowcx_v3beta1.WebhooksClient(
            client_options=client_options
        )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    request = dialogflowcx_v3beta1.ListWebhooksRequest(parent=parent)

    try:
        response = webhooks_client.list_webhooks(request=request)
        print(f"Webhooks for parent: {parent}")
        for webhook in response:
            print(f"Webhook display name: {webhook.display_name}")
            print(f"Webhook resource name: {webhook.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list webhooks for project={project_id}, location={location_id}, agent={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_webhooks_webhooks_list]