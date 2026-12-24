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

# [START analyticshub_v1_analyticshubservice_refresh_subscription]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def refresh_subscription(
    project_id: str, location_id: str, subscription_id: str
) -> None:
    """Refreshes an Analytics Hub subscription.

    Args:
        project_id: Google Cloud project ID where the subscription resides.
        location_id: Location or region of the Analytics Hub subscription (for
          example, 'us' or 'us-central1').
        subscription_id: ID of the Analytics Hub subscription to refresh.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/subscriptions/"
        f"{subscription_id}"
    )

    request = bigquery_analyticshub_v1.RefreshSubscriptionRequest(name=name)

    try:
        operation = client.refresh_subscription(request=request)
        response = operation.result()
        print(f"Creation Date: {response.subscription.creation_time}")
        print(f"Resource ID: {response.subscription.name}")
        print(f"State: {response.subscription.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to refresh subscription {subscription_id} in "
            f"project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_refresh_subscription]