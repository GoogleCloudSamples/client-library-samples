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

# [START analyticshub_v1_analyticshubservice_subscriptions_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def list_subscriptions(project_id: str, location_id: str) -> None:
    """Lists Analytics Hub subscriptions in a location.

    Args:
        project_id: The Google Cloud project ID containing the subscriptions.
        location_id: The Google Cloud location for the subscriptions (for example, 'us' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = bigquery_analyticshub_v1.ListSubscriptionsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_subscriptions(request=request)
        for subscription in page_result:
            print(f"Creation time: {subscription.creation_time}")
            print(f"Listing: {subscription.listing}")
            print(f"State: {subscription.state}")
            print(f"Subscription name: {subscription.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to list subscriptions for project_id={project_id}, "
            f"location_id={location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_subscriptions_list]