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

# [START analyticshub_v1_analyticshubservice_listing_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def delete_listing(project_id: str, location_id: str, data_exchange_id: str, listing_id: str) -> None:
    """Use the delete_listing method

    Args:
        project_id: Google Cloud project ID hosting the data exchange and listing.
        location_id: Google Cloud region or location of the data exchange (for example, 'us' or 'us-central1').
        data_exchange_id: Caller-specified ID of the data exchange containing the listing. Must contain only letters, numbers, and underscores, up to 100 characters.
        listing_id: Caller-specified ID of the listing to delete. Must contain only letters, numbers, and underscores, up to 100 characters.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}/listings/{listing_id}"

    request = bigquery_analyticshub_v1.DeleteListingRequest(
        name=name,
    )

    try:
        client.delete_listing(request=request)
        print(f"Deleted listing: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteListing request failed for listing {listing_id} in data exchange {data_exchange_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END analyticshub_v1_analyticshubservice_listing_delete]