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

# [START analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1


def list_shared_resource_subscriptions(
    project_id: str, location_id: str, data_exchange_id: str
) -> None:
    """List subscriptions to a shared resource in Analytics Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        data_exchange_id: The ID of the data exchange to list subscriptions for.
    """
    client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()

    resource = f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}"

    try:
        request = bigquery_analyticshub_v1.ListSharedResourceSubscriptionsRequest(
            resource=resource
        )
        subscriptions = client.list_shared_resource_subscriptions(request=request)

        count = 0
        for subscription in subscriptions:
            print(f"Subscription: {subscription.name}")
            print(f"State: {subscription.state.name}")
            count += 1

        if count == 0:
            print(f"No subscriptions found for {resource}.")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListSharedResourceSubscriptions request failed for data exchange "
            f"{data_exchange_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]