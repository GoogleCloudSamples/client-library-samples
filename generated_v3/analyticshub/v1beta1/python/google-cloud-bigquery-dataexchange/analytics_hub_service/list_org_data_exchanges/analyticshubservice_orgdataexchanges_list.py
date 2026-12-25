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

# [START analyticshub_v1beta1_analyticshubservice_orgdataexchanges_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1


def list_org_data_exchanges(organization_id: str, location_id: str) -> None:
    """Lists Analytics Hub data exchanges within an organization.

    Args:
        organization_id: The Google Cloud organization ID containing the data exchanges.
        location_id: The Google Cloud location or region where the data exchanges reside.
    """
    client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()
    organization = f"organizations/{organization_id}/locations/{location_id}"

    try:
        request = bigquery_data_exchange_v1beta1.ListOrgDataExchangesRequest(
            organization=organization,
        )
        response = client.list_org_data_exchanges(request=request)

        count = 0
        for data_exchange in response:
            print(f"Data exchange: {data_exchange.name}")
            print(f"Display name: {data_exchange.display_name}")
            count += 1

        print(f"Total data exchanges: {count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListOrgDataExchanges request failed for organization {organization_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END analyticshub_v1beta1_analyticshubservice_orgdataexchanges_list]