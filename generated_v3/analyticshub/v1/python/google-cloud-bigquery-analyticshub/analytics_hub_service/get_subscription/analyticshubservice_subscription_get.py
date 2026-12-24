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

# [START analyticshub_v1_analyticshubservice_subscription_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def get_subscription(project_id: str, location_id: str, subscription_id: str) -> None:
    """Retrieves an Analytics Hub subscription.

    Args:
        project_id: The Google Cloud project ID containing the subscription.
        location_id: The geographic location of the subscription (for example, 'us' or 'us-central1').
        subscription_id: The ID of the subscription.
    """
    name = f"projects/{project_id}/locations/{location_id}/subscriptions/{subscription_id}"

    request = bigquery_analyticshub_v1.GetSubscriptionRequest(
        name=name,
    )

    try:
        response = client.get_subscription(request=request)
        print(f"Creation time: {response.creation_time}")
        print(f"State: {response.state.name}")
        print(f"Subscription name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to retrieve subscription {subscription_id} in "
            f"project {project_id} location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_subscription_get]