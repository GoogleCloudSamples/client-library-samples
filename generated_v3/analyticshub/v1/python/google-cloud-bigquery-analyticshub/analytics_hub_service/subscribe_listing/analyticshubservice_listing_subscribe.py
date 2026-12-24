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

# [START analyticshub_v1_analyticshubservice_subscribe_listing]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1


def subscribe_listing(
    project_id: str, location_id: str, data_exchange_id: str, listing_id: str
) -> None:
    """Subscribes to an Analytics Hub listing and creates a linked dataset.

    Args:
        project_id: Google Cloud project ID containing the data exchange and listing.
        location_id: Geographic location of the data exchange and listing (for example, 'us').
        data_exchange_id: ID of the data exchange hosting the listing.
        listing_id: ID of the listing to subscribe to.
    """
    client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()

    name = client.listing_path(
        project_id, location_id, data_exchange_id, listing_id
    )

    destination_dataset = bigquery_analyticshub_v1.DestinationDataset(
        dataset_reference=bigquery_analyticshub_v1.DestinationDatasetReference(
            dataset_id="example_linked_dataset",
            project_id=project_id,
        ),
        location=location_id,
    )

    request = bigquery_analyticshub_v1.SubscribeListingRequest(
        name=name,
        destination_dataset=destination_dataset,
    )

    try:
        response = client.subscribe_listing(request=request)
        print(f"Subscribed to listing: {response.subscription.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to subscribe to listing {listing_id} in "
            f"data exchange {data_exchange_id} (project={project_id}, location={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_subscribe_listing]