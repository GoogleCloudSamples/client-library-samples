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

# [START dialogflow_v3beta1_webhooks_webhook_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_webhook(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a webhook for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000').
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.WebhooksClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    webhook = dialogflowcx_v3beta1.Webhook(
        display_name="example-webhook",
        generic_web_service=dialogflowcx_v3beta1.Webhook.GenericWebService(
            uri="https://example.com/webhook",
        ),
    )

    try:
        response = client.create_webhook(parent=parent, webhook=webhook)
        print(f"Created webhook: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"URI: {response.generic_web_service.uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create webhook in project={project_id} location={location_id} agent={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_webhooks_webhook_create]