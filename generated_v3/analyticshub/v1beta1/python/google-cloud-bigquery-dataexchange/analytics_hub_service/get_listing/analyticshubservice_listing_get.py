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

# [START analyticshub_v1beta1_analyticshubservice_listing_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1

client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()


def get_listing(
    project_id: str, location_id: str, data_exchange_id: str, listing_id: str
) -> None:
    """Retrieves a listing from a data exchange in Analytics Hub.

    Args:
        project_id: The Google Cloud project ID containing the data exchange and listing.
        location_id: The geographic location of the data exchange and listing (for example, 'US' or 'us-central1').
        data_exchange_id: The caller-chosen identifier of the existing data exchange.
        listing_id: The caller-chosen identifier of the listing to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataExchanges/"
        f"{data_exchange_id}/listings/{listing_id}"
    )

    request = bigquery_data_exchange_v1beta1.GetListingRequest(
        name=name,
    )

    try:
        response = client.get_listing(request=request)
        print(f"Listing name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve listing {listing_id} in data exchange "
            f"{data_exchange_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_listing_get]