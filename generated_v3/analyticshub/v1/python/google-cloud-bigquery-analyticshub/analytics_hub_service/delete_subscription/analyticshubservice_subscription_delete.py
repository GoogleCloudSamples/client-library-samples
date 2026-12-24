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

# [START analyticshub_v1_analyticshubservice_subscription_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1


def delete_subscription(
    project_id: str, location_id: str, subscription_id: str
) -> None:
    """Deletes a subscription in Analytics Hub.

    Args:
        project_id: The Google Cloud project ID containing the subscription.
        location_id: The Google Cloud region or location of the subscription.
        subscription_id: The ID of the subscription to delete.
    """
    client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()
    name = (
        f"projects/{project_id}/locations/{location_id}/subscriptions/{subscription_id}"
    )

    request = bigquery_analyticshub_v1.DeleteSubscriptionRequest(
        name=name,
    )

    try:
        operation = client.delete_subscription(request=request)
        operation.result()
        print(f"Deleted subscription: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete subscription {subscription_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_subscription_delete]