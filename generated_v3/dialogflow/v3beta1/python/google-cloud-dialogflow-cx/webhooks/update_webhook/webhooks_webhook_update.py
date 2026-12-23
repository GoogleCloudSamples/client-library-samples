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

# [START dialogflow_v3beta1_webhooks_webhook_update]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_webhook(
    project_id: str, location_id: str, agent_id: str, webhook_id: str
) -> None:
    """Updates an existing Dialogflow CX webhook.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the Dialogflow CX agent.
        agent_id: The ID of the Dialogflow CX agent.
        webhook_id: The ID of the webhook to update.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.WebhooksClient(client_options=client_options)

    webhook = dialogflowcx_v3beta1.Webhook(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/webhooks/{webhook_id}",
        display_name="updated-webhook",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = dialogflowcx_v3beta1.UpdateWebhookRequest(
        webhook=webhook,
        update_mask=update_mask,
    )

    try:
        response = client.update_webhook(request=request)
        print(f"Updated webhook: {response.name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateWebhook request failed for webhook {webhook_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_webhooks_webhook_update]