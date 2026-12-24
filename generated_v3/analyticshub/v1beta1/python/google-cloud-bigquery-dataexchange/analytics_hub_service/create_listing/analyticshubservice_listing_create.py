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

# [START analyticshub_v1beta1_analyticshubservice_listing_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1

client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()


def create_listing(
    listing_id: str,
    project_id: str,
    location_id: str,
    data_exchange_id: str,
    dataset_id: str,
) -> None:
    """Create an Analytics Hub listing for a BigQuery dataset.

    Args:
        listing_id: The caller-specified ID of the listing to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region for the data exchange (for example, 'US' or 'us-central1').
        data_exchange_id: The ID of the Data Exchange where the listing is created.
        dataset_id: The ID of the existing BigQuery dataset to share in this listing.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}"
    )
    listing = bigquery_data_exchange_v1beta1.Listing(
        display_name="Example Listing",
        description="Shared dataset listing created via Analytics Hub.",
        bigquery_dataset=bigquery_data_exchange_v1beta1.Listing.BigQueryDatasetSource(
            dataset=f"projects/{project_id}/datasets/{dataset_id}"
        ),
    )
    request = bigquery_data_exchange_v1beta1.CreateListingRequest(
        parent=parent,
        listing_id=listing_id,
        listing=listing,
    )

    try:
        response = client.create_listing(request=request)
        print(f"Created listing: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: create_listing failed for project={project_id} location={location_id} data_exchange={data_exchange_id} listing={listing_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_listing_create]