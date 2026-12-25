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

# [START dialogflow_v3_webhooks_webhook_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.WebhooksClient()


def update_webhook(
    project_id: str, location_id: str, agent_id: str, webhook_id: str
) -> None:
    """Use the update_webhook method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        webhook_id: The server-generated ID of the webhook to update.
    """
    if location_id != "global":
        webhooks_client = dialogflowcx_v3.WebhooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        webhooks_client = client

    webhook = dialogflowcx_v3.Webhook(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/webhooks/{webhook_id}",
        display_name="updated-webhook-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = webhooks_client.update_webhook(
            webhook=webhook,
            update_mask=update_mask,
        )
        print(f"Updated webhook: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateWebhook request failed for webhook {webhook_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_webhooks_webhook_update]