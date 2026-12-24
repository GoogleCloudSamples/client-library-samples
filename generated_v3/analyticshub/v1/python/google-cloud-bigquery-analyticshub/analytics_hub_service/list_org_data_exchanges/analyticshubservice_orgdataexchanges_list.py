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

# [START analyticshub_v1_analyticshubservice_orgdataexchanges_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def list_org_data_exchanges(organization_id: str, location_id: str) -> None:
    """List data exchanges within a Google Cloud organization and location.

    Args:
        organization_id: The Google Cloud organization identifier.
        location_id: The Google Cloud region or location for the data exchanges,
          such as 'us' or 'us-central1'.
    """
    organization = f"organizations/{organization_id}/locations/{location_id}"

    try:
        request = bigquery_analyticshub_v1.ListOrgDataExchangesRequest(
            organization=organization,
        )
        page_result = client.list_org_data_exchanges(request=request)

        for data_exchange in page_result:
            print(f"Data exchange: {data_exchange.name}")
            print(f"Display name: {data_exchange.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the organization and location exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListOrgDataExchanges failed for organization {organization_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END analyticshub_v1_analyticshubservice_orgdataexchanges_list]