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

# [START pubsub_v1_subscriber_acknowledge]
import sys

import google.api_core.exceptions
from google import pubsub_v1

client = pubsub_v1.SubscriberClient()


def acknowledge(project_id: str, subscription_id: str, ack_ids: str) -> None:
    """Acknowledge a message received from a Pub/Sub subscription.

    Args:
        project_id: The Google Cloud project ID.
        subscription_id: The ID of the Pub/Sub subscription.
        ack_ids: The acknowledgment ID of the message to acknowledge.
    """
    subscription = f"projects/{project_id}/subscriptions/{subscription_id}"

    try:
        client.acknowledge(
            request={
                "subscription": subscription,
                "ack_ids": [ack_ids],
            }
        )
        print(f"Acknowledged message with acknowledgment ID: {ack_ids}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Acknowledge request failed for subscription {subscription_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END pubsub_v1_subscriber_acknowledge]