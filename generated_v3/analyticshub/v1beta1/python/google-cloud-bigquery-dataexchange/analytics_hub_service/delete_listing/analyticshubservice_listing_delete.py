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

# [START analyticshub_v1beta1_analyticshubservice_listing_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1


def delete_listing(
    project_id: str, location_id: str, data_exchange_id: str, listing_id: str
) -> None:
    """Deletes an existing listing from a data exchange.

    Args:
        project_id: The Google Cloud project ID hosting the data exchange.
        location_id: The location where the data exchange resides.
        data_exchange_id: The identifier of the parent data exchange.
        listing_id: The identifier of the listing to delete.
    """
    client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()
    name = client.listing_path(project_id, location_id, data_exchange_id, listing_id)

    request = bigquery_data_exchange_v1beta1.DeleteListingRequest(
        name=name,
    )

    try:
        client.delete_listing(request=request)
        print(f"Deleted listing: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete listing {listing_id} in data exchange {data_exchange_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_listing_delete]